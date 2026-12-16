package com.viam.sdk.core.component.gantry

import com.google.protobuf.Struct
import com.viam.common.v1.Common.KinematicsFileFormat
import com.viam.sdk.core.component.ComponentApi

/**
 * The gantry API (`rdk:component:gantry`). Implemented by [Gantry]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface GantryApi : ComponentApi {
    fun getPosition(extra: Struct): List<Double>
    fun moveToPosition(positions: List<Double>, speeds: List<Double>, extra: Struct)
    fun home(extra: Struct): Boolean
    fun getLengths(extra: Struct): List<Double>
    fun stop(extra: Struct)
    fun isMoving(): Boolean
    fun getKinematics(extra: Struct): Pair<KinematicsFileFormat, ByteArray>
}
