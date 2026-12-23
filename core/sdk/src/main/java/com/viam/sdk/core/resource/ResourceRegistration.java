package com.viam.sdk.core.resource;

import com.viam.sdk.core.rpc.Channel;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * An object representing a resource to be registered. This object is generic over the ResourceBase,
 * and it includes various functionality for the resource, such as creating its RPC client or
 * status. If creating a custom Resource type, you should register the resource by creating a
 * ResourceRegistration object and registering it to the Registry.
 */
public class ResourceRegistration<ResourceT extends Resource> {

  private final Subtype subtype;
  private final String protoServiceName;
  private final Class<?> apiClass;
  private final Function<ResourceManager, ? extends ResourceRPCService<?>> createRPCService;
  private final BiFunction<String, Channel, ResourceT> createRPCClient;

  public ResourceRegistration(
      final Subtype subtype,
      final String protoServiceName,
      final Function<ResourceManager, ? extends ResourceRPCService<?>> createRPCService,
      final BiFunction<String, Channel, ResourceT> createRPCClient
  ) {
    this(subtype, protoServiceName, null, createRPCService, createRPCClient);
  }

  /**
   * @param apiClass The class that stands for this API, e.g. {@code CameraApi.class}. It lets
   *                 {@link CompositeResource#asType(Resource, Class)} find this API from the class
   *                 alone. May be null.
   */
  public ResourceRegistration(
      final Subtype subtype,
      final String protoServiceName,
      final Class<?> apiClass,
      final Function<ResourceManager, ? extends ResourceRPCService<?>> createRPCService,
      final BiFunction<String, Channel, ResourceT> createRPCClient
  ) {
    this.subtype = subtype;
    this.protoServiceName = protoServiceName;
    this.apiClass = apiClass;
    this.createRPCService = createRPCService;
    this.createRPCClient = createRPCClient;
  }

  public ResourceRegistration(
      final Subtype subtype,
      final String protoServiceName,
      final BiFunction<String, Channel, ResourceT> createRPCClient
  ) {
    this(subtype, protoServiceName, null, null, createRPCClient);
  }

  /**
   * @param apiClass The class that stands for this API, e.g. {@code DataManager.class}. It lets
   *                 {@link CompositeResource#asType(Resource, Class)} find this API from the class
   *                 alone. May be null.
   */
  public ResourceRegistration(
      final Subtype subtype,
      final String protoServiceName,
      final Class<?> apiClass,
      final BiFunction<String, Channel, ResourceT> createRPCClient
  ) {
    this(subtype, protoServiceName, apiClass, null, createRPCClient);
  }

  /**
   * The class that stands for this API: its interface (e.g. {@code CameraApi}) where there is one,
   * otherwise its resource class (e.g. {@code DataManager}). Empty if the registration did not
   * give one.
   */
  public Optional<Class<?>> getApiClass() {
    return Optional.ofNullable(apiClass);
  }

  /**
   * The factory for this API's RPC service. The service is typed by the API's interface (e.g.
   * {@code CameraApi}) rather than by ResourceT (the client's class, e.g. {@code Camera}), so that
   * any object implementing the interface can be served, including one that serves several APIs.
   */
  public Optional<Function<ResourceManager, ? extends ResourceRPCService<?>>> getCreateRPCService() {
    return Optional.ofNullable(createRPCService);
  }

  public BiFunction<String, Channel, ResourceT> getCreateRPCClient() {
    return createRPCClient;
  }

  public Subtype getSubtype() {
    return subtype;
  }

  public String getProtoServiceName() {
    return protoServiceName;
  }
}
