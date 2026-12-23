package com.viam.sdk.core.resource

import com.google.protobuf.Struct
import com.google.protobuf.Value
import com.viam.common.v1.Common.ResourceName

/** A minimal resource for tests: records doCommand and close calls. */
class FakeResource(subtype: Subtype, name: String, private val tag: String = subtype.resourceSubtype) :
    Resource(subtype, resourceName(subtype, name)) {

    var closeCount = 0
    var closeError: RuntimeException? = null

    override fun doCommand(command: Map<String, Value>): Struct =
        Struct.newBuilder().putFields("from", Value.newBuilder().setStringValue(tag).build()).build()

    override fun close() {
        closeCount++
        closeError?.let { throw it }
    }

    companion object {
        fun resourceName(subtype: Subtype, name: String): ResourceName = ResourceName.newBuilder()
            .setNamespace(subtype.namespace)
            .setType(subtype.resourceType)
            .setSubtype(subtype.resourceSubtype)
            .setName(name)
            .build()

        fun component(subtype: String) =
            Subtype(Subtype.NAMESPACE_RDK, Subtype.RESOURCE_TYPE_COMPONENT, subtype)
    }
}
