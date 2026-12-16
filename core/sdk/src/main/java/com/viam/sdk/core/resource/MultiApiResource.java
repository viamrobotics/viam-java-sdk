package com.viam.sdk.core.resource;

import java.util.List;
import java.util.Optional;

/**
 * A resource that serves more than one co-equal API under a single name (a "composite"). For
 * example, one device that is both a camera and a movement sensor.
 *
 * <p>Each API is served by a sub-resource: the object that carries that API's methods. Use
 * {@link #resourceForApi(Subtype)} to get it.
 */
public interface MultiApiResource {

  /**
   * Get the sub-resource serving the given API.
   *
   * @param api The API
   * @return The sub-resource, or empty if this composite does not serve the API
   */
  Optional<Resource> resourceForApi(Subtype api);

  /**
   * The APIs this composite serves, sorted by API string. The first entry is the canonical API.
   *
   * @return The sorted APIs
   */
  List<Subtype> getApis();
}
