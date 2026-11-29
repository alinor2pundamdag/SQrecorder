package com.alinor.sqrecorder.capability

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.os.Environment
import java.io.File

/** Android implementation. Context must be application-scoped to avoid Activity leaks. */
public class AndroidCapabilityProbe(context: Context) : CapabilityProbe {
    private val appContext: Context = context.applicationContext

    override fun probe(): DeviceCapabilities {
        val hasPermission = appContext.checkSelfPermission(Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        val hasHardware = appContext.packageManager.hasSystemFeature(
            PackageManager.FEATURE_MICROPHONE,
        )
        val hasMicrophone = hasPermission && hasHardware

        val storageDir: File? = appContext.getExternalFilesDir(null) ?: appContext.filesDir
        val hasStorage = Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED &&
            storageDir?.let { it.exists() || it.mkdirs() } == true && storageDir.canWrite()

        val rates = listOf(192000, 96000, 48000, 44100, 32000, 22050, 16000, 8000)
        val maxRate = if (hasMicrophone) rates.firstOrNull { rate ->
            AudioRecord.getMinBufferSize(
                rate,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
            ) > 0
        } ?: 0 else 0

        return DeviceCapabilities(
            hasMicrophone = hasMicrophone,
            hasStorage = hasStorage,
            maxSampleRate = maxRate,
            supportedFormats = if (hasMicrophone) setOf("PCM_16BIT_MONO", "WAV_PCM16") else emptySet(),
        )
    }
}
