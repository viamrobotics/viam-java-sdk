package com.viam.sdk.core.resource;

import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import java.util.Map;

/**
 * The methods every resource API shares. Each API has its own interface extending this one (for
 * example {@code CameraApi}), which is what that API's RPC service calls into.
 *
 * <p>Because APIs are interfaces, one object can serve several of them: a class that extends
 * {@code Component} and implements both {@code CameraApi} and {@code SensorApi} can be registered
 * under both APIs with {@link Registry#registerMultiApi}. Shared methods such as {@link #doCommand}
 * are implemented once.
 *
 * <p>This does not work when two APIs declare the same method with different return types, for
 * example {@code getReadings} on the sensor, movement sensor and power sensor APIs. For those, write
 * one facade per API and combine them with {@link CompositeResource#compose}.
 */
public interface ResourceApi {

  /**
   * Send/Receive arbitrary commands to the Resource
   *
   * @param command the command to execute
   * @return result of the executed command
   */
  Struct doCommand(Map<String, Value> command);
}
