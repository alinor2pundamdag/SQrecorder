package com.alinor.sqrecorder.core

/** Platform adapter supplies microphone access; common code owns lifecycle and PCM delivery. */
public interface AudioCapturePlatform {
    /** Returns false when runtime microphone permission is not granted. */
    public suspend fun initialize(): Boolean
    public suspend fun start(onPcm: (ByteArray) -> Unit)
    public suspend fun pause()
    public suspend fun resume()
    public suspend fun stop()
}

public sealed class AudioRecorderException(message: String, cause: Throwable? = null) : Exception(message, cause) {
    public class PermissionDenied : AudioRecorderException("Microphone permission denied")
    public class MicrophoneFailure(cause: Throwable) : AudioRecorderException("Microphone initialization/capture failed", cause)
    public class InvalidState(message: String) : AudioRecorderException(message)
}

public class AudioRecorder(
    private val platform: AudioCapturePlatform,
    private val onPcmData: (ByteArray) -> Unit
) {
    private enum class State { NEW, READY, CAPTURING, PAUSED, STOPPED }
    private var state: State = State.NEW

    public suspend fun initialize() {
        check(state == State.NEW) { "initialize() is only valid once" }
        try {
            if (!platform.initialize()) throw AudioRecorderException.PermissionDenied()
            state = State.READY
        } catch (e: AudioRecorderException) {
            throw e
        } catch (e: Throwable) {
            throw AudioRecorderException.MicrophoneFailure(e)
        }
    }

    public suspend fun startCapture() {
        check(state == State.READY) { "Recorder is not ready" }
        try {
            platform.start { pcm -> if (state == State.CAPTURING) onPcmData(pcm.copyOf()) }
            state = State.CAPTURING
        } catch (e: Throwable) {
            state = State.READY
            throw AudioRecorderException.MicrophoneFailure(e)
        }
    }

    public suspend fun pauseCapture() {
        check(state == State.CAPTURING) { "Recorder is not capturing" }
        platform.pause(); state = State.PAUSED
    }

    public suspend fun resumeCapture() {
        check(state == State.PAUSED) { "Recorder is not paused" }
        try { platform.resume(); state = State.CAPTURING }
        catch (e: Throwable) { throw AudioRecorderException.MicrophoneFailure(e) }
    }

    public suspend fun stopCapture() {
        check(state == State.CAPTURING || state == State.PAUSED) { "Recorder is not active" }
        try { platform.stop(); state = State.STOPPED }
        catch (e: Throwable) { throw AudioRecorderException.MicrophoneFailure(e) }
    }
}
