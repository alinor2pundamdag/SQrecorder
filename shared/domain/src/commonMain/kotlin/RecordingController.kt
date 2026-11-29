package com.alinor.sqrecorder.domain

import kotlinx.coroutines.flow.SharedFlow

/** Platform adapters implement this contract; this controller owns semantic state. */
public interface RecordingController {
    /** Read-only hot stream. Implementations should use a non-replaying SharedFlow. */
    public val events: SharedFlow<RecordingControllerEvent>
    public suspend fun start()
    public suspend fun pause()
    public suspend fun resume()
    public suspend fun stop()
    public fun getCurrentState(): RecordingState
}

public sealed interface RecordingControllerEvent {
    public data class StateChanged(
        public val previous: RecordingState,
        public val current: RecordingState,
        public val cause: RecordingEvent,
    ) : RecordingControllerEvent

    public data class CommandRejected(
        public val state: RecordingState,
        public val command: RecordingEvent,
        public val reason: RecordingTransitionError,
    ) : RecordingControllerEvent

    public data class AdapterFailure(
        public val state: RecordingState,
        public val code: String,
    ) : RecordingControllerEvent {
        init { require(code.isNotBlank()) { "Failure code must not be blank" } }
    }
}
