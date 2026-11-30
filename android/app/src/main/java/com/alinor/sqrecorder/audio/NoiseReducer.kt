package com.alinor.sqrecorder.audio

import kotlin.math.abs

/** Adaptive downward expander/noise gate for signed PCM16. */
class NoiseReducer(
    private val threshold: Float = 0.009f,
    private val attenuation: Float = 0.08f,
    private val attack: Float = 0.45f,
    private val release: Float = 0.025f
) {
    init {
        require(threshold in 0f..0.5f)
        require(attenuation in 0f..1f && attack in 0f..1f && release in 0f..1f)
    }

    private var envelope = 0f
    private var gain = 1f
    private var noiseFloor = threshold * 0.5f

    fun process(input: ShortArray, output: ShortArray = ShortArray(input.size)): ShortArray {
        require(output.size >= input.size)
        input.indices.forEach { i ->
            val level = abs(input[i].toInt()) / 32768f
            val coefficient = if (level > envelope) 0.25f else 0.035f
            envelope += coefficient * (level - envelope)
            if (envelope < threshold) {
                noiseFloor += release * (envelope - noiseFloor)
            } else {
                noiseFloor *= (1f - release * 0.1f)
            }
            val gate = maxOf(threshold, noiseFloor * 2.2f)
            val target = if (envelope < gate) attenuation else 1f
            val rate = if (target < gain) attack else release
            gain += rate * (target - gain)
            output[i] = (input[i] * gain).toInt().coerceIn(-32768, 32767).toShort()
        }
        return output
    }

    fun reset() {
        envelope = 0f
        gain = 1f
        noiseFloor = threshold * 0.5f
    }
}
