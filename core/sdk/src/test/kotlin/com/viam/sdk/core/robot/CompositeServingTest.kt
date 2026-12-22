package com.viam.sdk.core.robot

import com.google.protobuf.Struct
import com.viam.common.v1.Common.ResourceName
import com.viam.robot.v1.Robot.ResourceNamesRequest
import com.viam.robot.v1.Robot.ResourceNamesResponse
import com.viam.robot.v1.Robot.StopAllRequest
import com.viam.robot.v1.Robot.StopAllResponse
import com.viam.robot.v1.Robot.StopExtraParameters
import com.viam.sdk.core.component.camera.Camera
import com.viam.sdk.core.component.camera.CameraApi
import com.viam.sdk.core.component.camera.CameraRPCClient
import com.viam.sdk.core.component.camera.CameraRPCService
import com.viam.sdk.core.component.movementsensor.MovementSensor
import com.viam.sdk.core.component.movementsensor.MovementSensorRPCClient
import com.viam.sdk.core.component.sensor.Sensor
import com.viam.sdk.core.component.sensor.SensorApi
import com.viam.sdk.core.component.sensor.SensorRPCClient
import com.viam.sdk.core.component.sensor.SensorRPCService
import com.viam.sdk.core.exception.ResourceNotFoundException
import com.viam.sdk.core.module.CamSensor
import com.viam.sdk.core.resource.CompositeResource
import com.viam.sdk.core.resource.FakeResource
import com.viam.sdk.core.resource.FakeResource.Companion.component
import com.viam.sdk.core.resource.Resource
import com.viam.sdk.core.resource.ResourceManager
import com.viam.sdk.core.resource.Subtype
import com.viam.sdk.core.rpc.BasicManagedChannel
import io.grpc.ManagedChannel
import io.grpc.Server
import io.grpc.inprocess.InProcessChannelBuilder
import io.grpc.inprocess.InProcessServerBuilder
import io.grpc.stub.StreamObserver
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.Optional

/** Collects what a gRPC handler sends back, for calling service methods directly. */
private class Collector<T> : StreamObserver<T> {
    val values = mutableListOf<T>()
    var error: Throwable? = null
    var completed = false
    override fun onNext(value: T) {
        values.add(value)
    }

    override fun onError(t: Throwable) {
        error = t
    }

    override fun onCompleted() {
        completed = true
    }
}

class CompositeServingTest {
    private var server: Server? = null
    private var channel: ManagedChannel? = null

    @AfterEach
    fun tearDown() {
        channel?.shutdownNow()
        server?.shutdownNow()
    }

    /** One object implementing CameraApi and SensorApi, stored under both names. */
    private fun singleObjectManager(): Pair<CamSensor, ResourceManager> {
        val device = CamSensor("dev")
        val composite = CompositeResource("dev", mapOf(Camera.SUBTYPE to device, Sensor.SUBTYPE to device))
        return device to ResourceManager(listOf(composite))
    }

    @Test
    fun oneObjectAnswersCameraAndSensorCallsOverGrpc() {
        val (_, manager) = singleObjectManager()
        val name = InProcessServerBuilder.generateName()
        server = InProcessServerBuilder.forName(name).directExecutor()
            .addService(CameraRPCService(manager))
            .addService(SensorRPCService(manager))
            .build().start()
        channel = InProcessChannelBuilder.forName(name).directExecutor().build()

        val images = CameraRPCClient("dev", BasicManagedChannel(channel!!)).getImages(Optional.empty(), Optional.empty())
        val readings = SensorRPCClient("dev", BasicManagedChannel(channel!!)).getReadings(Optional.empty())

        assertEquals("cam-sensor", images.key.single().sourceName)
        assertEquals(7.0, readings.readingsMap["reading"]!!.numberValue)
    }

    @Test
    fun stopAllStopsAnObjectServingTwoApisOnce() {
        val (device, manager) = singleObjectManager()
        val collector = Collector<StopAllResponse>()

        RobotRPCService(manager).stopAll(StopAllRequest.getDefaultInstance(), collector)

        assertEquals(1, device.stops)
        assertTrue(collector.completed)
    }

    @Test
    fun stopAllUsesTheExtrasSentForTheCameraName() {
        assertStoppedWithExtrasFor(Camera.named("dev"))
    }

    @Test
    fun stopAllUsesTheExtrasSentForTheSensorName() {
        assertStoppedWithExtrasFor(Sensor.named("dev"))
    }

