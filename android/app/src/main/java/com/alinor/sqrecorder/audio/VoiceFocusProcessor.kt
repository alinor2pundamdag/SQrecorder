package com.alinor.sqrecorder.audio

import kotlin.math.abs
import kotlin.math.max

/**
 * Low-cost PCM voice enhancement for live capture: DC/high-pass removal,
 * adaptive envelope gating and bounded soft limiting. This is DSP enhancement,
 * not source separation or an ML speaker-isolation model.
 */
class VoiceFocusProcessor(
    private val gate: Float = 0.012f,
    private val limit: Float = 0.92f,
    private val highPassCoefficient: Double = 0.995
) {
    init {
        require(gate in 0f..0.2f)
        require(limit in 0.5f..1f)
        require(highPassCoefficient in 0.8..0.9999)
    }

    private var previousInput = 0.0
    private var previousOutput = 0.0
    private var envelope = 0.0

    fun process(input: ShortArray, output: ShortArray = input): ShortArray {
        require(output.size >= input.size)
        for (i in input.indices) {
            val x = input[i].toDouble() / 32768.0
            val highPassed = highPassCoefficient * (previousOutput + x - previousInput)
            previousInput = x
            previousOutput = highPassed
            envelope = max(abs(highPassed), envelope * 0.995)
            val adaptiveGate = max(gate.toDouble(), envelope * 0.035)
            var y = if (abs(highPassed) < adaptiveGate) highPassed * 0.08 else highPassed
            y = y / (1.0 + abs(y))
            y = (y * 2.0).coerceIn(-limit.toDouble(), limit.toDouble())
            output[i] = (y * 32767.0).toInt().coerceIn(-32768, 32767).toShort()
        }
        return output
    }

    fun reset() {
        previousInput = 0.0
        previousOutput = 0.0
        envelope = 0.0
    }
}
