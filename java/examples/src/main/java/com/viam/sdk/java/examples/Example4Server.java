package com.viam.sdk.java.examples;

import com.google.protobuf.ByteString;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import com.viam.common.v1.Common.GeoPoint;
import com.viam.common.v1.Common.GetReadingsResponse;
import com.viam.common.v1.Common.Orientation;
import com.viam.common.v1.Common.ResponseMetadata;
import com.viam.common.v1.Common.Vector3;
import com.viam.component.camera.v1.Camera.Image;
import com.viam.component.movementsensor.v1.Movementsensor.GetAccuracyResponse;
import com.viam.component.movementsensor.v1.Movementsensor.GetPositionResponse;
import com.viam.component.movementsensor.v1.Movementsensor.GetPropertiesResponse;
import com.viam.robot.v1.Robot.Status;
import com.viam.sdk.core.component.Component;
import com.viam.sdk.core.component.camera.Camera;
import com.viam.sdk.core.component.camera.CameraApi;
import com.viam.sdk.core.component.movementsensor.MovementSensor;
import com.viam.sdk.core.component.sensor.Sensor;
import com.viam.sdk.core.component.sensor.SensorApi;
import com.viam.sdk.core.resource.CompositeResource;
import com.viam.sdk.core.resource.Model;
import com.viam.sdk.core.resource.ModelFamily;
import com.viam.sdk.core.resource.Registry;
import com.viam.sdk.core.resource.ResourceCreatorRegistration;
import com.viam.sdk.core.rpc.Server;
import io.grpc.ServerBuilder;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/**
 * Two devices that each serve more than one API as a single resource.
 *
 * <p><b>{@link CameraSensor}</b> ("combo") is a camera and a sensor. The two APIs share no method
 * name, so one class implements both interfaces directly.
 *
 * <p><b>The buoy</b> is a sensor and a movement sensor. Both APIs define {@code getReadings}, with
 * different return types, so one class cannot implement both. It is written as three classes:
 *
 * <ul>
 *   <li>{@link Device}, the shared core. It owns all state and all behavior, including the one
 *   {@code doCommand} and the one status. It implements no API.</li>
 *   <li>{@link SensorSide} and {@link MovementSensorSide}, one facade per API. Each only forwards
 *   to the core.</li>
 * </ul>
 *
 * <p>Keep the logic in the core, not in the facades. A composite sends {@code doCommand} and status
 * to the facade of its first API only (here movement sensor, since APIs are sorted by name), and a
 * facade can only reach its own API's methods. With the logic in the core, every facade gives the
 * same answer, and {@code doCommand} can use both APIs' data.
 *
 * <p>This example serves the devices directly. In a module, call {@link #register()} before
 * starting the module instead; the module then builds each device from its config.
 */
public class Example4Server {

  private static final ModelFamily FAMILY = new ModelFamily("viam", "example");
  public static final Model CAMERA_SENSOR_MODEL = new Model(FAMILY, "camera-sensor");
  public static final Model BUOY_MODEL = new Model(FAMILY, "weather-buoy");

  public static void main(final String[] args) {
    int port = 50051;
    if (args.length > 0) {
      port = Integer.parseInt(args[0]);
    }

    final Logger logger = Logger.getAnonymousLogger();
    logger.info(String.format(Locale.getDefault(), "Serving on localhost:%d", port));
    try (Server server = new Server(
        List.of(createCameraSensor("combo"), createBuoy("buoy")), ServerBuilder.forPort(port))) {
      server.start();
    }
  }

  /**
   * Build the camera + sensor device: one object, served under both APIs.
   *
   * <p>A module does this wrapping itself when the model's creator returns a single object, so in
   * a module the creator is just {@code new CameraSensor(config.getName())}; see
   * {@link #register()}.
   */
  public static CompositeResource createCameraSensor(final String name) {
    final CameraSensor device = new CameraSensor(name);
    return new CompositeResource(name, Map.of(Camera.SUBTYPE, device, Sensor.SUBTYPE, device));
  }