    /** A single object served as camera and sensor is stopped once, with the extras sent for [name]. */
    private fun assertStoppedWithExtrasFor(name: ResourceName) {
        val (device, manager) = singleObjectManager()
        val extra = Struct.newBuilder()
            .putFields("for", com.google.protobuf.Value.newBuilder().setStringValue(name.subtype).build())
            .build()
        val request = StopAllRequest.newBuilder()
            .addExtra(StopExtraParameters.newBuilder().setName(name).setParams(extra))
            .build()

        RobotRPCService(manager).stopAll(request, Collector())

        assertEquals(listOf(Optional.of(extra)), device.stopExtras)
    }

    @Test
    fun resourceNamesKeepsTheSensorNameOfASensorAndMovementSensorComposite() {
        val movementSensor = component("movement_sensor")
        val composite = CompositeResource.compose(FakeResource(Sensor.SUBTYPE, "dev"), FakeResource(movementSensor, "dev"))
        val manager = ResourceManager(listOf(composite))

        val names = resourceNames(manager)

        assertTrue(names.contains(Sensor.named("dev")))
        assertTrue(names.contains(FakeResource.resourceName(movementSensor, "dev")))
    }

    @Test
    fun resourceNamesStillHidesTheSensorNameForSeparateResources() {
        // Existing behavior for two separate resources sharing a name is unchanged.
        val movementSensor = component("movement_sensor")
        val manager = ResourceManager(listOf(FakeResource(Sensor.SUBTYPE, "dev"), FakeResource(movementSensor, "dev")))

        val names = resourceNames(manager)

        assertFalse(names.contains(Sensor.named("dev")))
        assertTrue(names.contains(FakeResource.resourceName(movementSensor, "dev")))
    }

    @Test
    fun robotClientCreatesBothClientsForASensorAndMovementSensorComposite() {
        val composite = CompositeResource.compose(
            FakeResource(Sensor.SUBTYPE, "dev"), FakeResource(MovementSensor.SUBTYPE, "dev")
        )
        val name = InProcessServerBuilder.generateName()
        server = InProcessServerBuilder.forName(name).directExecutor()
            .addService(RobotRPCService(ResourceManager(listOf(composite))))
            .build().start()
        channel = InProcessChannelBuilder.forName(name).directExecutor().build()

        val robot = RobotClient(channel!!)

        assertTrue(robot.getResource(Sensor::class.java, Sensor.named("dev")) is SensorRPCClient)
        assertTrue(robot.getResource(MovementSensor::class.java, MovementSensor.named("dev")) is MovementSensorRPCClient)
    }

    @Test
    fun robotClientGivesOneHandleForANameServedUnderSeveralApis() {
        val composite = CompositeResource.compose(
            FakeResource(Sensor.SUBTYPE, "dev"), FakeResource(MovementSensor.SUBTYPE, "dev")
        )
        val name = InProcessServerBuilder.generateName()
        server = InProcessServerBuilder.forName(name).directExecutor()
            .addService(RobotRPCService(ResourceManager(listOf(composite, FakeResource(Camera.SUBTYPE, "cam")))))
            .build().start()
        channel = InProcessChannelBuilder.forName(name).directExecutor().build()
        val robot = RobotClient(channel!!)

        val handle = CompositeResource.namedFromProvider(robot, "dev")

        assertEquals(listOf(MovementSensor.SUBTYPE, Sensor.SUBTYPE), CompositeResource.apisOf(handle))
        // By the API's interface, and by the client's own base class.
        assertTrue(CompositeResource.asType(handle, SensorApi::class.java) is SensorRPCClient)
        assertTrue(CompositeResource.asType(handle, MovementSensor::class.java) is MovementSensorRPCClient)
        // The same clients the per-API getters return.
        assertSame(Sensor.fromRobot(robot, "dev"), CompositeResource.asType(handle, Sensor::class.java))
        assertThrows<ClassCastException> { CompositeResource.asType(handle, CameraApi::class.java) }

        // A name served under one API is that API's client, not a composite.
        val cam = robot.getResourceByName("cam")
        assertTrue(cam is CameraRPCClient)
        assertSame(cam, CompositeResource.asType(cam, CameraApi::class.java))
        assertThrows<ResourceNotFoundException> { robot.getResourceByName("nope") }
    }

    @Test
    fun managerReturnsTheCompositeItHoldsRatherThanANewView() {
        val (device, manager) = singleObjectManager()

        val found = manager.getResourceByName("dev")

        assertSame(manager.getComposite(Camera.named("dev")).get(), found)
        assertSame(device, CompositeResource.asType(found, CameraApi::class.java))
        assertSame(device, CompositeResource.asType(found, SensorApi::class.java))
    }

    private fun resourceNames(manager: ResourceManager): List<ResourceName> {
        val collector = Collector<ResourceNamesResponse>()
        RobotRPCService(manager).resourceNames(ResourceNamesRequest.getDefaultInstance(), collector)
        return collector.values.single().resourcesList
    }
}
