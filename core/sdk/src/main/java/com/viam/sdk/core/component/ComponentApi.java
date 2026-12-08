package com.viam.sdk.core.component;

import com.google.protobuf.Struct;
import com.viam.common.v1.Common;
import com.viam.sdk.core.resource.ResourceApi;
import java.util.List;
import java.util.Optional;

/**
 * The methods every component API shares. See {@link ResourceApi}.
 */
public interface ComponentApi extends ResourceApi {

  /**
   * Get all geometries associated with the Component, in their current configuration, in the frame
   * of the Component.
   *
   * @return the geometries associated with the Component
   */
  List<Common.Geometry> getGeometries(Optional<Struct> extra);
}
