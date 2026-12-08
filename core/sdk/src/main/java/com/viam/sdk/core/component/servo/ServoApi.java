package com.viam.sdk.core.component.servo;

import com.google.protobuf.Struct;
import com.viam.sdk.core.component.ComponentApi;

/**
 * The servo API ({@code rdk:component:servo}). Implemented by {@link Servo}.
 */
public interface ServoApi extends ComponentApi {

  void move(int angle, Struct extra);

  int getPosition(Struct extra);

  void stop(Struct extra);

  /**
   * Stop the servo with no extra parameters. {@link Servo} overrides this, so a subclass that
   * overrides {@code Servo.stop()} is still called by the servo RPC service.
   */
  default void stop() {
    stop(Struct.getDefaultInstance());
  }

  boolean isMoving();
}
