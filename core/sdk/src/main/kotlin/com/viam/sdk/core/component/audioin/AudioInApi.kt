package com.viam.sdk.core.component.audioin

import com.viam.common.v1.Common.GetPropertiesResponse
import com.viam.component.audioin.v1.Audioin.GetAudioResponse
import com.viam.sdk.core.component.ComponentApi

/**
 * The audioin API (`rdk:component:audio_in`). Implemented by [AudioIn]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface AudioInApi : ComponentApi {
    fun getAudio(): AudioStream
    fun getProperties(): Properties
}
