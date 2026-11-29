package com.alinor.sqrecorder.domain

/** A stable recording handle plus lifecycle metadata. */
public data class RecordingSession(
    public val id: String,
    public val state: RecordingLifecycle,
    public val startTime: Long,
    public val duration: Long,
    public val filePath: String,
) {
    init {
        require(id.isNotBlank()) { "id must not be blank" }
        require(startTime >= 0L) { "startTime must be non-negative" }
        require(duration >= 0L) { "duration must be non-negative" }
        require(filePath.isNotBlank()) { "filePath must not be blank" }
    }
}

/** Commands accepted by a recording controller; lifecycle reduction remains in RecordingState. */
public sealed interface RecordingCommand {
    public data object StartRecording : RecordingCommand
    public data object PauseRecording : RecordingCommand
    public data object ResumeRecording : RecordingCommand
    public data object StopRecording : RecordingCommand
}
