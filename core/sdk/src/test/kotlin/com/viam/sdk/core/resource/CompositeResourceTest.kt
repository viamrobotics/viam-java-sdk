package com.viam.sdk.core.resource

import com.viam.sdk.core.component.arm.Arm
import com.viam.sdk.core.component.arm.ArmApi
import com.viam.sdk.core.component.camera.Camera
import com.viam.sdk.core.component.camera.CameraApi
import com.viam.sdk.core.component.movementsensor.MovementSensor
import com.viam.sdk.core.component.movementsensor.MovementSensorApi
import com.viam.sdk.core.component.sensor.Sensor
import com.viam.sdk.core.component.sensor.SensorApi
import com.viam.sdk.core.exception.ResourceNotFoundException
import com.viam.sdk.core.module.CamSensor
import com.viam.sdk.core.resource.FakeResource.Companion.component
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.mockito.Mockito.CALLS_REAL_METHODS
import org.mockito.Mockito.mock
import org.mockito.Mockito.withSettings

class CompositeResourceTest {
    private val camera = component("camera")
    private val sensor = component("sensor")
    private val movementSensor = component("movement_sensor")

    @Test
    fun composeMapsEachApiToItsSubAndNamesUnderCanonicalApi() {
        val sensorSub = FakeResource(sensor, "dev")
        val cameraSub = FakeResource(camera, "dev")

        val composite = CompositeResource.compose(sensorSub, cameraSub)

        assertEquals(listOf(camera, sensor), composite.apis)
        assertSame(cameraSub, composite.resourceForApi(camera).get())
        assertSame(sensorSub, composite.resourceForApi(sensor).get())
        assertFalse(composite.resourceForApi(movementSensor).isPresent)
        assertEquals(camera, composite.subtype)
        assertEquals(FakeResource.resourceName(camera, "dev"), composite.name)
    }

