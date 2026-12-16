package com.viam.sdk.core.component.gripper;

import com.google.protobuf.Struct;
import com.viam.sdk.core.component.ComponentApi;
import java.util.Optional;

/**
 * The gripper API ({@code rdk:component:gripper}). Implemented by {@link Gripper}.
 */
public interface GripperApi extends ComponentApi {

  void open(Optional<Struct> extra);

  boolean grab(Optional<Struct> extra);

  void stop(Optional<Struct> extra);

  boolean isMoving();
}
