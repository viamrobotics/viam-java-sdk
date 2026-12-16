package com.viam.sdk.core.module;

import static com.viam.sdk.core.resource.Subtype.RESOURCE_TYPE_COMPONENT;
import static com.viam.sdk.core.resource.Subtype.RESOURCE_TYPE_SERVICE;

import com.viam.common.v1.Common;
import com.viam.common.v1.Common.ResourceName;
import com.viam.robot.v1.Robot;
import com.viam.sdk.core.resource.CompositeResource;
import com.viam.sdk.core.resource.Model;
import com.viam.sdk.core.resource.MultiApiResource;
import com.viam.sdk.core.resource.Registry;
import com.viam.sdk.core.resource.Registry.SubtypeModel;
import com.viam.sdk.core.resource.Resource;
import com.viam.sdk.core.resource.Resource.Reconfigurable;
import com.viam.sdk.core.resource.Resource.Stoppable;
import com.viam.sdk.core.resource.ResourceCreator;
import com.viam.sdk.core.resource.ResourceRegistration;
import com.viam.sdk.core.resource.Subtype;
import com.viam.sdk.core.resource.Utils;
import com.viam.sdk.core.robot.RobotClient;
import com.viam.sdk.core.rpc.Server;
import io.grpc.ForwardingServerCallListener;
import io.grpc.Metadata;
import io.grpc.ServerBuilder;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import viam.app.v1.Robot.ComponentConfig;
import viam.module.v1.Module.AddResourceRequest;
import viam.module.v1.Module.HandlerDefinition;
import viam.module.v1.Module.HandlerMap;
import viam.module.v1.Module.ReadyRequest;
import viam.module.v1.Module.ReadyResponse;
import viam.module.v1.Module.ReconfigureResourceRequest;
import viam.module.v1.Module.RemoveResourceRequest;
import viam.module.v1.Module.ValidateConfigRequest;
import viam.module.v1.ModuleServiceGrpc;

@SuppressWarnings("SimplifyOptionalCallChains")
public abstract class BaseModule extends ModuleServiceGrpc.ModuleServiceImplBase {

  private static final Logger LOGGER = Logger.getLogger("module");

  protected final String address;
  private final Server server;
  private boolean isReady = true;
  private final Level logLevel;

  /**
   * Create a new Module with the args provided in the command line. The first argument after the
   * command must be the socket path. If the second argument after the command is
   * "--log-level=debug", the Module's logger will be DEBUG level. Otherwise, it will be INFO level.
   * See LogLevel documentation in the RDK for more information on how to start modules with a
   * "log-level" commandline argument.
   */
  public BaseModule(final String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("Need socket path as command line argument");
    }
    address = args[0];

    if (args.length == 2 && args[1].endsWith("=debug")) {
      logLevel = Level.FINE;
    } else {
      logLevel = Level.INFO;
    }
    ConsoleHandler logHandler = new ConsoleHandler();
    Logger rootLogger = LogManager.getLogManager().getLogger("");
    rootLogger.setLevel(logLevel);
    logHandler.setLevel(logLevel);
    rootLogger.addHandler(logHandler);

