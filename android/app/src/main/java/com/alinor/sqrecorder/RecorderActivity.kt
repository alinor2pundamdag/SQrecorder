package com.alinor.sqrecorder
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import com.alinor.sqrecorder.ui.library.LibraryActivity
import com.alinor.sqrecorder.ui.settings.SettingsActivity

public class RecorderActivity:Activity(){
 private lateinit var status:TextView
 override fun onCreate(savedInstanceState:Bundle?){
  super.onCreate(savedInstanceState)
  status=TextView(this).apply{text="SQRecorder • Offline encrypted audio capture\nSQVE v2 · WAV payload · 48 kHz mono PCM";textSize=18f;contentDescription="Recorder status and capture format";setPadding(32,32,32,24)}
  val start=Button(this).apply{text="Start recording";setOnClickListener{requestCapturePermissionAndStart()}}
  val stop=Button(this).apply{text="Stop and finalize";setOnClickListener{startService(Intent(this@RecorderActivity,CaptureForegroundService::class.java).setAction(CaptureForegroundService.ACTION_STOP));status.text="Stop requested · finalizing encrypted SQVE"}}
  val library=Button(this).apply{text="Library";setOnClickListener{startActivity(Intent(this@RecorderActivity,LibraryActivity::class.java))}}
  val settings=Button(this).apply{text="Settings";setOnClickListener{startActivity(Intent(this@RecorderActivity,SettingsActivity::class.java))}}
  setContentView(LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(24,24,24,24);addView(status);addView(start);addView(stop);addView(library);addView(settings)})
 }
 private fun requestCapturePermissionAndStart(){if(checkSelfPermission(Manifest.permission.RECORD_AUDIO)!=PackageManager.PERMISSION_GRANTED){requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO),REQUEST_MIC);return};startCapture()}
 private fun startCapture(){if(Build.VERSION.SDK_INT<Build.VERSION_CODES.M){status.text="Encrypted capture requires Android 6/API 23 or newer. Plaintext fallback is disabled.";return}
  val i=Intent(this,CaptureForegroundService::class.java).setAction(CaptureForegroundService.ACTION_START)
  try{if(Build.VERSION.SDK_INT>=Build.VERSION_CODES.O)startForegroundService(i)else startService(i);status.text="Recording · foreground notification active"}catch(_:SecurityException){status.text="Capture blocked by permission/foreground-service policy"}}
 override fun onRequestPermissionsResult(r:Int,p:Array<out String>,g:IntArray){super.onRequestPermissionsResult(r,p,g);if(r==REQUEST_MIC&&g.firstOrNull()==PackageManager.PERMISSION_GRANTED)startCapture()else if(r==REQUEST_MIC)status.text="Microphone permission denied · not recording"}
 private companion object{const val REQUEST_MIC=410}
}