  /**
   * Build the buoy: one core, and one facade per API over it.
   */
  public static CompositeResource createBuoy(final String name) {
    final Device device = new Device();
    return CompositeResource.compose(
        new SensorSide(name, device),
        new MovementSensorSide(name, device));
  }

  /**
   * Register both models for use in a module. One registration covers every API of a model.
   */
  public static void register() {
    Registry.registerMultiApi(
        Arrays.asList(Camera.SUBTYPE, Sensor.SUBTYPE),
        CAMERA_SENSOR_MODEL,
        new ResourceCreatorRegistration(
            (config, dependencies) -> new CameraSensor(config.getName()),
            config -> new HashSet<>()));
    Registry.registerMultiApi(
        Arrays.asList(Sensor.SUBTYPE, MovementSensor.SUBTYPE),
        BUOY_MODEL,
        new ResourceCreatorRegistration(
            (config, dependencies) -> createBuoy(config.getName()),
            config -> new HashSet<>()));
  }

  /**
   * One class that is both a camera and a sensor. The two APIs share no method name, so it
   * implements both interfaces directly and needs no facades. doCommand, status and close are
   * inherited once, like any other resource.
   */
  public static class CameraSensor extends Component implements CameraApi, SensorApi {

    // A 1x1 PNG, so the camera has something to return.
    private static final ByteString PIXEL = ByteString.fromHex(
        "89504e470d0a1a0a0000000d49484452000000010000000108060000001f15c489"
            + "0000000d49444154789c6360606060000000050001a5f645400000000049454e44ae426082");

    public CameraSensor(final String name) {
      // A resource has one name. Any one of its APIs will do for it.
      super(Camera.SUBTYPE, Camera.named(name));
    }

    @Override
    public Entry<List<Image>, ResponseMetadata> getImages(
        final Optional<List<String>> filterSourceNames, final Optional<Struct> extra) {
      final Image image = Image.newBuilder()
          .setSourceName("color")
          .setMimeType("image/png")
          .setImage(PIXEL)
          .build();
      return new AbstractMap.SimpleEntry<>(List.of(image), ResponseMetadata.getDefaultInstance());
    }

    @Override
    public GetReadingsResponse getReadings(final Optional<Struct> extra) {
      return GetReadingsResponse.newBuilder()
          .putReadings("temperature_c", Value.newBuilder().setNumberValue(21.5).build())
          .build();
    }
  }

  /**
   * The shared core: all state, all behavior, the one doCommand and the one status.
   *
   * <p>It implements no API. The two {@code getReadings} methods live here under different names,
   * so doCommand and both facades can reach either.
   */
  public static class Device {

    private final AtomicBoolean closed = new AtomicBoolean();

    // --- shared by every API: implemented once ---

    /**
     * The one doCommand. Every method below is in scope, so a command can use both APIs' data.
     */
    public Struct doCommand(final Map<String, Value> command) {
      final Value cmd = command.get("cmd");
      if (cmd != null && cmd.getStringValue().equals("summary")) {
        return Struct.newBuilder()
            .putFields("temperature_c", number(temperatureC()))
            .putFields("speed_m_per_sec", number(linearVelocity().getY()))
            .build();
      }
      return Struct.newBuilder().putAllFields(command).build();
    }

    public Struct status() {
      return Struct.newBuilder()
          .putFields("closed", Value.newBuilder().setBoolValue(closed.get()).build())
          .build();
    }

    /**
     * Both facades forward close here, so release the hardware only the first time.
     */
    public void close() {
      if (closed.compareAndSet(false, true)) {
        // release hardware and connections here
      }
    }

    // --- sensor behavior ---

    public double temperatureC() {
      return 21.5;
    }

    /** getReadings as the sensor API defines it. */
    public GetReadingsResponse sensorReadings() {
      return GetReadingsResponse.newBuilder()
          .putReadings("temperature_c", number(temperatureC()))
          .build();
    }

