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

/** PCM callbacks must provide an owned, immutable PCM16 byte copy and must not block capture. */
fun interface CapturePcmListener { fun onPcmChunk(pcm16LittleEndian: ByteArray) }

interface CaptureBackend {
    fun start(output: File)
    fun pause()
    fun resume()
    fun stop(): Long
    fun release()
    /** Optional PCM tap; backends that do not expose PCM remain source-compatible. */
    fun setPcmListener(listener: CapturePcmListener?) = Unit
}

/** Optional, fail-isolated consumer for live ASR/VAD. Implementations should enqueue, not infer on the audio thread. */
interface RecordingAiPipeline {
    fun onCaptureStarted(output: File)
    fun onPcmChunk(pcm16LittleEndian: ByteArray)
    fun onCaptureStopped()
}

/** Owns capture lifecycle and exposes immutable state to UI observers. */
class RecordingController(
    private val backend: CaptureBackend,
    private val directory: File,
    private val aiPipeline: RecordingAiPipeline? = null,
) {
    private val mutableState = MutableStateFlow(CaptureState())
    val state: StateFlow<CaptureState> = mutableState
    @Volatile private var aiEnabled = false

    @Synchronized
    fun start(name: String = "recording-${System.currentTimeMillis()}.wav") {
        check(mutableState.value.status in setOf(CaptureStatus.IDLE, CaptureStatus.STOPPED, CaptureStatus.FAILED)) {
            "Capture is already active"
        }
        require(name.isNotBlank() && File(name).name == name && name != "." && name != "..") {
            "Recording name must be a plain file name"
        }
        require(directory.exists() || directory.mkdirs()) { "Cannot create recording directory" }
        val output = File(directory.canonicalFile, name)
        try {
            aiEnabled = aiPipeline != null
            aiPipeline?.let { pipeline -> runCatching { pipeline.onCaptureStarted(output) } }
            backend.setPcmListener(CapturePcmListener { chunk ->
                if (aiEnabled) runCatching { aiPipeline?.onPcmChunk(chunk.copyOf()) }
            })
            backend.start(output)
            mutableState.value = CaptureState(CaptureStatus.RECORDING, output)
        } catch (failure: Exception) {
            aiEnabled = false
            backend.setPcmListener(null)
            runCatching { aiPipeline?.onCaptureStopped() }
            runCatching { backend.release() }
            mutableState.value = CaptureState(CaptureStatus.FAILED, output, error = failure.message)
            throw failure
        }
    }

    @Synchronized
    fun pause() {
        check(mutableState.value.status == CaptureStatus.RECORDING) { "Capture is not recording" }
        aiEnabled = false
        backend.pause()
        mutableState.value = mutableState.value.copy(status = CaptureStatus.PAUSED)
    }

    @Synchronized
    fun resume() {
        check(mutableState.value.status == CaptureStatus.PAUSED) { "Capture is not paused" }
        backend.resume()
        aiEnabled = aiPipeline != null
        mutableState.value = mutableState.value.copy(status = CaptureStatus.RECORDING)
    }

    @Synchronized
    fun stop(): File? {
        val current = mutableState.value
        if (current.status !in setOf(CaptureStatus.RECORDING, CaptureStatus.PAUSED)) return current.output
        aiEnabled = false
        backend.setPcmListener(null)
        return try {
            val elapsed = backend.stop()
            backend.release()
            runCatching { aiPipeline?.onCaptureStopped() }
            mutableState.value = current.copy(status = CaptureStatus.STOPPED, elapsedMs = elapsed)
            current.output
        } catch (failure: Exception) {
            runCatching { backend.release() }
            runCatching { aiPipeline?.onCaptureStopped() }
            mutableState.value = current.copy(status = CaptureStatus.FAILED, error = failure.message)
            throw failure
        }
    }

    fun getCurrentState(): CaptureState = mutableState.value
    suspend fun startAsync(name: String = "recording-${System.currentTimeMillis()}.wav") =
        withContext(Dispatchers.IO) { start(name) }
    suspend fun pauseAsync() = withContext(Dispatchers.IO) { pause() }
    suspend fun resumeAsync() = withContext(Dispatchers.IO) { resume() }
    suspend fun stopAsync(): File? = withContext(Dispatchers.IO) { stop() }
}
