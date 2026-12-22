package com.viam.sdk.core.resource;

import com.viam.sdk.core.exception.DuplicateModelException;
import com.viam.sdk.core.exception.DuplicateResourceSubtypeException;
import com.viam.sdk.core.exception.ModelNotFoundException;
import com.viam.sdk.core.exception.ResourceSubtypeNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.logging.Logger;
import viam.app.v1.Robot;

/**
 * The global registry of robotic parts. **NB** The Registry should almost never be used directly
 * The Registry keeps track of the types of Resources that are available on robots using this SDK.
 * All the base resource types are pre-registered (e.g. Arm, Motor). If you create a new resource
 * type that is not an extension of any of the existing base resource types, then you must register
 * said resource using Registry.register(...)
 */
public class Registry {

  private static final Logger LOGGER = Logger.getLogger(Registry.class.getName());

  private static final Map<Subtype, ResourceRegistration<? extends Resource>> subtypes = new HashMap<>();

  /**
   * For each API registered with a class that stands for it (e.g. {@code CameraApi.class}), that
   * class mapped to the API. {@link #apiForResourceClass(Class)} reads it.
   */
  private static final Map<Class<?>, Subtype> apiByClass = new HashMap<>();
  private static final Map<SubtypeModel, ResourceCreatorRegistration> resources = new HashMap<>();

  /**
   * For each composite model (one model serving several APIs), the sorted set of APIs it serves.
   * Ordinary single-API models have no entry.
   */
  private static final Map<Model, List<Subtype>> multiApiByModel = new HashMap<>();

  /**
   * APIs that carry kinematics. A composite may serve at most one of them, because the frame system
   * gives each device a single kinematic model.
   */
  private static final Set<Subtype> KINEMATIC_APIS = new HashSet<>(Arrays.asList(
      new Subtype(Subtype.NAMESPACE_RDK, Subtype.RESOURCE_TYPE_COMPONENT, "arm"),
      new Subtype(Subtype.NAMESPACE_RDK, Subtype.RESOURCE_TYPE_COMPONENT, "gantry"),
      new Subtype(Subtype.NAMESPACE_RDK, Subtype.RESOURCE_TYPE_COMPONENT, "gripper")
  ));

  /**
   * Register a Subtype with the Registry
   *
   * @param registration Object containing registration data for the subtype
   * @param <ResourceT>  The resource type
   * @throws DuplicateResourceSubtypeException Thrown if the Subtype to register is already in the
   *                                           registry
   */
  public static synchronized <ResourceT extends Resource> void registerSubtype(
      ResourceRegistration<ResourceT> registration) throws DuplicateResourceSubtypeException {
    if (subtypes.containsKey(registration.getSubtype())) {
      throw new DuplicateResourceSubtypeException(registration.getSubtype());
    }

    subtypes.put(registration.getSubtype(), registration);
    registration.getApiClass().ifPresent(apiClass -> {
      final Subtype existing = apiByClass.put(apiClass, registration.getSubtype());
      if (existing != null && !existing.equals(registration.getSubtype())) {
        LOGGER.severe(String.format(
            "%s is registered as the class of API %s and now of API %s; asType will resolve it to the latter",
            apiClass.getName(), existing, registration.getSubtype()));
      }
    });
  }

  /**
   * The API a class stands for. A class registered with an API (e.g. {@code CameraApi}) gives that
   * API. Any other class gives the API of the one registered class it extends or implements (e.g.
   * {@code Camera} implements {@code CameraApi}); if it has none, or more than one, the result is
   * empty, since the choice would be a guess.
   *
   * @param resourceClass The class
   * @return The API, or empty
   */
  public static synchronized Optional<Subtype> apiForResourceClass(final Class<?> resourceClass) {
    final Subtype exact = apiByClass.get(resourceClass);
    if (exact != null) {
      return Optional.of(exact);
    }
    Subtype found = null;
    for (final Map.Entry<Class<?>, Subtype> entry : apiByClass.entrySet()) {
      if (!entry.getKey().isAssignableFrom(resourceClass)) {
        continue;
      }
      if (found != null && !found.equals(entry.getValue())) {
        return Optional.empty();
      }
      found = entry.getValue();
    }
    return Optional.ofNullable(found);
  }

  /**
   * Register a specific Model and validator function for the specific resource Subtype with the
   * Registry
   *
   * @param subtype      The Subtype of the resource
   * @param model        The Model of the resource
   * @param registration The registration functions of the model
   * @throws DuplicateModelException Thrown if the Subtype and Model pairing is already registered
   */
  public static synchronized void registerResourceCreator(
      final Subtype subtype,
      final Model model,
      final ResourceCreatorRegistration registration
  ) throws DuplicateModelException {
    final SubtypeModel key = new SubtypeModel(subtype, model);
    if (resources.containsKey(key)) {
      throw new DuplicateModelException(subtype, model);
    }
    // A model already declared as a composite may not also be registered under an API outside its
    // declared set: that API would be served by a separate, unrelated object.
    final List<Subtype> compositeApis = multiApiByModel.get(model);
    if (compositeApis != null && !compositeApis.contains(subtype)) {
      throw new DuplicateModelException(subtype, model);
    }

    resources.put(key, registration);
  }

