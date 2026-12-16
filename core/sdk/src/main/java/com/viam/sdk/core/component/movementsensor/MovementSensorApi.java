package com.viam.sdk.core.component.movementsensor;

import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import com.viam.common.v1.Common.Orientation;
import com.viam.common.v1.Common.Vector3;
import com.viam.component.movementsensor.v1.Movementsensor.GetAccuracyResponse;
import com.viam.component.movementsensor.v1.Movementsensor.GetPositionResponse;
import com.viam.component.movementsensor.v1.Movementsensor.GetPropertiesResponse;
import com.viam.sdk.core.component.ComponentApi;
import java.util.Map;
import java.util.Optional;

/**
 * The movement sensor API ({@code rdk:component:movement_sensor}). Implemented by
 * {@link MovementSensor}.
 */
public interface MovementSensorApi extends ComponentApi {

  Vector3 getLinearVelocity(Optional<Struct> extra);

  Vector3 getAngularVelocity(Optional<Struct> extra);

  double getCompassHeading(Optional<Struct> extra);

  Orientation getOrientation(Optional<Struct> extra);

  GetPositionResponse getPosition(Optional<Struct> extra);

  GetPropertiesResponse getProperties(Optional<Struct> extra);

  GetAccuracyResponse getAccuracy(Optional<Struct> extra);

  Vector3 getLinearAcceleration(Optional<Struct> extra);

  Map<String, Value> getReadings(Optional<Struct> extra);
}
