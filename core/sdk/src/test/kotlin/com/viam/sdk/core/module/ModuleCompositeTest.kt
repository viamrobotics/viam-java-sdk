package com.viam.sdk.core.module

import com.google.protobuf.Struct
import com.viam.common.v1.Common.GetReadingsResponse
import com.viam.common.v1.Common.ResourceName
import com.viam.common.v1.Common.ResponseMetadata
import com.viam.sdk.core.component.Component
import com.viam.sdk.core.component.camera.Camera
import com.viam.sdk.core.component.camera.CameraApi
import com.viam.sdk.core.component.sensor.Sensor
import com.viam.sdk.core.component.sensor.SensorApi
import com.viam.sdk.core.resource.CompositeResource
import com.viam.sdk.core.resource.FakeResource
import com.viam.sdk.core.resource.Model
import com.viam.sdk.core.resource.Registry
import com.viam.sdk.core.resource.Resource
import com.viam.sdk.core.resource.ResourceCreatorRegistration
import com.viam.sdk.core.robot.RobotClient
import io.grpc.ServerBuilder
import io.grpc.inprocess.InProcessServerBuilder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotSame
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import viam.app.v1.Robot.ComponentConfig
import viam.module.v1.Module.AddResourceRequest
import viam.module.v1.Module.ReconfigureResourceRequest
import viam.module.v1.Module.RemoveResourceRequest
import java.util.AbstractMap
import java.util.Optional
import java.util.UUID
import com.viam.component.camera.v1.Camera.Image as CameraImage

/** A module whose server is never started; resources are added through its request handlers. */
class TestModule : BaseModule(arrayOf("unused-socket-path")) {
    override fun getServerBuilder(): ServerBuilder<*> =
        InProcessServerBuilder.forName(InProcessServerBuilder.generateName())

    override fun setParentAddress(parentAddress: String) {}

    override fun getParent(): RobotClient? = null
}

/** Counts lifecycle calls on a facade. */
interface Counting {
    val stops: Int
    val closes: Int
}

class CamFacade(name: String) : Camera(name), Resource.Stoppable, Counting {
    override var stops = 0
    override var closes = 0

    override fun getImages(
        filterSourceNames: Optional<List<String>>,
        extra: Optional<Struct>
    ): Map.Entry<List<CameraImage>, ResponseMetadata> =
        AbstractMap.SimpleEntry(emptyList(), ResponseMetadata.getDefaultInstance())

    override fun stop(extra: Optional<Struct>) {
        stops++
    }

    override fun close() {
        closes++
    }
}

class SensorFacade(name: String) : Sensor(name), Resource.Stoppable, Counting {
    override var stops = 0
    override var closes = 0

    override fun getReadings(extra: Optional<Struct>): GetReadingsResponse =
        GetReadingsResponse.getDefaultInstance()

    override fun stop(extra: Optional<Struct>) {
        stops++
    }

    override fun close() {
        closes++
    }
}

/** One object serving both the camera and sensor APIs, no facades. */
class CamSensor(name: String) : Component(Camera.SUBTYPE, Camera.named(name)), CameraApi, SensorApi,
    Resource.Stoppable, Counting {
    override var stops = 0
    override var closes = 0
    val stopExtras = mutableListOf<Optional<Struct>>()

    override fun getImages(
        filterSourceNames: Optional<List<String>>,
        extra: Optional<Struct>
    ): Map.Entry<List<CameraImage>, ResponseMetadata> =
        AbstractMap.SimpleEntry(listOf(CameraImage.newBuilder().setSourceName("cam-sensor").build()),
            ResponseMetadata.getDefaultInstance())

    override fun getReadings(extra: Optional<Struct>): GetReadingsResponse =
        GetReadingsResponse.newBuilder()
            .putReadings("reading", com.google.protobuf.Value.newBuilder().setNumberValue(7.0).build())
            .build()

    override fun stop(extra: Optional<Struct>) {
        stops++
        stopExtras.add(extra)
    }

    override fun close() {
        closes++
    }
}

/** A single object serving camera and sensor that reconfigures itself in place. */
class ReconfigurableCamSensor(name: String) : Component(Camera.SUBTYPE, Camera.named(name)), CameraApi, SensorApi,
    Resource.Reconfigurable {
    var reconfigures = 0

    override fun getImages(
        filterSourceNames: Optional<List<String>>,
        extra: Optional<Struct>
    ): Map.Entry<List<CameraImage>, ResponseMetadata> =
        AbstractMap.SimpleEntry(emptyList(), ResponseMetadata.getDefaultInstance())

    override fun getReadings(extra: Optional<Struct>): GetReadingsResponse = GetReadingsResponse.getDefaultInstance()

    override fun reconfigure(config: ComponentConfig, dependencies: Map<ResourceName, Resource>) {
        reconfigures++
    }
}

