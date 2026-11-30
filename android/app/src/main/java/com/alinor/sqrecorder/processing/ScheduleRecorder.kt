package com.alinor.sqrecorder.processing
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
/** AlarmManager schedule. Return true for exact, false when OS requires inexact fallback. */
class ScheduleRecorder(context:Context){
 private val app=context.applicationContext;private val alarm=app.getSystemService(AlarmManager::class.java)
 fun schedule(atMillis:Long,requestCode:Int=REQUEST_CODE):Boolean{
  require(atMillis>System.currentTimeMillis());val pi=pending(requestCode)
  if(Build.VERSION.SDK_INT>=31&&alarm.canScheduleExactAlarms()){alarm.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,atMillis,pi);return true}
  alarm.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,atMillis,pi);return false
 }
 fun cancel(requestCode:Int=REQUEST_CODE)=alarm.cancel(pending(requestCode))
 private fun pending(code:Int)=PendingIntent.getBroadcast(app,code,Intent(app,ScheduleRecorderReceiver::class.java).setAction(ACTION_START),PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
 companion object{const val ACTION_START="com.alinor.sqrecorder.action.SCHEDULED_START";const val REQUEST_CODE=5402}
}