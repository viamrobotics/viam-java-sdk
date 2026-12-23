package com.viam.sdk.java.examples;

import com.google.protobuf.Value;
import com.viam.sdk.core.component.camera.Camera;
import com.viam.sdk.core.component.movementsensor.MovementSensorApi;
import com.viam.sdk.core.component.sensor.Sensor;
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
 * Uses the two devices served by {@link Example4Server}. Each can be reached through the usual
 * per-API getters, or fetched once by name and asked for any of its APIs.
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

        // The per-API getters work as for any resource: same name, one getter per API.
        final Camera comboCamera = Camera.fromRobot(robotClient, "combo");
        final Sensor comboSensor = Sensor.fromRobot(robotClient, "combo");
        logger.info("combo images: " + comboCamera.getImages().getKey().size());
        logger.info("combo readings: "
            + comboSensor.getReadings(Optional.empty()).getReadingsMap());

        // Or get one handle for the whole device, without naming an API.
        final Resource buoy = CompositeResource.namedFromProvider(robotClient, "buoy");
        logger.info("buoy serves " + CompositeResource.apisOf(buoy));

        // Each API comes out of the same handle. Both define getReadings, differently.
        final SensorApi sensor = CompositeResource.asType(buoy, SensorApi.class);
        final MovementSensorApi movementSensor =
            CompositeResource.asType(buoy, MovementSensorApi.class);
        logger.info("buoy sensor readings: "
            + sensor.getReadings(Optional.empty()).getReadingsMap());
        logger.info("buoy movement sensor readings: "
            + movementSensor.getReadings(Optional.empty()));

        // doCommand is implemented once, in the buoy's core, and uses both APIs' data.
        logger.info("buoy summary: " + buoy.doCommand(Collections.singletonMap(
            "cmd", Value.newBuilder().setStringValue("summary").build())).getFieldsMap());
      }
    }
  }
}
