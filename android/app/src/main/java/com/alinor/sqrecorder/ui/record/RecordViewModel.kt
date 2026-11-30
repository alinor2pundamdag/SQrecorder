package com.alinor.sqrecorder.ui.record

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alinor.sqrecorder.audio.AudioRecorder
import com.alinor.sqrecorder.audio.CaptureStatus
import com.alinor.sqrecorder.audio.CaptureState
import com.alinor.sqrecorder.audio.RecordingController
import com.alinor.sqrecorder.data.RecordingEntity
import com.alinor.sqrecorder.data.RecordingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

data class RecordUiState(
    val capture: CaptureState = CaptureState(),
    val recordings: List<RecordingEntity> = emptyList(),
    val busy: Boolean = false,
    val error: String? = null,
)

/** UI-facing lifecycle coordinator for the local PCM/WAV recorder. */
class RecordViewModel(
    context: Context,
    private val repository: RecordingRepository = RecordingRepository(context.applicationContext),
) : ViewModel() {
    private val outputDirectory = File(context.applicationContext.filesDir, "recordings")
    private val controller = RecordingController(AudioRecorder(), outputDirectory)

    private val mutableState = MutableStateFlow(RecordUiState())
    val state: StateFlow<RecordUiState> = mutableState.asStateFlow()

    init {
        viewModelScope.launch {
            controller.state.collect { capture ->
                mutableState.update { it.copy(capture = capture) }
            }
        }
        viewModelScope.launch {
            repository.getRecordings().collect { items ->
                mutableState.update { it.copy(recordings = items) }
            }
        }
    }

    fun startRecording() = executeCaptureAction {
        controller.start()
    }

    fun pauseRecording() = executeCaptureAction {
        controller.pause()
    }

    fun resumeRecording() = executeCaptureAction {
        controller.resume()
    }

    fun stopRecording() {
        viewModelScope.launch {
            mutableState.update { it.copy(busy = true, error = null) }
            try {
                val file = withContext(Dispatchers.IO) { controller.stop() }
                if (file != null && file.isFile) {
                    val capture = controller.state.value
                    repository.saveRecording(
                        RecordingEntity(
                            title = file.nameWithoutExtension,
                            filePath = file.absolutePath,
                            durationMs = capture.elapsedMs,
                            createdAt = file.lastModified().coerceAtLeast(0L),
                            sizeBytes = file.length(),
                        ),
                    )
                }
            } catch (failure: Exception) {
                mutableState.update { it.copy(error = failure.message ?: "Unable to finalize recording") }
            } finally {
                mutableState.update { it.copy(busy = false) }
            }
        }
    }

    private fun executeCaptureAction(action: () -> Unit) {
        viewModelScope.launch {
            mutableState.update { it.copy(busy = true, error = null) }
            try {
                withContext(Dispatchers.IO) { action() }
            } catch (failure: Exception) {
                mutableState.update { it.copy(error = failure.message ?: "Recording action failed") }
            } finally {
                mutableState.update { it.copy(busy = false) }
            }
        }
    }

    override fun onCleared() {
        val status = controller.state.value.status
        if (status == CaptureStatus.RECORDING || status == CaptureStatus.PAUSED) {
            // Best-effort finalization if the owning UI scope is permanently removed.
            kotlinx.coroutines.CoroutineScope(Dispatchers.IO).launch {
                runCatching { controller.stop() }
            }
        }
        super.onCleared()
    }
}
