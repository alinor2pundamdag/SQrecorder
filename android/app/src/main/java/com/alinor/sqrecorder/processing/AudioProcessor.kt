package com.alinor.sqrecorder.processing
import kotlin.math.abs
object AudioProcessor {
 fun peak(pcm:ShortArray)=pcm.maxOfOrNull{abs(it.toInt()).toFloat()/32768f}?:0f
 fun normalize(pcm:ShortArray,target:Float=0.92f):ShortArray{require(target in 0.1f..1f);val p=peak(pcm);if(p==0f)return pcm.copyOf();return pcm.map{(it*target/p).toInt().coerceIn(-32768,32767).toShort()}.toShortArray()}
 fun gain(pcm:ShortArray,db:Float):ShortArray{require(db in -60f..24f);val g=Math.pow(10.0,db/20.0);return pcm.map{(it*g).toInt().coerceIn(-32768,32767).toShort()}.toShortArray()}
 fun trim(pcm:ShortArray,threshold:Float=0.008f,padding:Int=0):ShortArray{require(threshold in 0f..1f&&padding>=0);val first=pcm.indexOfFirst{abs(it.toInt())/32768f>=threshold};if(first<0)return ShortArray(0);val last=pcm.indexOfLast{abs(it.toInt())/32768f>=threshold};return pcm.copyOfRange((first-padding).coerceAtLeast(0),(last+padding).coerceAtMost(pcm.lastIndex)+1)}
}