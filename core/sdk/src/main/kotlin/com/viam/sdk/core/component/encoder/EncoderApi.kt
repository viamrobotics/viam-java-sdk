package com.viam.sdk.core.component.encoder

import com.google.protobuf.Struct
import com.viam.component.encoder.v1.Encoder.GetPropertiesResponse
import com.viam.component.encoder.v1.Encoder.PositionType
import com.viam.sdk.core.component.ComponentApi

/**
 * The encoder API (`rdk:component:encoder`). Implemented by [Encoder]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface EncoderApi : ComponentApi {
    fun resetPosition(extra: Struct)
    fun getPosition(positionType: PositionType?, extra: Struct): Pair<Float, PositionType>
    fun getProperties(extra: Struct): Properties
}
