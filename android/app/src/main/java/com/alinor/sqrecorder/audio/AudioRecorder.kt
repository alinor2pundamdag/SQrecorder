package com.alinor.sqrecorder.audio

import android.media.AudioRecord
import android.media.MediaRecorder
import android.media.AudioFormat
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

/** Captures microphone PCM16 mono and writes a finalized WAV through the bounded-memory WavWriter. */
class AudioRecorder(
    private val sampleRate: Int = 48_000,
) : CaptureBackend {
    private val monitor = Object()
    @Volatile private var recording = false
    @Volatile private var paused = false
    private var audioRecord: AudioRecord? = null
    private var writer: WavWriter? = null
    private var worker: Thread? = null
    private var startedAt = 0L
    @Volatile private var workerFailure: Throwable? = null

    init {
        require(sampleRate in 8_000..192_000) { "Unsupported PCM sample rate" }
    }

    override fun start(output: File) {
        check(audioRecord == null) { "Recorder is already initialized" }
        require(!output.exists()) { "Refusing to overwrite an existing recording" }
        val parent = output.absoluteFile.parentFile
            ?: throw IOException("Recording destination has no parent directory")
        require(parent.exists() || parent.mkdirs()) { "Cannot create recording directory" }

        val minimum = AudioRecord.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
        )
        require(minimum > 0) { "AudioRecord does not support the selected PCM format ($minimum)" }
        val bufferSize = ((minimum * 2 + 1) / 2) * 2
        val recorder = AudioRecord(
            MediaRecorder.AudioSource.MIC,
            sampleRate,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            bufferSize,
        )
        if (recorder.state != AudioRecord.STATE_INITIALIZED) {
            recorder.release()
            throw IOException("AudioRecord initialization failed")
        }

        try {
            val stream = FileOutputStream(output, false)
            val wav = WavWriter(stream, sampleRate, channels = 1)
            recorder.startRecording()
            check(recorder.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                "AudioRecord failed to enter recording state"
            }
            audioRecord = recorder
            writer = wav
            recording = true
            paused = false
            workerFailure = null
            startedAt = System.currentTimeMillis()
            worker = Thread({ captureLoop(recorder, wav, bufferSize) }, "SQRecorder-AudioRecord").apply {
                isDaemon = true
                start()
            }
        } catch (failure: Exception) {
            runCatching { recorder.stop() }
            recorder.release()
            output.delete()
            throw failure
        }
    }

    private fun captureLoop(recorder: AudioRecord, wav: WavWriter, bufferSize: Int) {
        val pcm = ByteArray(bufferSize)
        try {
            while (recording) {
                synchronized(monitor) {
                    while (paused && recording) monitor.wait()
                }
                if (!recording) break
                val count = recorder.read(pcm, 0, pcm.size, AudioRecord.READ_BLOCKING)
                when {
                    count > 0 -> wav.writePcm16(pcm, length = count - count % 2)
                    count == AudioRecord.ERROR_DEAD_OBJECT ->
                        throw IOException("AudioRecord device was disconnected")
                    count == AudioRecord.ERROR_INVALID_OPERATION ->
                        throw IOException("AudioRecord read in an invalid state")
                    count == AudioRecord.ERROR_BAD_VALUE ->
                        throw IOException("AudioRecord rejected the PCM buffer")
                    count < 0 -> throw IOException("AudioRecord read failed: $count")
                }
            }
        } catch (failure: Throwable) {
            workerFailure = failure
            recording = false
            synchronized(monitor) { monitor.notifyAll() }
        } finally {
            pcm.fill(0)
        }
    }

    override fun pause() {
        check(recording && !paused) { "Recorder is not actively recording" }
        paused = true
    }

    override fun resume() {
        check(recording && paused) { "Recorder is not paused" }
        paused = false
        synchronized(monitor) { monitor.notifyAll() }
    }

    override fun stop(): Long {
        val recorder = audioRecord ?: throw IllegalStateException("Recorder is not initialized")
        recording = false
        paused = false
        synchronized(monitor) { monitor.notifyAll() }
        runCatching { recorder.stop() }
        worker?.join()
        val elapsed = (System.currentTimeMillis() - startedAt).coerceAtLeast(0L)
        writer?.close()
        writer = null
        val failure = workerFailure
        if (failure != null) throw IOException("PCM capture failed", failure)
        return elapsed
    }

    override fun release() {
        recording = false
        paused = false
        synchronized(monitor) { monitor.notifyAll() }
        audioRecord?.let { recorder ->
            if (recorder.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                runCatching { recorder.stop() }
            }
            worker?.let { runCatching { it.join() } }
            runCatching { writer?.close() }
            writer = null
            runCatching { recorder.release() }
        }
        audioRecord = null
        worker = null
    }
}
