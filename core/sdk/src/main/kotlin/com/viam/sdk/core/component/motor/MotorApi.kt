package com.viam.sdk.core.component.motor

import com.google.protobuf.Struct
import com.viam.sdk.core.component.ComponentApi

/**
 * The motor API (`rdk:component:motor`). Implemented by [Motor]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface MotorApi : ComponentApi {
    fun setPower(power: Double, extra: Struct)
    fun goFor(rpm: Double, revolutions: Double, extra: Struct)
    fun goTo(rpm: Double, positionRevolutions: Double, extra: Struct)
    fun resetZeroPosition(offset: Double, extra: Struct)
    fun getPosition(extra: Struct): Double
    fun getProperties(extra: Struct): Motor.Properties
    fun stop(extra: Struct)
    fun isPowered(extra: Struct): Pair<Boolean, Double>
    fun isMoving(): Boolean
}
