package com.alinor.sqrecorder.domain

/**
 * Recorder lifecycle and integrity are independent dimensions.
 * Integrity is monotonic: transitions may escalate but never silently clear an incident.
 */
public enum class RecordingLifecycle {
    IDLE, PREPARING, RECORDING, PAUSED, STOPPING, COMPLETED, ERROR,
}

public enum class RecordingIntegrity {
    CLEAN, WARNING, KNOWN_GAP, UNKNOWN,
}

public data class RecordingState(
    public val lifecycle: RecordingLifecycle = RecordingLifecycle.IDLE,
    public val integrity: RecordingIntegrity = RecordingIntegrity.CLEAN,
    public val errorCode: String? = null,
) {
    init {
        require(errorCode == null || errorCode.isNotBlank()) { "errorCode must not be blank" }
        require(lifecycle == RecordingLifecycle.ERROR || errorCode == null) {
            "errorCode is only valid for ERROR lifecycle"
        }
        require(lifecycle != RecordingLifecycle.ERROR || errorCode != null) {
            "ERROR lifecycle requires an errorCode"
        }
    }

    public fun transition(event: RecordingEvent): RecordingTransition {
        val nextLifecycle = when (event) {
            RecordingEvent.Prepare -> when (lifecycle) {
                RecordingLifecycle.IDLE, RecordingLifecycle.COMPLETED -> RecordingLifecycle.PREPARING
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            RecordingEvent.Start -> when (lifecycle) {
                RecordingLifecycle.PREPARING -> RecordingLifecycle.RECORDING
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            RecordingEvent.Pause -> when (lifecycle) {
                RecordingLifecycle.RECORDING -> RecordingLifecycle.PAUSED
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            RecordingEvent.Resume -> when (lifecycle) {
                RecordingLifecycle.PAUSED -> RecordingLifecycle.RECORDING
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            RecordingEvent.Stop -> when (lifecycle) {
                RecordingLifecycle.RECORDING, RecordingLifecycle.PAUSED -> RecordingLifecycle.STOPPING
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            RecordingEvent.Finish -> when (lifecycle) {
                RecordingLifecycle.STOPPING -> RecordingLifecycle.COMPLETED
                else -> return rejected(RecordingTransitionError.INVALID_LIFECYCLE)
            }
            is RecordingEvent.Fail -> when (lifecycle) {
                RecordingLifecycle.COMPLETED, RecordingLifecycle.ERROR ->
                    return rejected(RecordingTransitionError.TERMINAL_STATE)
                else -> RecordingLifecycle.ERROR
            }
            is RecordingEvent.IntegrityChanged -> lifecycle
        }

        val nextIntegrity = when (event) {
            RecordingEvent.Prepare -> RecordingIntegrity.CLEAN
            is RecordingEvent.IntegrityChanged -> maxIntegrity(integrity, event.integrity)
            else -> integrity
        }
        val nextError = when (event) {
            RecordingEvent.Prepare -> null
            is RecordingEvent.Fail -> event.code
            else -> errorCode
        }
        return RecordingTransition.Accepted(copy(
            lifecycle = nextLifecycle,
            integrity = nextIntegrity,
            errorCode = nextError,
        ))
    }

    private fun rejected(error: RecordingTransitionError): RecordingTransition =
        RecordingTransition.Rejected(this, error)

    private fun maxIntegrity(current: RecordingIntegrity, incoming: RecordingIntegrity): RecordingIntegrity =
        if (incoming.ordinal > current.ordinal) incoming else current
}

public sealed interface RecordingEvent {
    public data object Prepare : RecordingEvent
    public data object Start : RecordingEvent
    public data object Pause : RecordingEvent
    public data object Resume : RecordingEvent
    public data object Stop : RecordingEvent
    public data object Finish : RecordingEvent
    public data class Fail(public val code: String) : RecordingEvent {
        init { require(code.isNotBlank()) { "Failure code must not be blank" } }
    }
    public data class IntegrityChanged(public val integrity: RecordingIntegrity) : RecordingEvent
}

public enum class RecordingTransitionError { INVALID_LIFECYCLE, TERMINAL_STATE }

public sealed interface RecordingTransition {
    public val state: RecordingState
    public data class Accepted(override val state: RecordingState) : RecordingTransition
    public data class Rejected(
        override val state: RecordingState,
        public val error: RecordingTransitionError,
    ) : RecordingTransition
}
