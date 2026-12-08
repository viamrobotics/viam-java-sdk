package com.viam.sdk.core.component.base

import com.google.protobuf.Struct
import com.viam.common.v1.Common.Vector3
import com.viam.component.base.v1.Base.GetPropertiesResponse
import com.viam.sdk.core.component.ComponentApi

/**
 * The base API (`rdk:component:base`). Implemented by [Base]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface BaseApi : ComponentApi {
    fun moveStraight(distance: Long, velocity: Double, extra: Struct)
    fun spin(angle: Double, velocity: Double, extra: Struct)
    fun setPower(linear: Vector3, angular: Vector3, extra: Struct)
    fun setVelocity(linear: Vector3, angular: Vector3, extra: Struct)
    fun stop(extra: Struct)
    fun isMoving(): Boolean
    fun getProperties(): Properties
}
