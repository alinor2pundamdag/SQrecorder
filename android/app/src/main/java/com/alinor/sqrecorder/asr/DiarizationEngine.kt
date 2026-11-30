package com.alinor.sqrecorder.asr

import kotlin.math.abs
import kotlin.math.sqrt

data class SpeakerSpan(val startFrame: Int, val endFrame: Int, val speaker: Int, val rms: Float)

/**
 * Offline coarse speaker-turn segmentation using frame energy and zero-crossing
 * features. Speaker IDs are acoustic clusters for this clip, not identities.
 */
class DiarizationEngine(private val frameSamples: Int = 1600, private val threshold: Float = 0.018f) {
    init { require(frameSamples >= 160 && threshold >= 0f) }

    private data class Feature(val rms: Float, val zcr: Float)
    fun analyze(pcm: ShortArray): List<SpeakerSpan> {
        if (pcm.isEmpty()) return emptyList()
        val features = pcm.indices.step(frameSamples).map { start ->
            val end = minOf(pcm.size, start + frameSamples)
            var energy = 0.0
            var crossings = 0
            for (i in start until end) {
                val x = pcm[i] / 32768.0
                energy += x * x
                if (i > start && (pcm[i] < 0) != (pcm[i - 1] < 0)) crossings++
            }
            Feature(sqrt(energy / (end - start)).toFloat(), crossings.toFloat() / (end - start))
        }
        val voiced = features.filter { it.rms >= threshold }
        if (voiced.isEmpty()) return emptyList()
        val zLow = voiced.minOf { it.zcr }
        val zHigh = voiced.maxOf { it.zcr }
        val pivot = (zLow + zHigh) * 0.5f
        val spans = mutableListOf<SpeakerSpan>()
        var start = -1
        var activeSpeaker = 0
        var energySum = 0f
        var frames = 0
        for (frame in 0..features.size) {
            val f = features.getOrNull(frame)
            val isVoiced = f != null && f.rms >= threshold
            val speaker = if (f != null && f.zcr >= pivot) 1 else 0
            if (isVoiced && (start < 0 || speaker != activeSpeaker)) {
                if (start >= 0) spans += SpeakerSpan(start, frame, activeSpeaker, energySum / frames)
                start = frame
                activeSpeaker = speaker
                energySum = 0f
                frames = 0
            }
            if (isVoiced) { energySum += f!!.rms; frames++ }
            if (!isVoiced && start >= 0) {
                spans += SpeakerSpan(start, frame, activeSpeaker, energySum / frames)
                start = -1; energySum = 0f; frames = 0
            }
        }
        return spans
    }
}
