# Java examples

| Example | What it shows |
|---|---|
| `Example1Server`, `Example1Client` | Serving a generic component and connecting to it |
| `Example2Client` | Connecting to a machine over WebRTC with an API key |
| `Example3Client` | Connecting over gRPC with credentials and reading a movement sensor |
| `Example4Server`, `Example4Client` | Resources that serve more than one API (see below) |

Run any of them from the root of the SDK with its Gradle task, for example:

```sh
./gradlew :java:viam-java-sdk-examples:runExample1Server
```

## Example4: one resource, several APIs

`Example4Server` serves two devices that each serve more than one API as a single resource: one
name, one instance, one lifecycle.

- **`combo`** is a camera and a sensor. The two APIs share no method name, so one class,
  `CameraSensor`, implements both `CameraApi` and `SensorApi` directly.
- **`buoy`** is a sensor and a movement sensor. Both APIs define `getReadings` with different
  return types, so one class cannot implement both. One `Device` holds the state and behavior,
  each API gets a small class that forwards to it (`SensorSide`, `MovementSensorSide`), and
  `CompositeResource.compose` joins them.

### Why the buoy has a shared core

`doCommand` and status reach a multi-API resource through one object only: the one serving its
first API, with APIs sorted by name. A facade can also only reach its own API's methods.

So `Device` implements `doCommand`, status and `close` once, and every facade forwards all three
to it. Each facade then gives the same answer, and a command can use the behavior of both APIs.
The buoy's `summary` command does this: it returns the sensor's temperature and the movement
sensor's speed in one reply.

The two `getReadings` methods live on `Device` under different names (`sensorReadings`,
`movementSensorReadings`), so `doCommand` and both facades can reach either.

Both facades forward `close`, so `Device.close` only acts the first time it is called.

### Using a multi-API resource

The usual per-API getters work, with the same name for each API:

```java
Camera camera = Camera.fromRobot(robot, "combo");
Sensor sensor = Sensor.fromRobot(robot, "combo");
```

You can also get the resource by name alone and ask for an API:

```java
Resource buoy = CompositeResource.namedFromProvider(robot, "buoy");
CompositeResource.apisOf(buoy);  // rdk:component:movement_sensor, rdk:component:sensor
SensorApi sensor = CompositeResource.asType(buoy, SensorApi.class);
MovementSensorApi movementSensor = CompositeResource.asType(buoy, MovementSensorApi.class);
```

### Running it

Start the server, which keeps running:

```sh
./gradlew -q :java:viam-java-sdk-examples:runExample4Server --args="50051"
```

Then, in another terminal, run the client against it:

```sh
./gradlew -q :java:viam-java-sdk-examples:runExample4Client --args="localhost:50051"
```

### In a module

This example serves the devices directly, so it runs without viam-server. In a module, register
each model once under all of its APIs and let the module build it from its config:

```java
Example4Server.register();  // calls Registry.registerMultiApi for both models
```

`register()` shows both forms of creator. For `combo` it returns the one `CameraSensor` object, and
the module serves it under both APIs. For `buoy` it returns the result of
`CompositeResource.compose`.

A resource is configured once, under any one of its APIs, and viam-server then serves it under all
of them. A viam-server from before multi-API support serves it only under the API in its config.
