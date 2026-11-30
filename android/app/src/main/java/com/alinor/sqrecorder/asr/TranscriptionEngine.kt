package com.alinor.sqrecorder.asr

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.core.content.ContextCompat
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.Closeable
import java.util.Locale

/** Injectable speech backend; a whisper.cpp JNI adapter can implement this contract without changing UI. */
interface TranscriptionBackend : Closeable {
    fun start(onText: (String) -> Unit, onError: (Throwable) -> Unit)
    fun stop()
}

enum class TranscriptionStatus { IDLE, LISTENING, STOPPED, FAILED }

/**
 * Streaming transcript facade. Permission must be granted by the Activity before start;
 * this class checks RECORD_AUDIO and never requests permission from a non-UI context.
 * Android SpeechRecognizer is a microphone service, not a PCM-file/offline decoder.
 */
class TranscriptionEngine(
    private val backend: TranscriptionBackend,
    private val hasRecordAudioPermission: () -> Boolean = { true },
) : Closeable {
    private val transcript = MutableSharedFlow<String>(replay = 0, extraBufferCapacity = 32)
    private val mutableStatus = MutableStateFlow(TranscriptionStatus.IDLE)
    val status: StateFlow<TranscriptionStatus> = mutableStatus

    fun startListening() {
        if (!hasRecordAudioPermission()) {
            mutableStatus.value = TranscriptionStatus.FAILED
            transcript.tryEmit("ERROR:RECORD_AUDIO permission is not granted")
            throw SecurityException("RECORD_AUDIO permission is required before ASR can start")
        }
        mutableStatus.value = TranscriptionStatus.LISTENING
        try {
            backend.start(
                onText = { text -> if (text.isNotBlank()) transcript.tryEmit(text.trim()) },
                onError = { failure ->
                    mutableStatus.value = TranscriptionStatus.FAILED
                    transcript.tryEmit("ERROR:${failure.message ?: failure.javaClass.simpleName}")
                },
            )
        } catch (failure: Exception) {
            mutableStatus.value = TranscriptionStatus.FAILED
            throw failure
        }
    }

    fun stopListening() {
        backend.stop()
        if (mutableStatus.value == TranscriptionStatus.LISTENING) mutableStatus.value = TranscriptionStatus.STOPPED
    }

    fun getTranscriptionFlow(): Flow<String> = transcript

    override fun close() {
        runCatching { backend.stop() }
        backend.close()
        mutableStatus.value = TranscriptionStatus.IDLE
    }

    companion object {
        /** Construct on the main thread; the native recognizer callbacks are delivered there. */
        fun createNative(context: Context, locale: Locale = Locale.getDefault()): TranscriptionEngine {
            val app = context.applicationContext
            val permission = { ContextCompat.checkSelfPermission(app, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED }
            val recognizer = if (SpeechRecognizer.isRecognitionAvailable(app)) SpeechRecognizer.createSpeechRecognizer(app) else null
            val backend = object : TranscriptionBackend {
                override fun start(onText: (String) -> Unit, onError: (Throwable) -> Unit) {
                    val sr = recognizer ?: throw IllegalStateException("No Android speech recognition service is available")
                    val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE, locale.toLanguageTag())
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                        putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                        putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                        putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
                    }
                    sr.setRecognitionListener(object : RecognitionListener {
                        override fun onResults(results: Bundle?) {
                            results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()?.let(onText)
                        }
                        override fun onPartialResults(results: Bundle?) {
                            results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()?.let(onText)
                        }
                        override fun onError(error: Int) = onError(IllegalStateException("SpeechRecognizer error code $error"))
                        override fun onReadyForSpeech(params: Bundle?) = Unit
                        override fun onBeginningOfSpeech() = Unit
                        override fun onRmsChanged(rmsdB: Float) = Unit
                        override fun onBufferReceived(buffer: ByteArray?) = Unit
                        override fun onEndOfSpeech() = Unit
                        override fun onEvent(eventType: Int, params: Bundle?) = Unit
                    })
                    sr.startListening(intent)
                }
                override fun stop() { recognizer?.stopListening() }
                override fun close() { recognizer?.destroy() }
            }
            return TranscriptionEngine(backend, permission)
        }
    }
}
