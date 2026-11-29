package com.alinor.sqrecorder.audio

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File

enum class CaptureStatus { IDLE, RECORDING, PAUSED, STOPPED, FAILED }
data class CaptureState(val status: CaptureStatus = CaptureStatus.IDLE, val output: File? = null, val elapsedMs: Long = 0, val error: String? = null)
interface CaptureBackend { fun start(output: File); fun pause(); fun resume(); fun stop(): Long; fun release() }
class RecordingController(private val backend: CaptureBackend, private val directory: File) {
 private val mutable = MutableStateFlow(CaptureState())
 val state: StateFlow<CaptureState> = mutable
 @Synchronized fun start(name: String = "recording-${System.currentTimeMillis()}.m4a") {
  check(mutable.value.status == CaptureStatus.IDLE || mutable.value.status == CaptureStatus.STOPPED || mutable.value.status == CaptureStatus.FAILED) { "Capture already active" }
  require(directory.exists() || directory.mkdirs()) { "Cannot create recording directory" }
  val file = File(directory, name); require(file.parentFile == directory.canonicalFile || file.parentFile?.canonicalFile == directory.canonicalFile)
  try { backend.start(file); mutable.value = CaptureState(CaptureStatus.RECORDING, file) } catch (t: Throwable) { mutable.value = CaptureState(CaptureStatus.FAILED, file, error=t.message); throw t }
 }
 @Synchronized fun pause() { check(mutable.value.status == CaptureStatus.RECORDING); backend.pause(); mutable.value=mutable.value.copy(status=CaptureStatus.PAUSED) }
 @Synchronized fun resume() { check(mutable.value.status == CaptureStatus.PAUSED); backend.resume(); mutable.value=mutable.value.copy(status=CaptureStatus.RECORDING) }
 @Synchronized fun stop(): File? { val old=mutable.value; if(old.status !in setOf(CaptureStatus.RECORDING,CaptureStatus.PAUSED)) return old.output
  return try { val duration=backend.stop(); backend.release(); mutable.value=old.copy(status=CaptureStatus.STOPPED,elapsedMs=duration); old.output } catch(t:Throwable) { mutable.value=old.copy(status=CaptureStatus.FAILED,error=t.message); throw t }
 }
}