package com.alinor.sqrecorder.asr

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale

data class TranscriptSegment(val text: String, val startMs: Long, val endMs: Long, val confidence: Float? = null)
sealed interface TranscriptionState {
    data object Idle : TranscriptionState
    data object Listening : TranscriptionState
    data class Complete(val segments: List<TranscriptSegment>) : TranscriptionState
    data class Error(val code: Int, val detail: String) : TranscriptionState
}

/** Android platform speech recognition bridge for live recognition; not an offline file decoder. */
class TranscriptionEngine(context: Context, private val locale: Locale = Locale.getDefault()) {
    private val recognizer = if (SpeechRecognizer.isRecognitionAvailable(context))
        SpeechRecognizer.createSpeechRecognizer(context.applicationContext) else null
    private val mutable = MutableStateFlow<TranscriptionState>(TranscriptionState.Idle)
    val state: StateFlow<TranscriptionState> = mutable

    fun start() {
        val sr = recognizer ?: run {
            mutable.value = TranscriptionState.Error(-1, "No Android speech service is installed")
            return
        }
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, locale.toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
        }
        sr.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { mutable.value = TranscriptionState.Listening }
            override fun onResults(results: Bundle?) {
                val text = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                val confidence = results?.getFloatArray(SpeechRecognizer.CONFIDENCE_SCORES)?.firstOrNull()
                mutable.value = TranscriptionState.Complete(
                    if (text.isBlank()) emptyList() else listOf(TranscriptSegment(text, 0L, 0L, confidence))
                )
            }
            override fun onError(error: Int) { mutable.value = TranscriptionState.Error(error, "Speech recognition error code " + error) }
            override fun onBeginningOfSpeech() = Unit
            override fun onRmsChanged(rmsdB: Float) = Unit
            override fun onBufferReceived(buffer: ByteArray?) = Unit
            override fun onEndOfSpeech() = Unit
            override fun onPartialResults(partialResults: Bundle?) = Unit
            override fun onEvent(eventType: Int, params: Bundle?) = Unit
        })
        mutable.value = TranscriptionState.Listening
        sr.startListening(intent)
    }

    fun stop() { recognizer?.stopListening() }
    fun cancel() { recognizer?.cancel(); mutable.value = TranscriptionState.Idle }
    fun close() { recognizer?.destroy() }
}
