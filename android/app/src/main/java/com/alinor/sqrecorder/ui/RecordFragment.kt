package com.alinor.sqrecorder.ui

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.alinor.sqrecorder.domain.RecordingController
import com.alinor.sqrecorder.domain.RecordingControllerEvent
import com.alinor.sqrecorder.domain.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Host Activity supplies the permission-gated controller instance. */
public interface RecordingControllerHost {
    public val recordingController: RecordingController
}

public class RecordViewModel(private val controller: RecordingController) : ViewModel() {
    private val _state = MutableStateFlow(controller.getCurrentState())
    public val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            controller.state.collect { current -> _state.value = current }
        }
        viewModelScope.launch {
            controller.events.collect { event ->
                when (event) {
                    is RecordingControllerEvent.StateChanged -> _state.value = event.current
                    is RecordingControllerEvent.CommandRejected -> _state.value = event.state
                    is RecordingControllerEvent.AdapterFailure -> _state.value = event.state
                }
            }
        }
    }

    public fun start() = viewModelScope.launch { controller.start() }
    public fun pause() = viewModelScope.launch { controller.pause() }
    public fun resume() = viewModelScope.launch { controller.resume() }
    public fun stop() = viewModelScope.launch { controller.stop() }
}

public class RecordFragment : Fragment() {
    private lateinit var model: RecordViewModel

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        parent: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val host = requireActivity() as? RecordingControllerHost
            ?: error("Activity must implement RecordingControllerHost")
        model = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                RecordViewModel(host.recordingController) as T
        })[RecordViewModel::class.java]

        val context = requireContext()
        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 24, 24, 24)
        }
        val stateText = TextView(context).apply {
            textSize = 22f
            text = "IDLE"
        }
        val waveform = WaveformView(context) // no synthetic signal is presented as recorded audio
        root.addView(stateText, LinearLayout.LayoutParams(-1, -2))
        root.addView(waveform, LinearLayout.LayoutParams(-1, 180))

        fun addButton(label: String, action: () -> Unit) {
            root.addView(Button(context).apply {
                text = label
                setOnClickListener { action() }
            }, LinearLayout.LayoutParams(-1, -2))
        }
        addButton("Start") { model.start() }
        addButton("Pause") { model.pause() }
        addButton("Resume") { model.resume() }
        addButton("Stop") { model.stop() }

        viewLifecycleOwner.lifecycleScope.launch {
            model.state.collect { current: RecordingState ->
                stateText.text = "${current.lifecycle} · ${current.integrity}" +
                    (current.errorCode?.let { " · $it" } ?: "")
            }
        }
        return root
    }
}
