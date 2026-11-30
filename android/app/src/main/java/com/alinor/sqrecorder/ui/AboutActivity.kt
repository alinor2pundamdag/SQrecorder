package com.alinor.sqrecorder.ui
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
/** Small, accessible app-information and attribution screen. */
class AboutActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val version=runCatching{packageManager.getPackageInfo(packageName,0).versionName}.getOrNull()?: "unknown"
  val root=LinearLayout(this).apply{orientation=1;setPadding(24,24,24,24)}
  root.addView(TextView(this).apply{text="SQRecorder";textSize=24f;contentDescription="SQRecorder application"})
  root.addView(TextView(this).apply{text="Version "+version+"\nAudio recording utility\n\nBuilt with Android platform audio APIs and open-source AndroidX components.";textSize=16f})
  setContentView(root)
 }
}