    @Test
    fun composeRejectsBadInput() {
        assertThrows<IllegalArgumentException> { CompositeResource.compose() }
        // A null in first place gets the same clear error as a null anywhere else.
        val nullFirst = assertThrows<IllegalArgumentException> {
            CompositeResource.compose(null, FakeResource(camera, "dev"))
        }
        assertTrue(nullFirst.message!!.contains("null sub-resource"))
        assertThrows<IllegalArgumentException> {
            CompositeResource.compose(FakeResource(camera, "a"), FakeResource(sensor, "b"))
        }
        assertThrows<IllegalArgumentException> {
            CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(camera, "dev"))
        }
        assertThrows<IllegalArgumentException> { CompositeResource("dev", emptyMap()) }
        // The constructor checks names too, not only compose.
        val misnamed = assertThrows<IllegalArgumentException> {
            CompositeResource("dev", mapOf(camera to FakeResource(camera, "dev"), sensor to FakeResource(sensor, "other")))
        }
        assertTrue(misnamed.message!!.contains("\"other\""))
        assertTrue(misnamed.message!!.contains("rdk:component:sensor"))
    }

    @Test
    fun mapConstructorCopiesItsInput() {
        val byApi = mutableMapOf<Subtype, Resource>(camera to FakeResource(camera, "dev"))
        val composite = CompositeResource("dev", byApi)
        byApi[sensor] = FakeResource(sensor, "dev")
        assertEquals(listOf(camera), composite.apis)
    }

    @Test
    fun doCommandAndStatusGoToCanonicalSub() {
        val composite = CompositeResource.compose(FakeResource(sensor, "dev"), FakeResource(camera, "dev"))

        assertEquals("camera", composite.doCommand(emptyMap()).fieldsMap["from"]!!.stringValue)
        assertEquals(FakeResource.resourceName(camera, "dev"), composite.createStatus().name)
    }

    @Test
    fun closeClosesEachDistinctSubOnce() {
        // One object serving two APIs, plus a separate one: the shared object must close once.
        val shared = FakeResource(camera, "dev")
        val other = FakeResource(movementSensor, "dev")
        val composite = CompositeResource("dev", mapOf(camera to shared, sensor to shared, movementSensor to other))

        assertEquals(listOf(shared, other), CompositeResource.distinctSubresources(composite))

        composite.close()

        assertEquals(1, shared.closeCount)
        assertEquals(1, other.closeCount)
    }

    @Test
    fun closeKeepsGoingAfterAFailure() {
        val failing = FakeResource(camera, "dev").apply { closeError = IllegalStateException("boom") }
        val ok = FakeResource(sensor, "dev")
        val composite = CompositeResource.compose(failing, ok)

        val thrown = assertThrows<IllegalStateException> { composite.close() }

        assertEquals("boom", thrown.message)
        assertEquals(1, ok.closeCount)
    }

    @Test
    fun helpersWorkOnCompositeAndOrdinaryResources() {
        val cameraSub = FakeResource(camera, "dev")
        val composite = CompositeResource.compose(cameraSub, FakeResource(sensor, "dev"))
        val plain = FakeResource(sensor, "plain")

        assertSame(cameraSub, CompositeResource.subresourceForApi(composite, camera).get())
        assertSame(plain, CompositeResource.subresourceForApi(plain, sensor).get())
        assertFalse(CompositeResource.subresourceForApi(plain, camera).isPresent)

        assertEquals(listOf(camera, sensor), CompositeResource.apisOf(composite))
        assertEquals(listOf(sensor), CompositeResource.apisOf(plain))

        assertEquals(listOf(cameraSub, composite.resourceForApi(sensor).get()), CompositeResource.distinctSubresources(composite))
        assertEquals(listOf(plain), CompositeResource.distinctSubresources(plain))
    }

    @Test
    fun asTypeReturnsAResourceThatAlreadyIsTheType() {
        val plain = FakeResource(sensor, "plain")
        val composite = CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(sensor, "dev"))

        assertSame(plain, CompositeResource.asType(plain, FakeResource::class.java))
        assertSame(composite, CompositeResource.asType(composite, Resource::class.java))
    }

    @Test
    fun asTypePicksTheSubForTheClassesOwnApi() {
        ResourceManager(emptyList()) // registers the built-in APIs
        val device = CamSensor("dev")
        val other = FakeResource(MovementSensor.SUBTYPE, "dev")
        val composite = CompositeResource(
            "dev", mapOf(Camera.SUBTYPE to device, Sensor.SUBTYPE to device, MovementSensor.SUBTYPE to other)
        )

        assertSame(device, CompositeResource.asType(composite, CameraApi::class.java))
        assertSame(device, CompositeResource.asType(composite, SensorApi::class.java))
    }

    @Test
    fun asTypeSaysWhyItFails() {
        ResourceManager(emptyList())
        val composite = CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(sensor, "dev"))

        // Not an API class at all.
        assertThrows<ClassCastException> { CompositeResource.asType(composite, String::class.java) }
        // An API the composite does not serve.
        val notServed = assertThrows<ClassCastException> {
            CompositeResource.asType(composite, MovementSensorApi::class.java)
        }
        assertTrue(notServed.message!!.contains("dev"))
        assertTrue(notServed.message!!.contains(MovementSensorApi::class.java.name))
        // An API it serves, but with an object that is not of the requested type.
        assertThrows<ClassCastException> { CompositeResource.asType(composite, CameraApi::class.java) }
        // A plain resource of another type.
        assertThrows<ClassCastException> {
            CompositeResource.asType(FakeResource(sensor, "plain"), CameraApi::class.java)
        }
    }

    @Test
    fun namedFromProviderReturnsAPlainResourceAsIs() {
        val plain = FakeResource(sensor, "plain")
        val resources = mapOf(plain.name to plain, FakeResource.resourceName(camera, "other") to FakeResource(camera, "other"))

        assertSame(plain, CompositeResource.namedFromProvider(resources, "plain"))
    }

    @Test
    fun namedFromProviderGroupsEveryApiOfANameIntoOneComposite() {
        val cameraSub = FakeResource(camera, "dev")
        val sensorSub = FakeResource(sensor, "dev")
        val resources = mapOf(cameraSub.name to cameraSub, sensorSub.name to sensorSub)

        val found = CompositeResource.namedFromProvider(resources, "dev")

        assertEquals(listOf(camera, sensor), CompositeResource.apisOf(found))
        assertSame(cameraSub, CompositeResource.subresourceForApi(found, camera).get())
        assertSame(sensorSub, CompositeResource.subresourceForApi(found, sensor).get())
        assertEquals("dev", found.name.name)
    }

    @Test
    fun namedFromProviderMatchesARemoteByItsShortName() {
        val cameraSub = FakeResource(camera, "remote:dev")
        val sensorSub = FakeResource(sensor, "remote:dev")
        val resources = mapOf(cameraSub.name to cameraSub, sensorSub.name to sensorSub)

        val found = CompositeResource.namedFromProvider(resources, "dev")

        assertEquals(listOf(camera, sensor), CompositeResource.apisOf(found))
        assertEquals("remote:dev", found.name.name)
    }

    @Test
    fun namedFromProviderNamesTheCompositeAsItsPartsNameThemselves() {
        // A module's dependencies are keyed by the name viam-server sent ("dev"), but a remote's
        // clients name themselves in full ("r:dev").
        val cameraSub = FakeResource(camera, "r:dev")
        val sensorSub = FakeResource(sensor, "r:dev")
        val resources = mapOf(
            FakeResource.resourceName(camera, "dev") to cameraSub,
            FakeResource.resourceName(sensor, "dev") to sensorSub
        )

        val found = CompositeResource.namedFromProvider(resources, "dev")

        assertEquals(listOf(camera, sensor), CompositeResource.apisOf(found))
        assertSame(sensorSub, CompositeResource.subresourceForApi(found, sensor).get())
        assertEquals("r:dev", found.name.name)
    }

    @Test
    fun asTypeWorksForEveryBuiltInApiByItsInterfaceAndItsClass() {
        ResourceManager(emptyList())
        val armSub = mock(Arm::class.java, withSettings().useConstructor("dev").defaultAnswer(CALLS_REAL_METHODS))
        val composite = CompositeResource.compose(armSub, FakeResource(sensor, "dev"))

        assertSame(armSub, CompositeResource.asType(composite, ArmApi::class.java))
        assertSame(armSub, CompositeResource.asType(composite, Arm::class.java))
    }

    @Test
    fun namedFromProviderRejectsMissingAndAmbiguousNames() {
        val a = FakeResource(camera, "one:dev")
        val b = FakeResource(camera, "two:dev")
        val resources = mapOf(a.name to a, b.name to b)

        assertThrows<ResourceNotFoundException> { CompositeResource.namedFromProvider(resources, "nope") }
        val ambiguous = assertThrows<IllegalArgumentException> {
            CompositeResource.namedFromProvider(resources, "dev")
        }
        assertTrue(ambiguous.message!!.contains("one:dev"))
        assertTrue(ambiguous.message!!.contains("two:dev"))
    }
}