    Thread.setDefaultUncaughtExceptionHandler(
        (thread, throwable) -> {
          LOGGER.severe("[ERROR] Uncaught exception: " + throwable);
          throwable.printStackTrace();
        });
    final Executor executor = Executors.newCachedThreadPool(Executors.defaultThreadFactory());
    final ServerBuilder<?> builder = getServerBuilder().executor(executor);
    server = new Server(Collections.emptyList(), builder, new ModuleRPCService(this));
  }

  protected Level getLogLevel() {
    return logLevel;
  }

  abstract protected ServerBuilder<?> getServerBuilder();

  /** The server holding this module's resources. Visible for tests. */
  Server getServer() {
    return server;
  }

  public synchronized void setReady(boolean ready) {
    this.isReady = ready;
  }

  protected abstract void setParentAddress(final String parentAddress);

  protected abstract RobotClient getParent();

  private Resource getResource(final Common.ResourceName name) {
    getParent().refresh();
    if (name.getType().equals(RESOURCE_TYPE_COMPONENT)) {
      return getParent().getComponent(name);
    } else if (name.getType().equals(RESOURCE_TYPE_SERVICE)) {
      return getParent().getService(name);
    }
    throw new IllegalArgumentException("Dependency does not describe a component nor a service");
  }

  private Map<Common.ResourceName, Resource> getDependencies(final Set<String> dependencies) {
    Map<Common.ResourceName, Resource> resDeps = new HashMap<>();
    for (final String dep : dependencies) {
      final Common.ResourceName name = Utils.resourceNameFromString(dep);
      resDeps.put(name, getResource(name));
    }
    return resDeps;
  }

  /**
   * Start the module service and gRPC server
   */
  public void start() {
    try {
      server.start();
    } finally {
      stop();
    }
  }

  private void stop() {
    LOGGER.fine("Shutting down module");
    try {
      if (getParent() != null) {
        getParent().close();
      }
    } catch (final Throwable t) {
      LOGGER.severe("Encountered error while shutting down module: " + t);
    }
  }

  public synchronized void addResource(final AddResourceRequest request) {
    final Map<Common.ResourceName, Resource> deps = getDependencies(
        new HashSet<>(request.getDependenciesList()));
    final ComponentConfig config = request.getConfig();
    final Subtype subtype = new Subtype(config.getApi());
    final Model model = new Model(config.getModel());
    validateCompositeDeclaration(model);
    final ResourceCreator creator = Registry.lookupResourceCreator(subtype, model);
    final Resource resource = wrapSingleObjectComposite(config, model,
        creator.apply(config, deps));
    try {
      checkBuiltResource(config, model, resource);
      // For a composite, this adds each API's resource under its own name, or nothing at all.
      server.add(resource);
    } catch (final RuntimeException e) {
      try {
        resource.close();
      } catch (final RuntimeException closeError) {
        e.addSuppressed(closeError);
      }
      throw e;
    }
  }

  /**
   * A composite model may build one object that implements every declared API's interface (for
   * example a class implementing both {@code CameraApi} and {@code SensorApi}) instead of composing
   * per-API facades. Wrap such an object as a composite serving each declared API, so it is stored
   * under every API's name; {@link #checkBuiltResource} then checks it implements each interface.
   */
  private static Resource wrapSingleObjectComposite(final ComponentConfig config,
      final Model model, final Resource resource) {
    final List<Subtype> declared = Registry.apisForModel(model);
    if (declared.isEmpty() || resource instanceof MultiApiResource) {
      return resource;
    }
    final Map<Subtype, Resource> byApi = new HashMap<>();
    for (final Subtype api : declared) {
      byApi.put(api, resource);
    }
    return new CompositeResource(config.getName(), byApi);
  }

  /**
   * Reject a model registered under several APIs one at a time instead of with
   * {@link Registry#registerMultiApi}: each API would get its own, unrelated object.
   */
  private static void validateCompositeDeclaration(final Model model) {
    if (Registry.registeredApisForModel(model).size() > 1
        && Registry.apisForModel(model).isEmpty()) {
      throw new IllegalStateException(String.format(
          "model %s is registered under multiple APIs but was not declared as a composite; "
              + "serve one model under several APIs with Registry.registerMultiApi", model));
    }
  }

  /**
   * Check that what a constructor built matches how its model was registered: a composite model
   * must build a composite serving exactly its declared APIs, with a resource implementing each
   * API's interface, under the configured name; an ordinary model must not build a composite. A
   * single object has already been wrapped by {@link #wrapSingleObjectComposite}.
   */
  private void checkBuiltResource(final ComponentConfig config, final Model model,
      final Resource resource) {
    final List<Subtype> declared = Registry.apisForModel(model);
    if (declared.isEmpty()) {
      if (resource instanceof MultiApiResource
          && ((MultiApiResource) resource).getApis().size() > 1) {
        throw new IllegalStateException(String.format(
            "model %s built a composite but was not declared as one; register it with "
                + "Registry.registerMultiApi", model));
      }
      return;
    }

    final MultiApiResource composite = (MultiApiResource) resource;
    if (!composite.getApis().equals(declared)) {
      throw new IllegalStateException(String.format(
          "model %s is declared under APIs %s but its constructor built a composite serving %s",
          model, declared, composite.getApis()));
    }
    if (!resource.getName().getName().equals(config.getName())) {
      throw new IllegalStateException(String.format(
          "model %s built a composite named \"%s\" for a resource configured as \"%s\"",
          model, resource.getName().getName(), config.getName()));
    }
    for (final Subtype api : declared) {
      final Resource sub = composite.resourceForApi(api).orElseThrow(IllegalStateException::new);
      final Optional<Class<?>> expected = Registry.lookupSubtype(api).getCreateRPCService()
          .map(createService -> (Class<?>) createService.apply(server).getResourceClass());
      if (expected.isPresent() && !expected.get().isInstance(sub)) {
        throw new IllegalStateException(String.format(
            "model %s does not implement declared API %s: its resource for that API is a %s, which does not implement %s",
            model, api, sub.getClass().getName(), expected.get().getName()));
      }
    }
  }

  /**
   * Stop a resource before it is removed or rebuilt. For a composite, each distinct per-API
   * resource that is Stoppable is stopped once.
   */
  private static void stopForRemoval(final Resource resource) {
    final Set<Resource> seen = Collections.newSetFromMap(new IdentityHashMap<>());
    for (final Subtype api : CompositeResource.apisOf(resource)) {
      final Resource part = CompositeResource.subresourceForApi(resource, api).orElse(resource);
      if (seen.add(part) && part instanceof Stoppable) {
        ((Stoppable) part).stop(Optional.empty());
      }
    }
  }

  public void reconfigureResource(final ReconfigureResourceRequest request) {
    final Map<Common.ResourceName, Resource> deps = getDependencies(
        new HashSet<>(request.getDependenciesList()));
    final ComponentConfig config = request.getConfig();
    final Subtype subtype = new Subtype(config.getApi());
    final ResourceName name = ResourceName.newBuilder()
        .setNamespace(subtype.getNamespace())
        .setType(subtype.getResourceType())
        .setSubtype(subtype.getResourceSubtype())
        .setName(config.getName())
        .build();
    // For a composite, act on the whole device rather than the one API in the config. A single
    // object serving every API is reconfigured in place if it can be, like any other resource.
    // Otherwise (separate per-API objects, or not Reconfigurable) every API's resource is rebuilt
    // together.
    final Resource resource = server.getComposite(name)
        .orElseGet(() -> server.getResource(Resource.class, name));
    final Resource target = singleObject(resource);
    if (target instanceof Reconfigurable) {
      ((Reconfigurable) target).reconfigure(config, deps);
    } else {
      stopForRemoval(resource);
      server.removeResource(name);
      this.addResource(AddResourceRequest.newBuilder()
          .setConfig(config)
          .addAllDependencies(request.getDependenciesList())
          .build());
    }
  }

  /**
   * The object to reconfigure: the resource itself, or, for a composite whose APIs all map to the
   * same object, that object. A composite of separate per-API objects is returned as is (and is not
   * Reconfigurable), since reconfiguring each part could reconfigure shared state more than once.
   */
  private static Resource singleObject(final Resource resource) {
    if (!(resource instanceof MultiApiResource)) {
      return resource;
    }
    final MultiApiResource composite = (MultiApiResource) resource;
    final Set<Resource> distinct = Collections.newSetFromMap(new IdentityHashMap<>());
    for (final Subtype api : composite.getApis()) {
      composite.resourceForApi(api).ifPresent(distinct::add);
    }
    return distinct.size() == 1 ? distinct.iterator().next() : resource;
  }

  public void removeResource(final RemoveResourceRequest request) {
    final ResourceName name = Utils.resourceNameFromString(request.getName());
    final Resource resource = server.getComposite(name)
        .orElseGet(() -> server.getResource(Resource.class, name));
    try {
      stopForRemoval(resource);
    } finally {
      // For a composite, this removes every API's name and closes it once.
      server.removeResource(name);
    }
  }

  public synchronized ReadyResponse ready(final ReadyRequest request) {
    setParentAddress(request.getParentAddress());

    final Map<protoServiceSubtypePair, List<Model>> svcNameToModels = new HashMap<>();
    for (final SubtypeModel subtypeModel : Registry.registeredResourceCreators().keySet()) {
      final ResourceRegistration<?> registration = Registry.lookupSubtype(subtypeModel.subtype);
      final String serviceName = registration.getProtoServiceName();

      final protoServiceSubtypePair pair = new protoServiceSubtypePair(serviceName,
          subtypeModel.subtype);
      final List<Model> models = svcNameToModels.getOrDefault(pair, new ArrayList<>());
      models.add(subtypeModel.model);
      svcNameToModels.put(pair, models);
    }

    final List<HandlerDefinition> handlers = new ArrayList<>();
    for (final Map.Entry<protoServiceSubtypePair, List<Model>> entry : svcNameToModels.entrySet()) {
      final Robot.ResourceRPCSubtype rpcSubtype = Robot.ResourceRPCSubtype.newBuilder().
          setSubtype(Common.ResourceName.newBuilder().
              setNamespace(entry.getKey().subtype.getNamespace()).
              setType(entry.getKey().subtype.getResourceType()).
              setSubtype(entry.getKey().subtype.getResourceSubtype()).
              setName("").
              build()).
          setProtoService(entry.getKey().serviceName).
          build();
      handlers.add(HandlerDefinition.newBuilder().
          setSubtype(rpcSubtype).
          addAllModels(entry.getValue().stream().map(Model::toString).collect(Collectors.toList())).
          build());
    }
    final HandlerMap handlerMap = HandlerMap.newBuilder().
        addAllHandlers(handlers).build();
    return ReadyResponse.newBuilder().setReady(isReady).setHandlermap(handlerMap).build();
  }

  public Set<String> validateConfig(ValidateConfigRequest request) {
    final ComponentConfig config = request.getConfig();
    final Subtype subtype = new Subtype(config.getApi());
    final Model model = new Model(config.getModel());
    final Optional<Function<ComponentConfig, Set<String>>> validator =
        Registry.lookupValidator(subtype, model);
    if (!validator.isPresent()) {
      return Collections.emptySet();
    }
    return validator.get().apply(config);
  }

  private static class protoServiceSubtypePair {

    public final String serviceName;
    public final Subtype subtype;

    private protoServiceSubtypePair(String serviceName, Subtype subtype) {
      this.serviceName = serviceName;
      this.subtype = subtype;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (o == null || getClass() != o.getClass()) {
        return false;
      }
      protoServiceSubtypePair that = (protoServiceSubtypePair) o;
      return Objects.equals(serviceName, that.serviceName) && Objects.equals(subtype, that.subtype);
    }

    @Override
    public int hashCode() {
      return Objects.hash(serviceName, subtype);
    }
  }

  public static class ExceptionInterceptor implements ServerInterceptor {

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
        ServerCall<ReqT, RespT> serverCall,
        Metadata metadata,
        ServerCallHandler<ReqT, RespT> serverCallHandler
    ) {
      ServerCall.Listener<ReqT> listener = serverCallHandler.startCall(serverCall, metadata);
      return new ExceptionHandlingServerCallListener<>(listener, serverCall);
    }

    private static class ExceptionHandlingServerCallListener<ReqT, RespT>
        extends ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT> {

      private final ServerCall<ReqT, RespT> serverCall;

      ExceptionHandlingServerCallListener(ServerCall.Listener<ReqT> listener,
          ServerCall<ReqT, RespT> serverCall) {
        super(listener);
        this.serverCall = serverCall;
      }

      @Override
      public void onHalfClose() {
        try {
          super.onHalfClose();
        } catch (final Throwable t) {
          handleException(t);
          throw t;
        }
      }

      @Override
      public void onReady() {
        try {
          super.onReady();
        } catch (final Throwable t) {
          handleException(t);
          throw t;
        }
      }

      private void handleException(final Throwable t) {
        Metadata metadata = Status.trailersFromThrowable(t);
        if (metadata == null) {
          metadata = new Metadata();
        }
        serverCall.close(Status.fromThrowable(t), metadata);
      }
    }
  }
}
