package com.viam.sdk.core.component.nswitch

import com.google.protobuf.Struct
import com.google.protobuf.Value
import com.viam.common.v1.Common.*
import com.viam.sdk.core.component.ComponentApi

/**
 * The switch API (`rdk:component:switch`). Implemented by [Switch]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface SwitchApi : ComponentApi {
    fun getPosition(extra: Struct): UInt
    fun setPosition(position: UInt, extra: Struct)
    fun getNumberOfPositions(extra: Struct): UInt
}
