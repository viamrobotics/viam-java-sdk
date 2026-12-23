package com.viam.sdk.core.resource;

import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import com.viam.common.v1.Common;
import com.viam.robot.v1.Robot.Status;
import com.viam.sdk.core.exception.ResourceNotFoundException;
import com.viam.sdk.core.robot.RobotClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * A resource that serves more than one co-equal API under a single name (a "composite"), for
 * example one device that is both a camera and a movement sensor. It has one name, plus one
 * sub-resource per API it serves: the object that carries that API's methods.
 *
 * <p>The canonical API is the sorted-first API. The composite itself is named under the canonical
 * API, and the methods every resource shares ({@link #doCommand}, {@link #createStatus}) are routed
 * to the canonical sub-resource, since they are implemented once rather than per API.
 * {@link #close()} closes each distinct sub-resource exactly once.
 *
 * <p>Build one with {@link #compose(Resource...)} from per-API sub-resources (for example facades
 * that extend {@code Camera} and {@code MovementSensor} and share one underlying object).
 */
public final class CompositeResource extends Resource {

  private final Map<Subtype, Resource> byApi;
  private final List<Subtype> apis;

  /**
   * Assemble a composite from a map of API to the sub-resource serving it.
   *
   * @param name  The shared (bare) name of the composite, e.g. "my-device"
   * @param byApi Each served API mapped to its sub-resource; must be non-empty. It is copied.
   * @throws IllegalArgumentException if byApi is empty or holds a null, or if a sub-resource is
   *                                  not named {@code name}
   */
  public CompositeResource(final String name, final Map<Subtype, Resource> byApi) {
    this(name, copyChecked(name, byApi), Registry.sortApis(byApi.keySet()));
  }

  private CompositeResource(final String name, final Map<Subtype, Resource> byApi,
      final List<Subtype> sortedApis) {
    super(sortedApis.get(0), named(sortedApis.get(0), name));
    this.byApi = byApi;
    this.apis = Collections.unmodifiableList(sortedApis);
  }

  private static Map<Subtype, Resource> copyChecked(final String name,
      final Map<Subtype, Resource> byApi) {
    if (byApi == null || byApi.isEmpty()) {
      throw new IllegalArgumentException("A composite resource requires at least one API");
    }
    for (final Map.Entry<Subtype, Resource> entry : byApi.entrySet()) {
      if (entry.getKey() == null || entry.getValue() == null) {
        throw new IllegalArgumentException("A composite resource cannot hold null APIs or resources");
      }
      final String subName = entry.getValue().getName().getName();
      if (!subName.equals(name)) {
        throw new IllegalArgumentException(String.format(
            "A composite resource has one name, but \"%s\" was given a sub-resource named \"%s\" for API %s",
            name, subName, entry.getKey()));
      }
    }
    return new HashMap<>(byApi);
  }

  /**
   * Assemble a composite from per-API sub-resources. Each sub-resource serves the API it was
   * created with ({@link Resource#getSubtype()}).
   *
   * @param subs The sub-resources, one per API
   * @return The composite
   * @throws IllegalArgumentException if no subs are given, if a sub is null, if two subs serve the
   *                                  same API, or if the subs do not share one name
   */
  public static CompositeResource compose(final Resource... subs) {
    if (subs == null || subs.length == 0) {
      throw new IllegalArgumentException("compose requires at least one sub-resource");
    }
    for (final Resource sub : subs) {
      if (sub == null) {
        throw new IllegalArgumentException("compose was given a null sub-resource");
      }
    }
    final String name = subs[0].getName().getName();
    final Map<Subtype, Resource> byApi = new HashMap<>();
    for (final Resource sub : subs) {
      if (byApi.containsKey(sub.getSubtype())) {
        throw new IllegalArgumentException(String.format(
            "compose was given more than one sub-resource for API %s", sub.getSubtype()));
      }
      byApi.put(sub.getSubtype(), sub);
    }
    return new CompositeResource(name, byApi);
  }

  /**
   * Get the part of a resource that serves the given API. For a composite this is its sub-resource
   * for that API; for an ordinary resource it is the resource itself, if it serves that API.
   *
   * @param resource The resource, composite or not
   * @param api      The API
   * @return The resource serving the API, or empty
   */
  public static Optional<Resource> subresourceForApi(final Resource resource, final Subtype api) {
    if (resource instanceof CompositeResource) {
      return ((CompositeResource) resource).resourceForApi(api);
    }
    if (resource.getSubtype().equals(api)) {
      return Optional.of(resource);
    }
    return Optional.empty();
  }

  /**
   * Get a resource as a more specific type, e.g. {@code asType(res, CameraApi.class)}.
   *
   * <p>A resource that already is of that type is returned as is. For a composite, the class picks
   * the API (see {@link Registry#apiForResourceClass(Class)}) and the result is the sub-resource
   * serving that API, never another API's sub-resource that happens to be of the same type.
   *
   * @param resource      The resource, composite or not
   * @param resourceClass The type to return, e.g. {@code CameraApi.class} or {@code Camera.class}
   * @param <T>           The type to return
   * @return The typed resource
   * @throws ClassCastException if the resource is not of that type and does not serve its API
   */
  public static <T> T asType(final Resource resource, final Class<T> resourceClass) {
    if (resourceClass.isInstance(resource)) {
      return resourceClass.cast(resource);
    }
    if (resource instanceof CompositeResource) {
      final Optional<Resource> sub = Registry.apiForResourceClass(resourceClass)
          .flatMap(((CompositeResource) resource)::resourceForApi);
      if (sub.isPresent() && resourceClass.isInstance(sub.get())) {
        return resourceClass.cast(sub.get());
      }
    }
    throw new ClassCastException(String.format(
        "resource \"%s\" serving %s is not a %s",
        resource.getName().getName(), apisOf(resource), resourceClass.getName()));
  }

  /**
   * Get a resource by name alone, without naming its API.
   *
   * <p>A name served under one API gives that resource. A name served under several APIs gives one
   * composite covering all of them; get one API out of it with {@link #asType(Resource, Class)}.
   *
   * @param robot The machine connection
   * @param name  The name of the resource
   * @return The resource
   * @throws ResourceNotFoundException if the machine has no resource with that name
   */
  public static Resource namedFromProvider(final RobotClient robot, final String name) {
    return robot.getResourceByName(name);
  }

  /**
   * Get a resource by name alone from a set of resources, such as the dependencies passed to a
   * resource in a module. See {@link #namedFromProvider(RobotClient, String)}.
   *
   * <p>If nothing has that exact name, a remote resource is matched by its short name ({@code arm}
   * for {@code remote:arm}), as long as only one resource has that short name.
   *
   * @param resources The resources to look in
   * @param name      The name of the resource
   * @return The resource
   * @throws ResourceNotFoundException if no resource has that name
   * @throws IllegalArgumentException  if the name is a short name that several resources share
   */
  public static Resource namedFromProvider(final Map<Common.ResourceName, Resource> resources,
      final String name) {
    Map<Subtype, Resource> byApi = withName(resources, name);
    String fullName = name;
    if (byApi.isEmpty()) {
      final Set<String> fullNames = new TreeSet<>();
      for (final Common.ResourceName resourceName : resources.keySet()) {
        if (shortName(resourceName.getName()).equals(name)) {
          fullNames.add(resourceName.getName());
        }
      }
      if (fullNames.size() > 1) {
        throw new IllegalArgumentException(String.format(
            "several resources share the short name \"%s\" (%s); use the full name instead",
            name, String.join(", ", fullNames)));
      }
      if (fullNames.isEmpty()) {
        throw new ResourceNotFoundException("resource", name);
      }
      fullName = fullNames.iterator().next();
      byApi = withName(resources, fullName);
    }
    if (byApi.size() == 1) {
      return byApi.values().iterator().next();
    }
    // Name the composite as its parts name themselves. That can differ from the name they are
    // listed under: a dependency listed as "dev" may be a remote's resource named "remote:dev".
    return new CompositeResource(byApi.values().iterator().next().getName().getName(), byApi);
  }

  private static String shortName(final String name) {
    return name.substring(name.lastIndexOf(':') + 1);
  }

  /** Every resource with exactly the given name, by the API it is served under. */
  private static Map<Subtype, Resource> withName(
      final Map<Common.ResourceName, Resource> resources, final String name) {
    final Map<Subtype, Resource> byApi = new HashMap<>();
    for (final Map.Entry<Common.ResourceName, Resource> entry : resources.entrySet()) {
      if (entry.getKey().getName().equals(name)) {
        byApi.put(Subtype.fromResourceName(entry.getKey()), entry.getValue());
      }
    }
    return byApi;
  }

  /**
   * The APIs a resource serves: every API of a composite, or the single API of an ordinary resource.
   *
   * @param resource The resource
   * @return The APIs, sorted for a composite
   */
  public static List<Subtype> apisOf(final Resource resource) {
    if (resource instanceof CompositeResource) {
      return ((CompositeResource) resource).getApis();
    }
    return Collections.singletonList(resource.getSubtype());
  }

  /**
   * The distinct objects behind a resource, each once, in the order of its APIs. For a composite
   * whose APIs share one object this is that one object; for an ordinary resource it is the
   * resource itself. Use it to act on each object once (close, stop, reconfigure).
   *
   * @param resource The resource, composite or not
   * @return The distinct objects
   */
  public static List<Resource> distinctSubresources(final Resource resource) {
    if (!(resource instanceof CompositeResource)) {
      return Collections.singletonList(resource);
    }
    final CompositeResource composite = (CompositeResource) resource;
    final Set<Resource> seen = Collections.newSetFromMap(new IdentityHashMap<>());
    final List<Resource> distinct = new ArrayList<>();
    for (final Subtype api : composite.apis) {
      final Resource sub = composite.byApi.get(api);
      if (seen.add(sub)) {
        distinct.add(sub);
      }
    }
    return distinct;
  }

  /**
   * Get the sub-resource serving the given API.
   *
   * @param api The API
   * @return The sub-resource, or empty if this composite does not serve the API
   */
  public Optional<Resource> resourceForApi(final Subtype api) {
    return Optional.ofNullable(byApi.get(api));
  }

  /**
   * The APIs this composite serves, sorted by API string. The first entry is the canonical API.
   *
   * @return The sorted APIs
   */
  public List<Subtype> getApis() {
    return apis;
  }

  private Resource canonicalSub() {
    return byApi.get(apis.get(0));
  }

  @Override
  public Struct doCommand(final Map<String, Value> command) {
    return canonicalSub().doCommand(command);
  }

  @Override
  public Status createStatus() {
    return canonicalSub().createStatus();
  }

  /**
   * Close each distinct sub-resource once. Facades that share one underlying object may each close
   * it, so sub-resource close methods must be idempotent, as for any resource. Every sub-resource is
   * closed even if one fails; the first failure is rethrown with the rest attached as suppressed.
   */
  @Override
  public void close() {
    RuntimeException failure = null;
    for (final Resource sub : distinctSubresources(this)) {
      try {
        sub.close();
      } catch (final RuntimeException e) {
        if (failure == null) {
          failure = e;
        } else {
          failure.addSuppressed(e);
        }
      }
    }
    if (failure != null) {
      throw failure;
    }
  }
}
