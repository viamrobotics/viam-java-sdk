package com.viam.sdk.core.resource;

import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import com.viam.robot.v1.Robot.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * The default {@link MultiApiResource}: one name, plus one sub-resource per API it serves.
 *
 * <p>The canonical API is the sorted-first API. The composite itself is named under the canonical
 * API, and the methods every resource shares ({@link #doCommand}, {@link #createStatus}) are routed
 * to the canonical sub-resource, since they are implemented once rather than per API.
 * {@link #close()} closes each distinct sub-resource exactly once.
 *
 * <p>Build one with {@link #compose(Resource...)} from per-API sub-resources (for example facades
 * that extend {@code Camera} and {@code MovementSensor} and share one underlying object).
 */
public final class CompositeResource extends Resource implements MultiApiResource {

  private final Map<Subtype, Resource> byApi;
  private final List<Subtype> apis;

  /**
   * Assemble a composite from a map of API to the sub-resource serving it. Prefer
   * {@link #compose(Resource...)}, which also checks the sub-resources agree.
   *
   * @param name  The shared (bare) name of the composite, e.g. "my-device"
   * @param byApi Each served API mapped to its sub-resource; must be non-empty. It is copied.
   */
  public CompositeResource(final String name, final Map<Subtype, Resource> byApi) {
    this(name, copyNonEmpty(byApi), Registry.sortApis(byApi.keySet()));
  }

  private CompositeResource(final String name, final Map<Subtype, Resource> byApi,
      final List<Subtype> sortedApis) {
    super(sortedApis.get(0), named(sortedApis.get(0), name));
    this.byApi = byApi;
    this.apis = Collections.unmodifiableList(sortedApis);
  }

  private static Map<Subtype, Resource> copyNonEmpty(final Map<Subtype, Resource> byApi) {
    if (byApi == null || byApi.isEmpty()) {
      throw new IllegalArgumentException("A composite resource requires at least one API");
    }
    for (final Map.Entry<Subtype, Resource> entry : byApi.entrySet()) {
      if (entry.getKey() == null || entry.getValue() == null) {
        throw new IllegalArgumentException("A composite resource cannot hold null APIs or resources");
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
   * @throws IllegalArgumentException if no subs are given, if two subs serve the same API, or if the
   *                                  subs do not share one name
   */
  public static CompositeResource compose(final Resource... subs) {
    if (subs == null || subs.length == 0) {
      throw new IllegalArgumentException("compose requires at least one sub-resource");
    }
    final String name = subs[0].getName().getName();
    final Map<Subtype, Resource> byApi = new HashMap<>();
    for (final Resource sub : subs) {
      if (sub == null) {
        throw new IllegalArgumentException("compose was given a null sub-resource");
      }
      if (!sub.getName().getName().equals(name)) {
        throw new IllegalArgumentException(String.format(
            "compose was given sub-resources with mismatched names: \"%s\" and \"%s\"",
            name, sub.getName().getName()));
      }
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
    if (resource instanceof MultiApiResource) {
      return ((MultiApiResource) resource).resourceForApi(api);
    }
    if (resource.getSubtype().equals(api)) {
      return Optional.of(resource);
    }
    return Optional.empty();
  }

  /**
   * Get the part of a resource that serves the given API, as a specific type.
   *
   * @param resource      The resource, composite or not
   * @param api           The API
   * @param resourceClass The type to return, e.g. {@code Camera.class}
   * @param <T>           The type to return
   * @return The typed resource, or empty if it does not serve the API or is not of that type
   */
  public static <T> Optional<T> asType(final Resource resource, final Subtype api,
      final Class<T> resourceClass) {
    return subresourceForApi(resource, api)
        .filter(resourceClass::isInstance)
        .map(resourceClass::cast);
  }

  /**
   * The APIs a resource serves: every API of a composite, or the single API of an ordinary resource.
   *
   * @param resource The resource
   * @return The APIs, sorted for a composite
   */
  public static List<Subtype> apisOf(final Resource resource) {
    if (resource instanceof MultiApiResource) {
      return ((MultiApiResource) resource).getApis();
    }
    return Collections.singletonList(resource.getSubtype());
  }

  @Override
  public Optional<Resource> resourceForApi(final Subtype api) {
    return Optional.ofNullable(byApi.get(api));
  }

  @Override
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
    final Set<Resource> seen = Collections.newSetFromMap(new IdentityHashMap<>());
    RuntimeException failure = null;
    for (final Subtype api : apis) {
      final Resource sub = byApi.get(api);
      if (!seen.add(sub)) {
        continue;
      }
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
