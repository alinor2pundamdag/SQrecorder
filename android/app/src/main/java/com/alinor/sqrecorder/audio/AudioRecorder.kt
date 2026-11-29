package com.alinor.sqrecorder.audio

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import java.io.File

class AudioRecorder(context: Context) : CaptureBackend {
 private val app = context.applicationContext
 private var recorder: MediaRecorder? = null
 private var startedAt = 0L
 override fun start(output: File) {
  check(recorder == null) { "Recorder already initialized" }
  val r = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(app) else @Suppress("DEPRECATION") MediaRecorder()
  try { r.setAudioSource(MediaRecorder.AudioSource.MIC); r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4); r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC); r.setAudioEncodingBitRate(128000); r.setAudioSamplingRate(48000); r.setOutputFile(output.absolutePath); r.prepare(); r.start(); recorder=r; startedAt=System.currentTimeMillis() }
  catch(t:Throwable) { runCatching { r.reset() }; runCatching { r.release() }; output.delete(); throw t }
 }
 override fun pause() { check(Build.VERSION.SDK_INT >= 24) { "Pause requires Android 7.0+" }; (recorder ?: error("Not recording")).pause() }
 override fun resume() { check(Build.VERSION.SDK_INT >= 24); (recorder ?: error("Not recording")).resume() }
 override fun stop(): Long { val r=recorder ?: error("Not recording"); try { r.stop() } catch(t:RuntimeException) { throw IllegalStateException("Capture produced no valid audio; partial file retained for diagnosis",t) }; return System.currentTimeMillis()-startedAt }
 override fun release() { recorder?.run { runCatching { reset() }; release() }; recorder=null }
}