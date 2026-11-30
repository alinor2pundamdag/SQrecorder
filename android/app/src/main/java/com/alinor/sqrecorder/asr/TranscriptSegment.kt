package com.alinor.sqrecorder.asr

/** Stable transcript timing model; confidence is normalized to [0, 1]. */
data class TranscriptSegment(
    val text: String,
    val startMs: Long,
    val endMs: Long,
    val confidence: Float = 1f,
) {
    init {
        require(startMs >= 0L) { "startMs must be non-negative" }
        require(endMs >= startMs) { "endMs must not precede startMs" }
        require(confidence in 0f..1f) { "confidence must be within 0..1" }
    }
}