  /**
   * Register one Model under several co-equal APIs (a "composite"). The single registration
   * (creator and validator) is registered under every API, and the set of APIs is recorded so it can
   * be read back with {@link #apisForModel(Model)}. With a single API this behaves like
   * {@link #registerResourceCreator(Subtype, Model, ResourceCreatorRegistration)}.
   *
   * <p>Everything is validated before anything is registered, so a failed call leaves the registry
   * unchanged.
   *
   * @param apis         The APIs the model serves; must be non-empty
   * @param model        The Model of the resource
   * @param registration The registration functions of the model
   * @throws IllegalArgumentException if apis is empty or contains more than one kinematic API (arm,
   *                                  gantry, gripper)
   * @throws DuplicateModelException  if the model is already registered under any API
   */
  public static synchronized void registerMultiApi(
      final List<Subtype> apis,
      final Model model,
      final ResourceCreatorRegistration registration
  ) throws DuplicateModelException {
    if (apis == null || apis.isEmpty()) {
      throw new IllegalArgumentException(
          String.format("registerMultiApi requires at least one API for model %s", model));
    }
    final List<Subtype> sorted = sortApis(apis);

    final long kinematic = sorted.stream().filter(KINEMATIC_APIS::contains).count();
    if (kinematic > 1) {
      throw new IllegalArgumentException(String.format(
          "model %s registers %d kinematic APIs; a composite may serve at most one (arm, gantry, or gripper)",
          model, kinematic));
    }

    for (final SubtypeModel existing : resources.keySet()) {
      if (existing.model.equals(model)) {
        throw new DuplicateModelException(existing.subtype, model);
      }
    }

    for (final Subtype api : sorted) {
      resources.put(new SubtypeModel(api, model), registration);
    }
    if (sorted.size() > 1) {
      multiApiByModel.put(model, sorted);
    }
  }

  /**
   * The APIs a composite model serves, sorted by API string (so the first is the canonical API).
   * Returns an empty list for an ordinary single-API model or an unregistered model.
   *
   * @param model The Model of the resource
   * @return The sorted APIs, or an empty list
   */
  public static synchronized List<Subtype> apisForModel(final Model model) {
    final List<Subtype> apis = multiApiByModel.get(model);
    if (apis == null) {
      return Collections.emptyList();
    }
    return new ArrayList<>(apis);
  }

  /**
   * Every API the given model is registered under, sorted, whether or not it was declared a
   * composite. Used to catch a model registered under several APIs one at a time, which would build
   * a separate, unrelated object per API instead of one composite.
   *
   * @param model The Model of the resource
   * @return The sorted APIs, or an empty list if the model is not registered
   */
  public static synchronized List<Subtype> registeredApisForModel(final Model model) {
    final List<Subtype> apis = new ArrayList<>();
    for (final SubtypeModel key : resources.keySet()) {
      if (key.model.equals(model)) {
        apis.add(key.subtype);
      }
    }
    return sortApis(apis);
  }

  /**
   * Dedupe and sort APIs by their "namespace:type:subtype" string. This matches the RDK's ordering,
   * so every SDK picks the same canonical API for a composite.
   */
  static List<Subtype> sortApis(final Iterable<Subtype> apis) {
    final List<Subtype> list = new ArrayList<>();
    for (final Subtype api : apis) {
      if (!list.contains(api)) {
        list.add(api);
      }
    }
    list.sort(Comparator.comparing(Subtype::toString));
    return list;
  }

  /**
   * Lookup and retrieve a registered Subtype by its name
   *
   * @param subtype The subtype of the resource
   * @return The registration object of the resource
   */
  public static synchronized ResourceRegistration<?> lookupSubtype(final Subtype subtype) {
    if (!subtypes.containsKey(subtype)) {
      throw new ResourceSubtypeNotFoundException(subtype);
    }
    return subtypes.get(subtype);
  }

  public static synchronized ResourceCreator lookupResourceCreator(final Subtype subtype,
      final Model model) {
    final SubtypeModel key = new SubtypeModel(subtype, model);
    if (!resources.containsKey(key)) {
      throw new ModelNotFoundException(subtype, model);
    }
    return resources.get(key).getCreator();
  }

  /**
   * Lookup and retrieve a registered validator function by its subtype and model. If there is none,
   * return None
   *
   * @param subtype The Subtype of the resource
   * @param model   The Model of the resource
   * @return The function to validate the resource
   */
  public static synchronized Optional<Function<Robot.ComponentConfig, Set<String>>> lookupValidator(
      final Subtype subtype, final Model model) {
    final SubtypeModel key = new SubtypeModel(subtype, model);
    if (!resources.containsKey(key)) {
      return Optional.empty();
    }
    return resources.get(key).getValidateConfig();
  }

  /**
   * The dictionary of all registered resources - Key: Subtype of the resource - Value: The
   * registration object for the resource
   *
   * @return All registered resources
   */
  public static synchronized Map<Subtype, ResourceRegistration<?>> registeredSubtypes() {
    return new HashMap<>(subtypes);
  }

  /**
   * The dictionary of all registered resources - Key: subtype/model - Value: The
   * ResourceCreatorRegistration for the resource
   *
   * @return All registered resources
   */
  public static synchronized Map<SubtypeModel, ResourceCreatorRegistration> registeredResourceCreators() {
    return new HashMap<>(resources);
  }

  public static class SubtypeModel {

    public final Subtype subtype;
    public final Model model;

    public SubtypeModel(final Subtype subtype, final Model model) {
      this.subtype = subtype;
      this.model = model;
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) {
        return true;
      }
      if (o == null || getClass() != o.getClass()) {
        return false;
      }
      SubtypeModel that = (SubtypeModel) o;
      return Objects.equals(subtype, that.subtype) && Objects.equals(model,
          that.model);
    }

    @Override
    public int hashCode() {
      return Objects.hash(subtype, model);
    }
  }
}
