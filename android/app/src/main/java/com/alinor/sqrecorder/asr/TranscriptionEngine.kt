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
data class TranscriptSegment(val text:String,val startMs:Long,val endMs:Long,val confidence:Float?=null)
sealed interface TranscriptionState { data object Idle:TranscriptionState; data object Listening:TranscriptionState; data class Complete(val segments:List<TranscriptSegment>):TranscriptionState; data class Error(val code:Int,val detail:String):TranscriptionState }
class TranscriptionEngine(context:Context,private val locale:Locale=Locale.getDefault()) {
 private val recognizer=if(SpeechRecognizer.isRecognitionAvailable(context)) SpeechRecognizer.createSpeechRecognizer(context.applicationContext) else null
 private val mutable=MutableStateFlow<TranscriptionState>(TranscriptionState.Idle);val state:StateFlow<TranscriptionState> = mutable
 fun start(){val sr=recognizer?:run{mutable.value=TranscriptionState.Error(-1,"Speech recognition unavailable");return}
 val intent=Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply{putExtra(RecognizerIntent.EXTRA_LANGUAGE,locale.toLanguageTag());putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS,true);putExtra(RecognizerIntent.EXTRA_MAX_RESULTS,1)}
 sr.setRecognitionListener(object:RecognitionListener{override fun onReadyForSpeech(p:Bundle?){mutable.value=TranscriptionState.Listening};override fun onResults(b:Bundle?){val text=b?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty();mutable.value=TranscriptionState.Complete(if(text.isBlank())emptyList()else listOf(TranscriptSegment(text,0,0,b?.getFloatArray(SpeechRecognizer.CONFIDENCE_SCORES)?.firstOrNull())))};override fun onError(code:Int){mutable.value=TranscriptionState.Error(code,"Speech recognizer error $code")};override fun onBeginningOfSpeech(){};override fun onRmsChanged(v:Float){};override fun onBufferReceived(b:ByteArray?){};override fun onEndOfSpeech(){};override fun onPartialResults(b:Bundle?){};override fun onEvent(t:Int,b:Bundle?){}})
 mutable.value=TranscriptionState.Listening;sr.startListening(intent)}
 fun stop(){recognizer?.stopListening()};fun cancel(){recognizer?.cancel();mutable.value=TranscriptionState.Idle};fun close(){recognizer?.destroy()}
}