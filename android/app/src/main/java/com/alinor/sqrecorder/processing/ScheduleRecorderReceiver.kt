package com.alinor.sqrecorder.processing
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.alinor.sqrecorder.CaptureForegroundService
class ScheduleRecorderReceiver:BroadcastReceiver(){
 override fun onReceive(context:Context,intent:Intent?){if(intent?.action!=ScheduleRecorder.ACTION_START)return
  ContextCompat.startForegroundService(context,Intent(context,CaptureForegroundService::class.java).setAction(CaptureForegroundService.ACTION_START))
 }
}