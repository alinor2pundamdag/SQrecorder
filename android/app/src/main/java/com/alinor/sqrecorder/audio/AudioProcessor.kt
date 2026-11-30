package com.alinor.sqrecorder.audio

/** Ordered, reusable PCM16 processing chain. Disabled stages are bypassed. */
class AudioProcessor(
    private val voiceFocus: VoiceFocusProcessor? = null,
    private val noiseReducer: NoiseReducer? = null,
    private val normalizationTarget: Float? = null
) {
    init { normalizationTarget?.let { require(it in 0.1f..1f) } }

    fun process(pcm: ShortArray): ShortArray {
        var frame = pcm.copyOf()
        voiceFocus?.let { frame = it.process(frame) }
        noiseReducer?.let { frame = it.process(frame) }
        normalizationTarget?.let { target ->
            val peak = frame.maxOfOrNull { kotlin.math.abs(it.toInt()) } ?: 0
            if (peak > 0) {
                val scale = target * 32767f / peak
                frame = ShortArray(frame.size) { i ->
                    (frame[i] * scale).toInt().coerceIn(-32768, 32767).toShort()
                }
            }
        }
        return frame
    }

    fun reset() {
        voiceFocus?.reset()
        noiseReducer?.reset()
    }
}
