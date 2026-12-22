package com.viam.sdk.java.examples;

import com.google.protobuf.Value;
import com.viam.sdk.core.component.movementsensor.MovementSensorApi;
import com.viam.sdk.core.component.sensor.SensorApi;
import com.viam.sdk.core.resource.CompositeResource;
import com.viam.sdk.core.resource.Resource;
import com.viam.sdk.core.robot.RobotClient;
import com.viam.sdk.core.robot.RobotClient.Options;
import com.viam.sdk.core.rpc.DialOptions;
import com.viam.sdk.java.RobotClientFactory;
import dev.onvoid.webrtc.media.MediaStream;
import java.util.Collections;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Uses the composite served by {@link Example4Server}: get the device once by name, then get each
 * of its APIs from that one handle.
 */
public class Example4Client {

  public static void main(final String[] args) {
    if (args.length < 1) {
      System.err.println("must supply grpc address");
      return;
    }
    final String grpcAddress = args[0];

    try (final RobotClientFactory robotClientFactory = new RobotClientFactory()) {
      final DialOptions<MediaStream> dialOpts = new DialOptions<>();
      dialOpts.insecure = true;

      final Logger logger = Logger.getAnonymousLogger();
      try (final RobotClient robotClient = robotClientFactory.dialDirectGRPC(
          grpcAddress,
          new Options.Builder<MediaStream>().setDialOptions(dialOpts).build())) {

        // One handle for the whole device, without naming an API.
        final Resource buoy = CompositeResource.namedFromProvider(robotClient, "buoy");
        logger.info("buoy serves " + CompositeResource.apisOf(buoy));

        // Each API comes out of the same handle. Both define getReadings, differently.
        final SensorApi sensor = CompositeResource.asType(buoy, SensorApi.class);
        final MovementSensorApi movementSensor =
            CompositeResource.asType(buoy, MovementSensorApi.class);
        logger.info("sensor readings: " + sensor.getReadings(Optional.empty()).getReadingsMap());
        logger.info("movement sensor readings: " + movementSensor.getReadings(Optional.empty()));

        // doCommand is implemented once, in the device's core, and uses both APIs' data.
        logger.info("summary: " + buoy.doCommand(Collections.singletonMap(
            "cmd", Value.newBuilder().setStringValue("summary").build())).getFieldsMap());
      }
    }
  }
}
