package com.alinor.sqrecorder.audio

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

enum class CaptureStatus { IDLE, RECORDING, PAUSED, STOPPED, FAILED }

data class CaptureState(
    val status: CaptureStatus = CaptureStatus.IDLE,
    val output: File? = null,
    val elapsedMs: Long = 0,
    val error: String? = null,
)

interface CaptureBackend {
    fun start(output: File)
    fun pause()
    fun resume()
    fun stop(): Long
    fun release()
}

/** Owns the capture lifecycle and exposes immutable state to UI observers. */
class RecordingController(
    private val backend: CaptureBackend,
    private val directory: File,
) {
    private val mutableState = MutableStateFlow(CaptureState())
    val state: StateFlow<CaptureState> = mutableState

    @Synchronized
    fun start(name: String = "recording-${System.currentTimeMillis()}.wav") {
        check(mutableState.value.status in setOf(
            CaptureStatus.IDLE, CaptureStatus.STOPPED, CaptureStatus.FAILED,
        )) { "Capture is already active" }
        require(name.isNotBlank() && File(name).name == name && name != "." && name != "..") {
            "Recording name must be a plain file name"
        }
        require(directory.exists() || directory.mkdirs()) { "Cannot create recording directory" }
        val output = File(directory.canonicalFile, name)
        try {
            backend.start(output)
            mutableState.value = CaptureState(CaptureStatus.RECORDING, output)
        } catch (failure: Exception) {
            runCatching { backend.release() }
            mutableState.value = CaptureState(CaptureStatus.FAILED, output, error = failure.message)
            throw failure
        }
    }

    @Synchronized
    fun pause() {
        check(mutableState.value.status == CaptureStatus.RECORDING) { "Capture is not recording" }
        backend.pause()
        mutableState.value = mutableState.value.copy(status = CaptureStatus.PAUSED)
    }

    @Synchronized
    fun resume() {
        check(mutableState.value.status == CaptureStatus.PAUSED) { "Capture is not paused" }
        backend.resume()
        mutableState.value = mutableState.value.copy(status = CaptureStatus.RECORDING)
    }

    @Synchronized
    fun stop(): File? {
        val current = mutableState.value
        if (current.status !in setOf(CaptureStatus.RECORDING, CaptureStatus.PAUSED)) {
            return current.output
        }
        return try {
            val elapsed = backend.stop()
            backend.release()
            mutableState.value = current.copy(status = CaptureStatus.STOPPED, elapsedMs = elapsed)
            current.output
        } catch (failure: Exception) {
            runCatching { backend.release() }
            mutableState.value = current.copy(status = CaptureStatus.FAILED, error = failure.message)
            throw failure
        }
    }

    /** Snapshot accessor for callers that do not collect StateFlow. */
    fun getCurrentState(): CaptureState = mutableState.value

    /** Run blocking backend transitions away from the main/UI thread. */
    suspend fun startAsync(name: String = "recording-${System.currentTimeMillis()}.wav") =
        withContext(Dispatchers.IO) { start(name) }
    suspend fun pauseAsync() = withContext(Dispatchers.IO) { pause() }
    suspend fun resumeAsync() = withContext(Dispatchers.IO) { resume() }
    suspend fun stopAsync(): File? = withContext(Dispatchers.IO) { stop() }

}
