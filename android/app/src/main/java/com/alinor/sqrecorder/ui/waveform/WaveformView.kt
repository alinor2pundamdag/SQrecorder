package com.alinor.sqrecorder.ui.waveform
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
class WaveformView @JvmOverloads constructor(context:Context,attrs:AttributeSet?=null):View(context,attrs){
 private val waveform=Paint(Paint.ANTI_ALIAS_FLAG).apply{strokeWidth=2f}
 private val marker=Paint(Paint.ANTI_ALIAS_FLAG).apply{strokeWidth=2f}
 private val meter=Paint(Paint.ANTI_ALIAS_FLAG)
 private var peaks=FloatArray(0);private var level=0f;private var lastFrame=0L;private var startX=0f;private var dragged=false
 var targetFps:Int=30
  set(v){field=if(v==15||v==30||v==60)v else 30;invalidate()}
 var playbackPosition:Float=0f
  set(v){field=v.coerceIn(0f,1f);invalidate()}
 var onSeek:((Float)->Unit)?=null
 fun drawWaveform(pcm:ShortArray){if(pcm.isEmpty()){peaks=FloatArray(0);invalidate();return};val bins=min(8192,pcm.size);val stride=max(1,(pcm.size+bins-1)/bins);val out=FloatArray((pcm.size+stride-1)/stride)
  for(b in out.indices){var p=0f;for(i in b*stride until min(pcm.size,(b+1)*stride))p=max(p,abs(pcm[i].toInt().toFloat())/32768f);out[b]=p};peaks=out;invalidate()}
 fun updatePeakLevel(value:Float){level=value.coerceIn(0f,1f);postInvalidate()}
 override fun onDraw(canvas:Canvas){super.onDraw(canvas);val interval=1_000_000_000L/targetFps;val now=System.nanoTime();if(lastFrame!=0L&&now-lastFrame<interval){postInvalidateDelayed(max(1L,(interval-(now-lastFrame))/1_000_000L));return};lastFrame=now
  val w=width.toFloat();val h=height.toFloat();if(w<=0||h<=0)return;val mid=h*.52f;waveform.color=0xff4b83d1.toInt()
  if(peaks.isNotEmpty()){val scale=peaks.size/w;for(x in 0 until width){val a=peaks[(x*scale).toInt().coerceIn(0,peaks.lastIndex)]*mid*.88f;canvas.drawLine(x.toFloat(),mid-a,x.toFloat(),mid+a,waveform)}}
  meter.color=0xff62a875.toInt();canvas.drawRect(0f,h-7f,w*level,h,meter);marker.color=0xffff9b42.toInt();val px=w*playbackPosition;canvas.drawLine(px,0f,px,h-9f,marker)}
 override fun onTouchEvent(e:MotionEvent):Boolean{when(e.actionMasked){MotionEvent.ACTION_DOWN->{startX=e.x;dragged=false;parent?.requestDisallowInterceptTouchEvent(true);return true}
 MotionEvent.ACTION_MOVE->{if(abs(e.x-startX)>5f)dragged=true;if(dragged)seek(e.x);return true}
 MotionEvent.ACTION_UP->{if(!dragged)seek(e.x);performClick();parent?.requestDisallowInterceptTouchEvent(false);return true}
 MotionEvent.ACTION_CANCEL->{parent?.requestDisallowInterceptTouchEvent(false);return true}};return true}
 private fun seek(x:Float){if(width>0)onSeek?.invoke((x/width).coerceIn(0f,1f))}
 override fun performClick():Boolean{super.performClick();return true}
}