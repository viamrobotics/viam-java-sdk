package com.viam.sdk.core.component.powersensor;

import com.google.protobuf.Struct;
import com.viam.sdk.core.component.ComponentApi;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

/**
 * The power sensor API ({@code rdk:component:power_sensor}). Implemented by {@link PowerSensor}.
 */
public interface PowerSensorApi extends ComponentApi {

  Entry<Double, Boolean> getVoltage(Optional<Struct> extra);

  Entry<Double, Boolean> getCurrent(Optional<Struct> extra);

  double getPower(Optional<Struct> extra);

  Map<String, Object> getReadings(Optional<Struct> extra);
}
