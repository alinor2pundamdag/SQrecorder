package com.alinor.sqrecorder

import android.app.Application
import com.google.android.material.color.DynamicColors
import android.os.StrictMode
import android.util.Log

/** Debug-only diagnostics; release builds retain platform-default policies. */
class SQRecorderApp : Application() {
    override fun onCreate() {
        super.onCreate()
        DynamicColors.applyToActivitiesIfAvailable(this)
        if (!BuildConfig.DEBUG) return

        StrictMode.setThreadPolicy(
            StrictMode.ThreadPolicy.Builder()
                .detectAll()
                .detectDiskReads()
                .detectDiskWrites()
                .detectNetwork()
                .penaltyLog()
                .build(),
        )
        StrictMode.setVmPolicy(
            StrictMode.VmPolicy.Builder()
                .detectLeakedSqlLiteObjects()
                .detectLeakedClosableObjects()
                .detectActivityLeaks()
                .penaltyLog()
                .build(),
        )
        Log.d(TAG, "StrictMode diagnostics enabled for debug")
    }

    private companion object {
        const val TAG = "SQRecorderStrictMode"
    }
}