/** A camera facade that can reconfigure itself; paired with another facade it must still be rebuilt. */
class ReconfigurableCamFacade(name: String) : Camera(name), Resource.Reconfigurable {
    var reconfigures = 0

    override fun getImages(
        filterSourceNames: Optional<List<String>>,
        extra: Optional<Struct>
    ): Map.Entry<List<CameraImage>, ResponseMetadata> =
        AbstractMap.SimpleEntry(emptyList(), ResponseMetadata.getDefaultInstance())

    override fun reconfigure(config: ComponentConfig, dependencies: Map<ResourceName, Resource>) {
        reconfigures++
    }
}

class ModuleCompositeTest {
    private val module = TestModule()
    private val server get() = module.server

    /** Everything each constructor call built, in order. */
    private val built = mutableListOf<Resource>()

    private fun uniqueModel() = Model("acme:test:${UUID.randomUUID()}")

    private fun config(model: Model, api: String = "rdk:component:camera", name: String = "dev") =
        ComponentConfig.newBuilder().setName(name).setApi(api).setModel(model.toString()).build()

    private fun add(config: ComponentConfig) =
        module.addResource(AddResourceRequest.newBuilder().setConfig(config).build())

    /** Register a camera + sensor composite model whose constructor builds facades with the given parts. */
    private fun registerComposite(build: (ComponentConfig) -> Resource): Model {
        val model = uniqueModel()
        Registry.registerMultiApi(
            listOf(Camera.SUBTYPE, Sensor.SUBTYPE), model,
            ResourceCreatorRegistration { config, _ -> build(config).also { built.add(it) } })
        return model
    }

    private fun registerCameraSensor() = registerComposite { config ->
        CompositeResource.compose(CamFacade(config.name), SensorFacade(config.name))
    }

    private fun camera(name: String = "dev"): ResourceName = Camera.named(name)
    private fun sensor(name: String = "dev"): ResourceName = Sensor.named(name)

    @Test
    fun addServesEachApisResourceUnderItsOwnName() {
        add(config(registerCameraSensor()))

        val composite = built.single() as CompositeResource
        assertSame(composite.resourceForApi(Camera.SUBTYPE).get(), server.getResource(Camera::class.java, camera()))
        assertSame(composite.resourceForApi(Sensor.SUBTYPE).get(), server.getResource(Sensor::class.java, sensor()))
        assertSame(composite, server.getComposite(sensor()).get())
    }

    @Test
    fun configuredUnderTheNonCanonicalApiWorksTheSame() {
        add(config(registerCameraSensor(), api = "rdk:component:sensor"))

        assertTrue(server.isManaging(camera()))
        assertTrue(server.isManaging(sensor()))
    }

    @Test
    fun removeByEitherNameStopsAndClosesEveryPartOnce() {
        add(config(registerCameraSensor()))
        val parts = (built.single() as CompositeResource).let { c -> c.apis.map { c.resourceForApi(it).get() as Counting } }

        module.removeResource(RemoveResourceRequest.newBuilder().setName(sensor().let {
            "${it.namespace}:${it.type}:${it.subtype}/${it.name}"
        }).build())

        assertFalse(server.isManaging(camera()))
        assertFalse(server.isManaging(sensor()))
        for (part in parts) {
            assertEquals(1, part.stops)
            assertEquals(1, part.closes)
        }
    }

    @Test
    fun reconfigureRebuildsTheWholeComposite() {
        val model = registerCameraSensor()
        add(config(model))
        val old = built.single() as CompositeResource
        val oldParts = old.apis.map { old.resourceForApi(it).get() as Counting }

        module.reconfigureResource(ReconfigureResourceRequest.newBuilder().setConfig(config(model)).build())

        assertEquals(2, built.size)
        for (part in oldParts) {
            assertEquals(1, part.stops)
            assertEquals(1, part.closes)
        }
        val newCamera = server.getResource(Camera::class.java, camera())
        val newSensor = server.getResource(Sensor::class.java, sensor())
        assertNotSame(old.resourceForApi(Camera.SUBTYPE).get(), newCamera)
        assertSame(built[1], server.getComposite(camera()).get())
        assertSame((built[1] as CompositeResource).resourceForApi(Sensor.SUBTYPE).get(), newSensor)
    }

    @Test
    fun reconfigurableSingleObjectIsReconfiguredInPlace() {
        val model = registerComposite { config -> ReconfigurableCamSensor(config.name) }
        add(config(model))

        module.reconfigureResource(ReconfigureResourceRequest.newBuilder().setConfig(config(model)).build())

        val device = built.single() as ReconfigurableCamSensor
        assertEquals(1, device.reconfigures)
        assertSame(device, server.getResource(CameraApi::class.java, camera()))
        assertSame(device, server.getResource(SensorApi::class.java, sensor()))
    }

