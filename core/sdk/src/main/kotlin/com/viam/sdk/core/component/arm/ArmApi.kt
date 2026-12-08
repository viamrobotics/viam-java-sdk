package com.viam.sdk.core.component.arm

import com.google.protobuf.Struct
import com.viam.common.v1.Common.*
import com.viam.component.arm.v1.Arm.JointPositions
import com.viam.sdk.core.component.ComponentApi
import com.viam.sdk.core.component.arm.Arm

/**
 * The arm API (`rdk:component:arm`). Implemented by [Arm]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface ArmApi : ComponentApi {
    fun getEndPosition(extra: Struct): Pose
    fun moveToPosition(pose: Pose, extra: Struct)
    fun moveToJointPositions(positions: JointPositions, extra: Struct)
    fun getJointPositions(extra: Struct): JointPositions
    fun stop(extra: Struct)
    fun isMoving(): Boolean
    fun getKinematics(extra: Struct): Pair<KinematicsFileFormat, ByteArray>
}
