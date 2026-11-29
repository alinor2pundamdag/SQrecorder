package com.alinor.sqrecorder.audio
import java.io.Closeable
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
/** Disk-staged PCM16 writer; emits finalized RIFF header then data, with bounded memory. */
class WavWriter(private val output:OutputStream,private val sampleRate:Int,private val channels:Int=1):Closeable{
 private val stage=File.createTempFile("sqrec-pcm-",".stage")
 private val pcm=FileOutputStream(stage)
 private var dataBytes=0L;private var closed=false
 init{require(sampleRate in 8000..192000);require(channels in 1..2)}
 @Synchronized fun writePcm16(samples:ByteArray,offset:Int=0,length:Int=samples.size-offset){check(!closed);require(offset>=0&&length>=0&&offset+length<=samples.size&&length%(channels*2)==0);require(dataBytes+length<=0xffffffffL-36){"RIFF limit exceeded"};pcm.write(samples,offset,length);dataBytes+=length}
 fun header():ByteArray{val b=ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);b.put("RIFF".toByteArray(Charsets.US_ASCII)).putInt((36+dataBytes).toInt()).put("WAVEfmt ".toByteArray(Charsets.US_ASCII)).putInt(16).putShort(1).putShort(channels.toShort()).putInt(sampleRate).putInt(sampleRate*channels*2).putShort((channels*2).toShort()).putShort(16).put("data".toByteArray(Charsets.US_ASCII)).putInt(dataBytes.toInt());return b.array()}
 @Synchronized override fun close(){if(closed)return;closed=true;try{pcm.flush();pcm.close();output.write(header());stage.inputStream().use{it.copyTo(output)};output.flush()}finally{stage.delete()}}
}