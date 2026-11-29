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
import com.alinor.sqrecorder.domain.RecordingEvent
import com.alinor.sqrecorder.domain.RecordingState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Host Activity provides the application's properly permission-gated controller instance. */
public interface RecordingControllerHost {
    public val recordingController: RecordingController
}

public class RecordViewModel(private val controller: RecordingController) : ViewModel() {
    private val _state = MutableStateFlow(RecordingState())
    public val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            controller.events.collect { event ->
                when (event) {
                    is RecordingEvent.StateChanged -> _state.value = event.state
                    is RecordingEvent.Failure -> _state.value = _state.value.copy(status = com.alinor.sqrecorder.domain.RecordingStatus.ERROR)
                }
            }
        }
    }

    public fun start() = viewModelScope.launch { controller.start() }
    public fun pause() = viewModelScope.launch { controller.pause() }
    public fun resume() = viewModelScope.launch { controller.resume() }
    public fun stop() = viewModelScope.launch { _state.value = controller.stop() }
}

public class RecordFragment : Fragment() {
    private lateinit var model: RecordViewModel

    override fun onCreateView(inflater: android.view.LayoutInflater, parent: ViewGroup?, savedInstanceState: Bundle?): View {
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
        val duration = TextView(context).apply { textSize = 32f; text = "00:00" }
        val waveform = WaveformView(context) // visual placeholder; no fabricated signal
        root.addView(duration, LinearLayout.LayoutParams(-1, -2))
        root.addView(waveform, LinearLayout.LayoutParams(-1, 180))
        fun button(label: String, action: () -> Unit) = Button(context).apply {
            text = label; setOnClickListener { action() }; root.addView(this, LinearLayout.LayoutParams(-1, -2))
        }
        button("Start") { model.start() }
        button("Pause") { model.pause() }
        button("Resume") { model.resume() }
        button("Stop") { model.stop() }
        viewLifecycleOwner.lifecycleScope.launch {
            model.state.collect { s ->
                duration.text = "%02d:%02d".format(s.duration / 60_000, (s.duration / 1_000) % 60)
            }
        }
        return root
    }
}