    // --- movement sensor behavior ---

    public Vector3 linearVelocity() {
      return Vector3.newBuilder().setY(0.4).build();
    }

    public Vector3 angularVelocity() {
      return Vector3.getDefaultInstance();
    }

    public Vector3 linearAcceleration() {
      return Vector3.getDefaultInstance();
    }

    public double compassHeading() {
      return 90;
    }

    public Orientation orientation() {
      return Orientation.newBuilder().setOZ(1).build();
    }

    public GetPositionResponse position() {
      return GetPositionResponse.newBuilder()
          .setCoordinate(GeoPoint.newBuilder().setLatitude(40.7).setLongitude(-74.0))
          .build();
    }

    public GetPropertiesResponse properties() {
      return GetPropertiesResponse.newBuilder()
          .setPositionSupported(true)
          .setLinearVelocitySupported(true)
          .setCompassHeadingSupported(true)
          .build();
    }

    public GetAccuracyResponse accuracy() {
      return GetAccuracyResponse.getDefaultInstance();
    }

    /** getReadings as the movement sensor API defines it. */
    public Map<String, Value> movementSensorReadings() {
      final Map<String, Value> readings = new HashMap<>();
      readings.put("speed_m_per_sec", number(linearVelocity().getY()));
      readings.put("compass_heading", number(compassHeading()));
      return readings;
    }

    private static Value number(final double value) {
      return Value.newBuilder().setNumberValue(value).build();
    }
  }

  /**
   * The sensor facade. It holds no state of its own.
   */
  public static class SensorSide extends Sensor {

    private final Device device;

    public SensorSide(final String name, final Device device) {
      super(name);
      this.device = device;
    }

    // Shared methods go to the core. Forward all three in every facade, so that no facade answers
    // differently from the others.
    @Override
    public Struct doCommand(final Map<String, Value> command) {
      return device.doCommand(command);
    }

    @Override
    public Status createStatus() {
      return Status.newBuilder().setName(getName()).setStatus(device.status()).build();
    }

    @Override
    public void close() {
      device.close();
    }

    // The sensor API.
    @Override
    public GetReadingsResponse getReadings(final Optional<Struct> extra) {
      return device.sensorReadings();
    }
  }

  /**
   * The movement sensor facade. It holds no state of its own.
   */
  public static class MovementSensorSide extends MovementSensor {

    private final Device device;

    public MovementSensorSide(final String name, final Device device) {
      super(name);
      this.device = device;
    }

    // Shared methods go to the core: the same three forwards as SensorSide.
    @Override
    public Struct doCommand(final Map<String, Value> command) {
      return device.doCommand(command);
    }

    @Override
    public Status createStatus() {
      return Status.newBuilder().setName(getName()).setStatus(device.status()).build();
    }

    @Override
    public void close() {
      device.close();
    }

    // The movement sensor API.
    @Override
    public Vector3 getLinearVelocity(final Optional<Struct> extra) {
      return device.linearVelocity();
    }

    @Override
    public Vector3 getAngularVelocity(final Optional<Struct> extra) {
      return device.angularVelocity();
    }

    @Override
    public Vector3 getLinearAcceleration(final Optional<Struct> extra) {
      return device.linearAcceleration();
    }

    @Override
    public double getCompassHeading(final Optional<Struct> extra) {
      return device.compassHeading();
    }

    @Override
    public Orientation getOrientation(final Optional<Struct> extra) {
      return device.orientation();
    }

    @Override
    public GetPositionResponse getPosition(final Optional<Struct> extra) {
      return device.position();
    }

    @Override
    public GetPropertiesResponse getProperties(final Optional<Struct> extra) {
      return device.properties();
    }

    @Override
    public GetAccuracyResponse getAccuracy(final Optional<Struct> extra) {
      return device.accuracy();
    }

    @Override
    public Map<String, Value> getReadings(final Optional<Struct> extra) {
      return device.movementSensorReadings();
    }
  }
}
