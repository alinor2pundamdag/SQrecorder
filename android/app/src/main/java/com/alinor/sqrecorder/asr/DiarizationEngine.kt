package com.alinor.sqrecorder.asr

import kotlin.math.sqrt

data class SpeakerSegment(
    val startMs: Long,
    val endMs: Long,
    val speakerLabel: String,
    val meanRms: Float,
    /** Legacy frame-index fields retained for the Pack 4 integration contract. */
    val startFrame: Long = startMs,
    val endFrame: Long = endMs,
    val speaker: Int = if (speakerLabel == "Speaker A") 0 else 1,
)

/**
 * Lightweight energy VAD plus coarse two-cluster turn segmentation.
 * Clusters are acoustic heuristics (energy/zero-crossing), never speaker identity.
 * Input is mono signed PCM16 little-endian. Call reset() at each recording boundary.
 */
class DiarizationEngine(
    private val sampleRateHz: Int = 16_000,
    private val frameSamples: Int = 1_600,
    private val energyThreshold: Float = 0.018f,
    private val silenceFramesToClose: Int = 2,
) {
    init {
        require(sampleRateHz > 0)
        require(frameSamples >= 160)
        require(energyThreshold >= 0f)
        require(silenceFramesToClose >= 1)
    }

    private data class Feature(val rms: Float, val zcr: Float)
    private data class ActiveTurn(val startMs: Long, val speaker: Int, var lastEndMs: Long, var rmsTotal: Float, var frames: Int)
    private val segments = mutableListOf<SpeakerSegment>()
    private var sampleCursor = 0L
    private var active: ActiveTurn? = null
    private var silentFrames = 0
    private val recentVoicedZcr = ArrayDeque<Float>()

    @Synchronized
    fun processAudioChunk(pcmData: ByteArray) {
        require(pcmData.size % 2 == 0) { "PCM16 chunk must contain complete samples" }
        val samples = ShortArray(pcmData.size / 2) { i ->
            ((pcmData[i * 2 + 1].toInt() shl 8) or (pcmData[i * 2].toInt() and 0xff)).toShort()
        }
        var offset = 0
        while (offset < samples.size) {
            val end = minOf(samples.size, offset + frameSamples)
            val feature = feature(samples, offset, end)
            val frameStartMs = sampleCursor * 1000L / sampleRateHz
            sampleCursor += (end - offset)
            val frameEndMs = sampleCursor * 1000L / sampleRateHz
            if (feature.rms < energyThreshold) {
                silentFrames++
                if (silentFrames >= silenceFramesToClose) closeTurn()
            } else {
                silentFrames = 0
                recentVoicedZcr.addLast(feature.zcr)
                while (recentVoicedZcr.size > 80) recentVoicedZcr.removeFirst()
                val pivot = if (recentVoicedZcr.isEmpty()) feature.zcr else recentVoicedZcr.average().toFloat()
                // Two deterministic acoustic buckets; no biometric/voiceprint claim.
                val speaker = if (feature.zcr >= pivot) 1 else 0
                val current = active
                if (current == null || current.speaker != speaker) {
                    closeTurn()
                    active = ActiveTurn(frameStartMs, speaker, frameEndMs, feature.rms, 1)
                } else {
                    current.lastEndMs = frameEndMs
                    current.rmsTotal += feature.rms
                    current.frames++
                }
            }
            offset = end
        }
    }

    @Synchronized
    fun getSpeakerTurns(): List<SpeakerSegment> {
        val snapshot = segments.toMutableList()
        active?.let { snapshot += it.toSegment() }
        return snapshot.toList()
    }

    @Synchronized
    fun reset() {
        segments.clear()
        active = null
        sampleCursor = 0L
        silentFrames = 0
        recentVoicedZcr.clear()
    }

    /** Compatibility helper for tests/callers holding PCM samples instead of bytes. */
    fun analyze(pcm: ShortArray): List<SpeakerSegment> {
        reset()
        val bytes = ByteArray(pcm.size * 2)
        pcm.forEachIndexed { i, sample ->
            bytes[i * 2] = sample.toByte()
            bytes[i * 2 + 1] = (sample.toInt() shr 8).toByte()
        }
        processAudioChunk(bytes)
        return getSpeakerTurns()
    }

    private fun closeTurn() {
        active?.let { segments += it.toSegment() }
        active = null
    }

    private fun ActiveTurn.toSegment() = SpeakerSegment(
        startMs = startMs,
        endMs = lastEndMs.coerceAtLeast(startMs),
        speakerLabel = if (speaker == 0) "Speaker A" else "Speaker B",
        meanRms = if (frames > 0) rmsTotal / frames else 0f,
    )

    private fun feature(samples: ShortArray, start: Int, end: Int): Feature {
        var sumSquares = 0.0
        var crossings = 0
        for (i in start until end) {
            val sample = samples[i]
            val normalized = sample / 32768.0
            sumSquares += normalized * normalized
            if (i > start && (sample < 0) != (samples[i - 1] < 0)) crossings++
        }
        val count = (end - start).coerceAtLeast(1)
        return Feature(sqrt(sumSquares / count).toFloat(), crossings.toFloat() / count)
    }
}
