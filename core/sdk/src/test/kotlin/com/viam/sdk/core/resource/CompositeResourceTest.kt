package com.viam.sdk.core.resource

import com.viam.sdk.core.resource.FakeResource.Companion.component
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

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
        assertThrows<IllegalArgumentException> {
            CompositeResource.compose(FakeResource(camera, "a"), FakeResource(sensor, "b"))
        }
        assertThrows<IllegalArgumentException> {
            CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(camera, "dev"))
        }
        assertThrows<IllegalArgumentException> { CompositeResource("dev", emptyMap()) }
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

        assertSame(cameraSub, CompositeResource.asType(composite, camera, FakeResource::class.java).get())
        assertFalse(CompositeResource.asType(composite, camera, String::class.java).isPresent)

        assertEquals(listOf(camera, sensor), CompositeResource.apisOf(composite))
        assertEquals(listOf(sensor), CompositeResource.apisOf(plain))
        assertTrue(composite is MultiApiResource)
    }
}
