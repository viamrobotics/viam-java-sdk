package com.viam.sdk.core.resource

import com.viam.sdk.core.exception.DuplicateResourceException
import com.viam.sdk.core.exception.ResourceNotFoundException
import com.viam.sdk.core.exception.ResourceSubtypeNotFoundException
import com.viam.sdk.core.module.CamSensor
import com.viam.sdk.core.resource.FakeResource.Companion.component
import com.viam.sdk.core.resource.FakeResource.Companion.resourceName
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class ResourceManagerCompositeTest {
    private val camera = component("camera")
    private val sensor = component("sensor")
    private val movementSensor = component("movement_sensor")

    @Test
    fun compositeIsStoredAsEachApisSubUnderEachName() {
        val cameraSub = FakeResource(camera, "dev")
        val sensorSub = FakeResource(sensor, "dev")
        val composite = CompositeResource.compose(cameraSub, sensorSub)
        val manager = ResourceManager(listOf(composite))

        assertSame(cameraSub, manager.getResource(FakeResource::class.java, resourceName(camera, "dev")))
        assertSame(sensorSub, manager.getResource(FakeResource::class.java, resourceName(sensor, "dev")))
        assertEquals(
            setOf(resourceName(camera, "dev"), resourceName(sensor, "dev")),
            manager.resourceNames()
        )
        assertSame(composite, manager.getHandle(resourceName(camera, "dev")))
        assertSame(composite, manager.getHandle(resourceName(sensor, "dev")))
    }

    @Test
    fun ordinaryResourcesAreUnchanged() {
        val plain = FakeResource(camera, "plain")
        val manager = ResourceManager(listOf(plain))

        assertSame(plain, manager.getResource(FakeResource::class.java, resourceName(camera, "plain")))
        assertSame(plain, manager.getHandle(resourceName(camera, "plain")))
        assertThrows<DuplicateResourceException> { manager.add(FakeResource(camera, "plain")) }
    }

    @Test
    fun removingAnyNameRemovesAllAndClosesOnce() {
        val cameraSub = FakeResource(camera, "dev")
        val sensorSub = FakeResource(sensor, "dev")
        val other = FakeResource(camera, "other")
        val manager = ResourceManager(listOf(CompositeResource.compose(cameraSub, sensorSub), other))

        manager.removeResource(resourceName(sensor, "dev"))

        assertFalse(manager.isManaging(resourceName(camera, "dev")))
        assertFalse(manager.isManaging(resourceName(sensor, "dev")))
        assertThrows<ResourceNotFoundException> { manager.getHandle(resourceName(camera, "dev")) }
        assertEquals(1, cameraSub.closeCount)
        assertEquals(1, sensorSub.closeCount)
        assertTrue(manager.isManaging(resourceName(camera, "other")))
        assertEquals(0, other.closeCount)
        assertThrows<ResourceNotFoundException> {
            manager.getResource(FakeResource::class.java, resourceName(camera, "dev"))
        }
    }

    @Test
    fun sharedObjectUnderTwoApisIsClosedOnce() {
        val shared = FakeResource(camera, "dev")
        val composite = CompositeResource("dev", mapOf(camera to shared, sensor to shared))
        val manager = ResourceManager(listOf(composite))

        assertSame(shared, manager.getResource(FakeResource::class.java, resourceName(sensor, "dev")))
        manager.removeResource(resourceName(camera, "dev"))

        assertEquals(1, shared.closeCount)
        assertTrue(manager.resourceNames().isEmpty())
    }

    @Test
    fun takenNameAddsNothing() {
        val manager = ResourceManager(listOf(FakeResource(sensor, "dev")))
        val composite = CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(sensor, "dev"))

        assertThrows<DuplicateResourceException> { manager.add(composite) }

        assertFalse(manager.isManaging(resourceName(camera, "dev")))
        assertFalse(manager.getHandle(resourceName(sensor, "dev")) is CompositeResource)
    }

    @Test
    fun unregisteredApiAddsNothing() {
        val gizmo = Subtype("acme", Subtype.RESOURCE_TYPE_COMPONENT, "gizmo-${System.nanoTime()}")
        val manager = ResourceManager(emptyList())
        val composite = CompositeResource.compose(FakeResource(camera, "dev"), FakeResource(gizmo, "dev"))

        assertThrows<ResourceSubtypeNotFoundException> { manager.add(composite) }

        assertTrue(manager.resourceNames().isEmpty())
    }

    @Test
    fun closeRemovesEverythingOnce() {
        val cameraSub = FakeResource(camera, "dev")
        val imuSub = FakeResource(movementSensor, "dev")
        val plain = FakeResource(sensor, "plain")
        val manager = ResourceManager(listOf(CompositeResource.compose(cameraSub, imuSub), plain))

        manager.close()

        assertTrue(manager.resourceNames().isEmpty())
        assertEquals(1, cameraSub.closeCount)
        assertEquals(1, imuSub.closeCount)
        assertEquals(1, plain.closeCount)
    }

    @Test
    fun failingCloseStillRemovesAllNames() {
        val cameraSub = FakeResource(camera, "dev").apply { closeError = IllegalStateException("boom") }
        val manager = ResourceManager(listOf(CompositeResource.compose(cameraSub, FakeResource(sensor, "dev"))))

        assertThrows<IllegalStateException> { manager.removeResource(resourceName(camera, "dev")) }

        assertTrue(manager.resourceNames().isEmpty())
        assertThrows<ResourceNotFoundException> { manager.getHandle(resourceName(sensor, "dev")) }
    }

    @Test
    fun lookupOfRemovedNameSharingABareNameThrowsInsteadOfRecursing() {
        // Two ordinary resources with the same bare name under different APIs hit the same
        // short-name index a composite always uses.
        val manager = ResourceManager(listOf(FakeResource(camera, "x"), FakeResource(sensor, "x")))

        manager.removeResource(resourceName(sensor, "x"))

        assertThrows<ResourceNotFoundException> {
            manager.getResource(FakeResource::class.java, resourceName(sensor, "x"))
        }
        assertTrue(manager.isManaging(resourceName(camera, "x")))
    }

    @Test
    fun lookupForAnApiWithNoResourceDoesNotReturnAnotherApiWithTheSameName() {
        // A composite also serving a custom API that has no client here.
        val gizmo = Subtype("acme", Subtype.RESOURCE_TYPE_COMPONENT, "gizmo")
        val manager = ResourceManager(listOf(FakeResource(sensor, "combo"), FakeResource(movementSensor, "combo")))

        assertThrows<ResourceNotFoundException> { manager.getResource(Resource::class.java, resourceName(gizmo, "combo")) }
    }

    @Test
    fun shortNameFindsAUniqueRemoteResourceOfTheSameApi() {
        val remoteCamera = FakeResource(camera, "myremote:dev")
        val manager = ResourceManager(listOf(remoteCamera, FakeResource(sensor, "other")))

        assertSame(remoteCamera, manager.getResource(Resource::class.java, resourceName(camera, "dev")))
        assertThrows<ResourceNotFoundException> { manager.getResource(Resource::class.java, resourceName(sensor, "dev")) }
    }

    @Test
    fun ambiguousShortNameIsNotFound() {
        val manager = ResourceManager(listOf(FakeResource(camera, "r1:dev"), FakeResource(camera, "r2:dev")))

        assertThrows<ResourceNotFoundException> { manager.getResource(Resource::class.java, resourceName(camera, "dev")) }
    }

    @Test
    fun exactNameOfTheWrongTypeThrowsInsteadOfFallingBackToARemote() {
        // "dev" is a local camera that is not a CamSensor. A remote's camera shares the short name
        // and is one, but it is a different resource and must not be returned in its place.
        val local = FakeResource(camera, "dev")
        val remote = CamSensor("remote:dev")
        val manager = ResourceManager(listOf(local, remote))

        val error = assertThrows<ResourceNotFoundException> {
            manager.getResource(CamSensor::class.java, resourceName(camera, "dev"))
        }

        assertTrue(error.message!!.contains(FakeResource::class.java.name))
        assertTrue(error.message!!.contains(CamSensor::class.java.name))
        assertSame(local, manager.getResource(Resource::class.java, resourceName(camera, "dev")))
    }
}
