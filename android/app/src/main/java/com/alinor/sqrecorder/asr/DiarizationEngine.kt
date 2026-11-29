package com.alinor.sqrecorder.asr
import kotlin.math.sqrt
data class SpeakerSpan(val startFrame:Int,val endFrame:Int,val speaker:Int,val rms:Float)
class DiarizationEngine(private val frameSamples:Int=1600,private val threshold:Float=0.018f){init{require(frameSamples>=160&&threshold>=0f)}
 /** Energy VAD segmentation; alternating cluster IDs are coarse turn labels, not identity recognition. */
 fun analyze(pcm:ShortArray):List<SpeakerSpan>{if(pcm.isEmpty())return emptyList();val n=(pcm.size+frameSamples-1)/frameSamples;val rms=FloatArray(n)
 for(f in 0 until n){val a=f*frameSamples;val b=minOf(pcm.size,a+frameSamples);var sum=0.0;for(i in a until b){val x=pcm[i]/32768.0;sum+=x*x};rms[f]=sqrt(sum/(b-a)).toFloat()}
 val spans=mutableListOf<SpeakerSpan>();var start=-1;var speaker=0
 for(f in 0..n){val voiced=f<n&&rms[f]>=threshold;if(voiced&&start<0)start=f;if(!voiced&&start>=0){spans+=SpeakerSpan(start,f,speaker,rms.slice(start until f).average().toFloat());speaker=(speaker+1)%2;start=-1}}
 return spans}
}