    @Test
    fun singleObjectThatCannotReconfigureIsRebuilt() {
        val model = registerComposite { config -> CamSensor(config.name) }
        add(config(model))

        module.reconfigureResource(ReconfigureResourceRequest.newBuilder().setConfig(config(model)).build())

        assertEquals(2, built.size)
        assertEquals(1, (built[0] as CamSensor).closes)
        assertSame(built[1], server.getResource(SensorApi::class.java, sensor()))
    }

    @Test
    fun facadesAreRebuiltEvenIfOneCanReconfigure() {
        val model = registerComposite { config ->
            CompositeResource.compose(ReconfigurableCamFacade(config.name), SensorFacade(config.name))
        }
        add(config(model))
        val oldCamera = (built[0] as CompositeResource).resourceForApi(Camera.SUBTYPE).get() as ReconfigurableCamFacade

        module.reconfigureResource(ReconfigureResourceRequest.newBuilder().setConfig(config(model)).build())

        assertEquals(2, built.size)
        assertEquals(0, oldCamera.reconfigures)
        assertNotSame(oldCamera, server.getResource(Camera::class.java, camera()))
    }

    @Test
    fun undeclaredMultiApiModelIsRejected() {
        val model = uniqueModel()
        val reg = ResourceCreatorRegistration { config, _ -> CamFacade(config.name) }
        Registry.registerResourceCreator(Camera.SUBTYPE, model, reg)
        Registry.registerResourceCreator(Sensor.SUBTYPE, model, reg)

        val error = assertThrows<IllegalStateException> { add(config(model)) }

        assertTrue(error.message!!.contains("not declared as a composite"))
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun singleObjectMustImplementEveryDeclaredApi() {
        // A camera-only object for a camera + sensor model is wrapped, then fails the sensor check.
        val model = registerComposite { config -> CamFacade(config.name) }

        val error = assertThrows<IllegalStateException> { add(config(model)) }

        assertTrue(error.message!!.contains("does not implement declared API rdk:component:sensor"))
        assertEquals(1, (built.single() as Counting).closes)
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun singleObjectImplementingEveryApiIsServedUnderEachName() {
        val model = registerComposite { config -> CamSensor(config.name) }

        add(config(model))

        val device = built.single() as CamSensor
        assertSame(device, server.getResource(CameraApi::class.java, camera()))
        assertSame(device, server.getResource(SensorApi::class.java, sensor()))
        assertTrue(server.getComposite(camera()).isPresent)

        module.removeResource(RemoveResourceRequest.newBuilder().setName("rdk:component:camera/dev").build())

        assertTrue(server.resourceNames().isEmpty())
        assertEquals(1, device.stops)
        assertEquals(1, device.closes)
    }

    @Test
    fun compositeMustServeExactlyTheDeclaredApis() {
        val model = registerComposite { config -> CompositeResource.compose(CamFacade(config.name)) }

        val error = assertThrows<IllegalStateException> { add(config(model)) }

        assertTrue(error.message!!.contains("built a composite serving"))
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun eachApisResourceMustBeOfThatApisType() {
        val sensorImposter = FakeResource(Sensor.SUBTYPE, "dev")
        val model = registerComposite { config -> CompositeResource.compose(CamFacade(config.name), sensorImposter) }

        val error = assertThrows<IllegalStateException> { add(config(model)) }

        assertTrue(error.message!!.contains("does not implement declared API"))
        assertEquals(1, sensorImposter.closeCount)
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun compositeMustUseTheConfiguredName() {
        val model = registerComposite { _ -> CompositeResource.compose(CamFacade("other"), SensorFacade("other")) }

        val error = assertThrows<IllegalStateException> { add(config(model)) }

        assertTrue(error.message!!.contains("configured as"))
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun ordinaryModelMustNotBuildAComposite() {
        val model = uniqueModel()
        Registry.registerResourceCreator(Camera.SUBTYPE, model, ResourceCreatorRegistration { config, _ ->
            CompositeResource.compose(CamFacade(config.name), SensorFacade(config.name))
        })

        assertThrows<IllegalStateException> { add(config(model)) }
        assertTrue(server.resourceNames().isEmpty())
    }

    @Test
    fun ordinaryModelStillWorks() {
        val model = uniqueModel()
        Registry.registerResourceCreator(Camera.SUBTYPE, model, ResourceCreatorRegistration { config, _ ->
            CamFacade(config.name).also { built.add(it) }
        })

        add(config(model))
        assertSame(built.single(), server.getResource(Camera::class.java, camera()))

        module.removeResource(RemoveResourceRequest.newBuilder().setName("rdk:component:camera/dev").build())
        assertFalse(server.isManaging(camera()))
        assertEquals(1, (built.single() as Counting).stops)
    }
}
