package com.viam.sdk.core.component.board

import com.google.protobuf.Struct
import com.viam.component.board.v1.Board.PowerMode
import com.viam.component.board.v1.Board.StreamTicksResponse
import com.viam.sdk.core.component.ComponentApi
import java.time.Duration as JDuration
import java.util.*
import java.util.stream.Stream
import kotlin.time.Duration
import kotlin.time.toJavaDuration

/**
 * The board API (`rdk:component:board`). Implemented by [Board]; implement it directly to serve this
 * API from an object that also serves other APIs.
 */
interface BoardApi : ComponentApi {
    fun setGpioState(pin: String, high: Boolean, extra: Struct)
    fun getGpioState(pin: String, extra: Struct): Boolean
    fun setPwm(pin: String, dutyCyclePct: Double, extra: Struct)
    fun getPwm(pin: String, extra: Struct): Double
    fun setPwmFrequency(pin: String, frequencyHz: Int, extra: Struct)
    fun getPwmFrequency(pin: String, extra: Struct): Int
    fun writeAnalog(pin: String, value: Int, extra: Struct)
    fun getAnalogReaderValue(analogReader: String, extra: Struct): Int
    fun getDigitalInterruptValue(digitalInterrupt: String, extra: Struct): Int
    fun streamTicks(interrupts: List<String>, extra: Struct): Iterator<Tick>
    fun addCallbacks(interrupts: List<String>, tickQueue: Queue<Tick>, extra: Struct)
    fun setPowerMode(powerMode: PowerMode, duration: JDuration, extra: Struct)
}
