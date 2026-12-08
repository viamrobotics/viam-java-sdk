package com.viam.sdk.core.component.button

import com.google.protobuf.Struct
import com.google.protobuf.Value
import com.viam.common.v1.Common.*
import com.viam.sdk.core.component.ComponentApi

/**
 * The button API (`rdk:component:button`). Implemented by [Button]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface ButtonApi : ComponentApi {
    fun push(extra: Struct)
}
