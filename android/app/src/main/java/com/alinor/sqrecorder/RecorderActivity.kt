package com.alinor.sqrecorder

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.alinor.sqrecorder.ui.library.LibraryActivity
import com.alinor.sqrecorder.ui.settings.SettingsActivity

public class RecorderActivity : Activity() {
 private lateinit var status: TextView
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  WindowCompat.setDecorFitsSystemWindows(window, false)
  status = TextView(this).apply {
   text = "SQRecorder • Offline encrypted audio capture\nSQVE v2 · WAV payload · 48 kHz mono PCM"
   textSize = 18f
   contentDescription = "Recorder status and capture format"
   setPadding(32, 32, 32, 24)
  }
  fun accessibleButton(label: String, action: () -> Unit) = Button(this).apply {
   text = label
   minimumHeight = (48 * resources.displayMetrics.density).toInt()
   setOnClickListener { action() }
  }
  val start = accessibleButton("Start recording") { requestCapturePermissionAndStart() }
  val stop = accessibleButton("Stop and finalize") {
   startService(Intent(this@RecorderActivity, CaptureForegroundService::class.java).setAction(CaptureForegroundService.ACTION_STOP))
   status.text = "Stop requested · finalizing encrypted SQVE"
  }
  val library = accessibleButton("Library") { startActivity(Intent(this@RecorderActivity, LibraryActivity::class.java)) }
  val settings = accessibleButton("Settings") { startActivity(Intent(this@RecorderActivity, SettingsActivity::class.java)) }
  val root = LinearLayout(this).apply {
   orientation = LinearLayout.VERTICAL
   setPadding(24, 24, 24, 24)
   addView(status); addView(start); addView(stop); addView(library); addView(settings)
  }
  ViewCompat.setOnApplyWindowInsetsListener(root) { view: View, insets: WindowInsetsCompat ->
   val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
   view.setPadding(
    (24 * resources.displayMetrics.density).toInt() + bars.left,
    (24 * resources.displayMetrics.density).toInt() + bars.top,
    (24 * resources.displayMetrics.density).toInt() + bars.right,
    (24 * resources.displayMetrics.density).toInt() + bars.bottom,
   )
   insets
  }
  setContentView(root)
 }
 private fun requestCapturePermissionAndStart() {
  if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
   requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), REQUEST_MIC); return
  }
  startCapture()
 }
 private fun startCapture() {
  if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
   status.text = "Encrypted capture requires Android 6/API 23 or newer. Plaintext fallback is disabled."; return
  }
  val intent = Intent(this, CaptureForegroundService::class.java).setAction(CaptureForegroundService.ACTION_START)
  try {
   if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(intent) else startService(intent)
   status.text = "Recording · foreground notification active"
  } catch (_: SecurityException) { status.text = "Capture blocked by permission/foreground-service policy" }
 }
 override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
  super.onRequestPermissionsResult(requestCode, permissions, grantResults)
  if (requestCode == REQUEST_MIC && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) startCapture()
  else if (requestCode == REQUEST_MIC) status.text = "Microphone permission denied · not recording"
 }
 private companion object { const val REQUEST_MIC = 410 }
}
