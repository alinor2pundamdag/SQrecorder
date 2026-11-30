package com.alinor.sqrecorder.notification
import android.app.Notification
import android.app.NotificationChannel
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
/** Central notification channel and foreground capture notification factory. */
object NotificationManager{
 const val CHANNEL_ID="sqrec_capture"
 const val NOTIFICATION_ID=6101
 fun createCaptureChannel(context:Context){
  if(Build.VERSION.SDK_INT>=26){val manager=context.getSystemService(android.app.NotificationManager::class.java)
   manager.createNotificationChannel(NotificationChannel(CHANNEL_ID,"SQRecorder capture",android.app.NotificationManager.IMPORTANCE_LOW).apply{description="Persistent notice while microphone capture is active"})}
 }
 fun buildCaptureNotification(context:Context,stopIntent:Intent):Notification{
  val pending=PendingIntent.getService(context,1,stopIntent,PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
  val builder=if(Build.VERSION.SDK_INT>=26)Notification.Builder(context,CHANNEL_ID)else Notification.Builder(context)
  return builder.setSmallIcon(android.R.drawable.ic_btn_speak_now).setContentTitle("SQRecorder is recording")
   .setContentText("Microphone active · tap Stop to finalize").setOngoing(true)
   .addAction(android.R.drawable.ic_media_pause,"Stop",pending).build()
 }
}