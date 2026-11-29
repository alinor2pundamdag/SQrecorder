package com.alinor.sqrecorder.core

/**
 * Platform-neutral WAV writer. The supplied sink must support random-access seek and write.
 * PCM format is signed 16-bit little-endian, interleaved; defaults to mono 44.1 kHz.
 */
public interface RandomAccessBinarySink {
    public fun open(path: String)
    public fun write(bytes: ByteArray, offset: Int = 0, length: Int = bytes.size)
    public fun seek(position: Long)
    public fun position(): Long
    public fun flush()
    public fun close()
}

public class WavWriter(
    private val sink: RandomAccessBinarySink,
    private val sampleRate: Int = 44_100,
    private val channels: Short = 1,
    private val bitsPerSample: Short = 16
) {
    private var opened = false
    private var dataBytes = 0L

    public fun open(filePath: String) {
        require(!opened) { "Writer already open" }
        require(sampleRate > 0 && channels > 0 && bitsPerSample > 0) { "Invalid PCM format" }
        sink.open(filePath)
        sink.write(header(0L))
        dataBytes = 0L
        opened = true
    }

    public fun writeChunk(pcmData: ByteArray) {
        check(opened) { "Writer is not open" }
        require(pcmData.size % (channels * (bitsPerSample / 8)) == 0) { "PCM chunk is not frame-aligned" }
        require(dataBytes + pcmData.size <= 0xFFFF_FFFFL - 36L) { "WAV exceeds RIFF 32-bit size limit" }
        sink.write(pcmData)
        dataBytes += pcmData.size
    }

    public fun close() {
        check(opened) { "Writer is not open" }
        try {
            sink.seek(0L)
            sink.write(header(dataBytes))
            sink.flush()
        } finally {
            sink.close()
            opened = false
        }
    }

    private fun header(size: Long): ByteArray {
        val byteRate = sampleRate.toLong() * channels * bitsPerSample / 8L
        val blockAlign = channels * bitsPerSample / 8
        val h = ByteArray(44)
        fun ascii(at: Int, text: String) { text.encodeToByteArray().copyInto(h, at) }
        fun u16(at: Int, v: Int) { h[at] = v.toByte(); h[at + 1] = (v ushr 8).toByte() }
        fun u32(at: Int, v: Long) { repeat(4) { h[at + it] = (v ushr (8 * it)).toByte() } }
        ascii(0, "RIFF"); u32(4, 36L + size); ascii(8, "WAVE")
        ascii(12, "fmt "); u32(16, 16L); u16(20, 1); u16(22, channels.toInt())
        u32(24, sampleRate.toLong()); u32(28, byteRate); u16(32, blockAlign); u16(34, bitsPerSample.toInt())
        ascii(36, "data"); u32(40, size)
        return h
    }
}
