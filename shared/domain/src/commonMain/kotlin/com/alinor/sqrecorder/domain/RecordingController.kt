package com.alinor.sqrecorder.domain

import kotlinx.coroutines.flow.SharedFlow

public enum class RecordingStatus {
    IDLE, RECORDING, PAUSED, COMPLETED, ERROR
}

public data class RecordingState(
    val id: String? = null,
    val status: RecordingStatus = RecordingStatus.IDLE,
    val startTime: Long? = null,
    val duration: Long = 0L,
    val outputPath: String? = null
)

public sealed interface RecordingEvent {
    public data class StateChanged(val state: RecordingState) : RecordingEvent
    public data class Failure(val message: String, val cause: Throwable? = null) : RecordingEvent
}

public interface RecordingController {
    public val events: SharedFlow<RecordingEvent>
    public suspend fun start()
    public suspend fun pause()
    public suspend fun resume()
    public suspend fun stop(): RecordingState
}
