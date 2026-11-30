package com.alinor.sqrecorder.ui.record

import com.alinor.sqrecorder.R

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.Lifecycle
import kotlinx.coroutines.launch

class RecordFragment : Fragment() {
    private lateinit var model: RecordViewModel
    private lateinit var statusText: TextView
    private lateinit var errorText: TextView
    private lateinit var recordingsText: TextView
    private lateinit var startButton: Button
    private lateinit var pauseButton: Button
    private lateinit var resumeButton: Button
    private lateinit var stopButton: Button

    private val microphonePermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) model.startRecording()
        else errorText.text = "Microphone permission denied. Recording has not started."
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View = inflater.inflate(R.layout.fragment_record, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        model = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                RecordViewModel(requireContext().applicationContext) as T
        })[RecordViewModel::class.java]

        statusText = view.findViewById(R.id.record_status)
        errorText = view.findViewById(R.id.record_error)
        recordingsText = view.findViewById(R.id.recordings_list)
        startButton = view.findViewById(R.id.record_start)
        pauseButton = view.findViewById(R.id.record_pause)
        resumeButton = view.findViewById(R.id.record_resume)
        stopButton = view.findViewById(R.id.record_stop)

        startButton.setOnClickListener {
            if (ContextCompat.checkSelfPermission(
                    requireContext(), Manifest.permission.RECORD_AUDIO,
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                model.startRecording()
            } else {
                microphonePermission.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
        pauseButton.setOnClickListener { model.pauseRecording() }
        resumeButton.setOnClickListener { model.resumeRecording() }
        stopButton.setOnClickListener { model.stopRecording() }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                model.state.collect { state ->
                    statusText.text = "Recorder: ${state.capture.status}" +
                        if (state.capture.elapsedMs > 0L) {
                            " · ${state.capture.elapsedMs / 1000}s"
                        } else ""
                    errorText.text = state.error.orEmpty()
                    startButton.isEnabled = !state.busy &&
                        state.capture.status in setOf(
                            com.alinor.sqrecorder.audio.CaptureStatus.IDLE,
                            com.alinor.sqrecorder.audio.CaptureStatus.STOPPED,
                            com.alinor.sqrecorder.audio.CaptureStatus.FAILED,
                        )
                    pauseButton.isEnabled = !state.busy &&
                        state.capture.status == com.alinor.sqrecorder.audio.CaptureStatus.RECORDING
                    resumeButton.isEnabled = !state.busy &&
                        state.capture.status == com.alinor.sqrecorder.audio.CaptureStatus.PAUSED
                    stopButton.isEnabled = !state.busy &&
                        state.capture.status in setOf(
                            com.alinor.sqrecorder.audio.CaptureStatus.RECORDING,
                            com.alinor.sqrecorder.audio.CaptureStatus.PAUSED,
                        )
                    recordingsText.text = if (state.recordings.isEmpty()) {
                        "No saved recordings yet"
                    } else {
                        state.recordings.joinToString(separator = "\n") {
                            "${it.title} · ${it.durationMs / 1000}s · ${it.sizeBytes / 1024} KB"
                        }
                    }
                }
            }
        }
    }
}
