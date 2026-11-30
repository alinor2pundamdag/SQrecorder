package com.alinor.sqrecorder.audio
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
/** Disk-staged PCM16 writer; emits finalized RIFF header then data, with bounded memory. */
class WavWriter(private val output:OutputStream,private val sampleRate:Int,private val channels:Int=1, private val targetFile:File?=null):Closeable{
 private val stage=File.createTempFile("sqrec-pcm-",".stage")
 private val pcm=FileOutputStream(stage)
 private var dataBytes=0L;private var closed=false
 init{require(sampleRate in 8000..192000);require(channels in 1..2)}
 @Synchronized fun writeChunk(pcmData:ByteArray,offset:Int=0,length:Int=pcmData.size-offset)=writePcm16(pcmData,offset,length)
 @Synchronized fun writePcm16(samples:ByteArray,offset:Int=0,length:Int=samples.size-offset){check(!closed);require(offset>=0&&length>=0&&offset+length<=samples.size&&length%(channels*2)==0);require(dataBytes+length<=0xffffffffL-36){"RIFF limit exceeded"};pcm.write(samples,offset,length);dataBytes+=length}
 fun header():ByteArray{val b=ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);b.put("RIFF".toByteArray(Charsets.US_ASCII)).putInt((36+dataBytes).toInt()).put("WAVEfmt ".toByteArray(Charsets.US_ASCII)).putInt(16).putShort(1).putShort(channels.toShort()).putInt(sampleRate).putInt(sampleRate*channels*2).putShort((channels*2).toShort()).putShort(16).put("data".toByteArray(Charsets.US_ASCII)).putInt(dataBytes.toInt());return b.array()}
 @Synchronized override fun close() {
  if (closed) return
  closed = true
  try {
   pcm.flush()
   pcm.close()
   output.write(header())
   stage.inputStream().use { input -> input.copyTo(output) }
   output.flush()
   output.close()
   targetFile?.let { file ->
    RandomAccessFile(file, "rw").use { raf ->
     raf.seek(0)
     raf.write(header())
     raf.fd.sync()
    }
   }
  } finally {
   // close both streams even if header/copy/flush fails; preserve the original exception.
   try { pcm.close() } finally {
    try { output.close() } finally { stage.delete() }
   }
  }
 }
 companion object{
  /** Create a new destination file; refuses to truncate an existing recording. */
  fun open(filePath: String, sampleRate: Int = 44100, channels: Int = 1): WavWriter {
   require(sampleRate in 8000..192000)
   require(channels in 1..2)
   val file = File(filePath)
   require(!file.exists()) { "Refusing to overwrite existing WAV" }
   val parent = file.absoluteFile.parentFile ?: throw java.io.IOException("Missing parent directory")
   require(parent.exists() || parent.mkdirs()) { "Cannot create WAV parent" }
   val stream = FileOutputStream(file)
   try {
    return WavWriter(stream, sampleRate, channels, file)
   } catch (failure: Throwable) {
    try { stream.close() } finally { file.delete() }
    throw failure
   }
  }
 }
}