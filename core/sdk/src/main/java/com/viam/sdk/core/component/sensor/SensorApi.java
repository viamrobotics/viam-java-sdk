package com.viam.sdk.core.component.sensor;

import com.google.protobuf.Struct;
import com.viam.common.v1.Common.GetReadingsResponse;
import com.viam.sdk.core.component.ComponentApi;
import java.util.Optional;

/**
 * The sensor API ({@code rdk:component:sensor}). Implemented by {@link Sensor}.
 */
public interface SensorApi extends ComponentApi {

  GetReadingsResponse getReadings(Optional<Struct> extra);
}
