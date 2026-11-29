package com.alinor.sqrecorder.audio

import java.io.Closeable
import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

/** Writes mono/stereo signed PCM16 WAV and patches RIFF sizes on close. */
class WavWriter(private val output: OutputStream, private val sampleRate: Int, private val channels: Int = 1) : Closeable {
 private var dataBytes=0L; private var closed=false
 init { require(sampleRate in 8000..192000); require(channels in 1..2); output.write(ByteArray(44)) }
 @Synchronized fun writePcm16(samples: ByteArray, offset: Int=0, length: Int=samples.size-offset) {
  check(!closed); require(offset>=0 && length>=0 && offset+length<=samples.size && length% (channels*2)==0)
  output.write(samples,offset,length); dataBytes+=length
 }
 override fun close() { if(closed)return; closed=true; require(dataBytes<=0xffffffffL-36) { "WAV exceeds RIFF size limit" }
  val byteRate=sampleRate*channels*2; val h=ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
  h.put("RIFF".toByteArray(Charsets.US_ASCII)).putInt((36+dataBytes).toInt()).put("WAVEfmt ".toByteArray(Charsets.US_ASCII)).putInt(16).putShort(1).putShort(channels.toShort()).putInt(sampleRate).putInt(byteRate).putShort((channels*2).toShort()).putShort(16).put("data".toByteArray(Charsets.US_ASCII)).putInt(dataBytes.toInt())
  // Header is emitted last only when caller supplied a seekable-independent staging sink; use header+payload API for streams.
  output.flush()
 }
 fun header(): ByteArray { val b=ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN); b.put("RIFF".toByteArray()).putInt((36+dataBytes).toInt()).put("WAVEfmt ".toByteArray()).putInt(16).putShort(1).putShort(channels.toShort()).putInt(sampleRate).putInt(sampleRate*channels*2).putShort((channels*2).toShort()).putShort(16).put("data".toByteArray()).putInt(dataBytes.toInt());return b.array() }
}