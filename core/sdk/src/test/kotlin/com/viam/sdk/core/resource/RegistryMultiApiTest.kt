package com.viam.sdk.core.resource

import com.viam.sdk.core.exception.DuplicateModelException
import com.viam.sdk.core.exception.ModelNotFoundException
import com.viam.sdk.core.resource.FakeResource.Companion.component
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.util.UUID

/**
 * The Registry is global and has no reset, so every test uses its own model name.
 */
class RegistryMultiApiTest {
    private val camera = component("camera")
    private val sensor = component("sensor")
    private val movementSensor = component("movement_sensor")

    private fun uniqueModel() = Model("acme:test:${UUID.randomUUID()}")

    private fun registration() =
        ResourceCreatorRegistration { config, _ -> FakeResource(camera, config.name) }

    @Test
    fun registersUnderEveryApiAndRecordsSortedSet() {
        val model = uniqueModel()
        val reg = registration()

        Registry.registerMultiApi(listOf(sensor, movementSensor, camera), model, reg)

        assertEquals(listOf(camera, movementSensor, sensor), Registry.apisForModel(model))
        for (api in listOf(camera, movementSensor, sensor)) {
            assertSame(reg.creator, Registry.lookupResourceCreator(api, model))
        }
    }

    @Test
    fun duplicateApisAreDeduped() {
        val model = uniqueModel()
        Registry.registerMultiApi(listOf(sensor, camera, sensor), model, registration())
        assertEquals(listOf(camera, sensor), Registry.apisForModel(model))
    }

    @Test
    fun singleApiBehavesLikeOrdinaryRegistration() {
        val model = uniqueModel()
        val reg = registration()

        Registry.registerMultiApi(listOf(camera), model, reg)

        assertSame(reg.creator, Registry.lookupResourceCreator(camera, model))
        assertTrue(Registry.apisForModel(model).isEmpty())
    }

    @Test
    fun ordinaryAndUnknownModelsHaveNoApiSet() {
        val model = uniqueModel()
        Registry.registerResourceCreator(camera, model, registration())
        assertTrue(Registry.apisForModel(model).isEmpty())
        assertTrue(Registry.apisForModel(uniqueModel()).isEmpty())
    }

    @Test
    fun emptyApiListThrows() {
        assertThrows<IllegalArgumentException> {
            Registry.registerMultiApi(emptyList(), uniqueModel(), registration())
        }
    }

    @Test
    fun twoKinematicApisThrowAndRegisterNothing() {
        val model = uniqueModel()
        assertThrows<IllegalArgumentException> {
            Registry.registerMultiApi(listOf(component("arm"), component("gripper"), camera), model, registration())
        }
        assertThrows<ModelNotFoundException> { Registry.lookupResourceCreator(camera, model) }
        assertTrue(Registry.apisForModel(model).isEmpty())
    }

    @Test
    fun oneKinematicApiIsAllowed() {
        val model = uniqueModel()
        Registry.registerMultiApi(listOf(component("arm"), camera), model, registration())
        assertEquals(listOf(component("arm"), camera), Registry.apisForModel(model))
    }

    @Test
    fun modelAlreadyRegisteredThrowsAndRegistersNothingNew() {
        val model = uniqueModel()
        Registry.registerResourceCreator(sensor, model, registration())

        assertThrows<DuplicateModelException> {
            Registry.registerMultiApi(listOf(camera, movementSensor), model, registration())
        }
        assertThrows<ModelNotFoundException> { Registry.lookupResourceCreator(camera, model) }
        assertTrue(Registry.apisForModel(model).isEmpty())
    }

    @Test
    fun compositeModelCannotGainAnApiOutsideItsSet() {
        val model = uniqueModel()
        Registry.registerMultiApi(listOf(camera, sensor), model, registration())

        assertThrows<DuplicateModelException> {
            Registry.registerResourceCreator(movementSensor, model, registration())
        }
    }

    @Test
    fun validatorIsRegisteredUnderEveryApi() {
        val model = uniqueModel()
        val reg = ResourceCreatorRegistration(
            { config, _ -> FakeResource(camera, config.name) },
            { _ -> setOf("dep") })

        Registry.registerMultiApi(listOf(camera, sensor), model, reg)

        assertTrue(Registry.lookupValidator(camera, model).isPresent)
        assertTrue(Registry.lookupValidator(sensor, model).isPresent)
    }
}
