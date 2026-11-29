package com.alinor.sqrecorder.ui.common

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.View
import kotlin.math.max
import kotlin.math.min

/** PCM amplitude renderer. Input samples are signed 16-bit mono PCM, normalized on ingestion. */
class WaveformView @JvmOverloads constructor(context:Context,attrs:AttributeSet?=null):View(context,attrs) {
 private val paint=Paint(Paint.ANTI_ALIAS_FLAG).apply{strokeWidth=2f;strokeCap=Paint.Cap.ROUND}
 private var peaks=FloatArray(0)
 private var zoom=1f
 private var offset=0f
 private var lastX=0f
 var playbackPosition:Float=0f
  set(value){field=value.coerceIn(0f,1f);invalidate()}
 private val scaleDetector=ScaleGestureDetector(context,object:ScaleGestureDetector.SimpleOnScaleGestureListener(){
  override fun onScale(detector:ScaleGestureDetector):Boolean{zoom=(zoom*detector.scaleFactor).coerceIn(1f,24f);invalidate();return true}
 })
 /** Compress a PCM sample vector into per-pixel min/max envelope bins for efficient drawing. */
 fun drawWaveform(pcm:ShortArray) {
  if(pcm.isEmpty()){peaks=FloatArray(0);invalidate();return}
  val bins=min(4096,pcm.size)
  peaks=FloatArray(bins)
  val stride=max(1,pcm.size/bins)
  for(i in 0 until bins){var peak=0f;val end=min(pcm.size,(i+1)*stride)
   for(j in i*stride until end)peak=max(peak,kotlin.math.abs(pcm[j].toInt()/32768f))
   peaks[i]=peak
  }
  invalidate()
 }
 override fun onDraw(canvas:Canvas){
  super.onDraw(canvas);val mid=height/2f;val visible=max(1,(peaks.size/zoom).toInt());val start=(offset*(peaks.size-visible)).toInt().coerceIn(0,max(0,peaks.size-visible))
  paint.color=0xff4b83d1.toInt()
  if(peaks.isNotEmpty())for(x in 0 until width){val idx=start+(x.toFloat()/width*visible).toInt().coerceIn(0,peaks.lastIndex);val amp=peaks[idx]*mid*.92f;canvas.drawLine(x.toFloat(),mid-amp,x.toFloat(),mid+amp,paint)}
  paint.color=0xffe08a32.toInt();val px=playbackPosition*width;canvas.drawLine(px,0f,px,height.toFloat(),paint)
 }
 override fun onTouchEvent(event:MotionEvent):Boolean{
  scaleDetector.onTouchEvent(event)
  when(event.actionMasked){
   MotionEvent.ACTION_DOWN->{lastX=event.x;return true}
   MotionEvent.ACTION_MOVE->{if(!scaleDetector.isInProgress&&zoom>1f){offset=(offset-(event.x-lastX)/max(1f,width)).coerceIn(-1f,1f)).coerceIn(0f,1f);invalidate()};lastX=event.x;return true}
   MotionEvent.ACTION_UP,MotionEvent.ACTION_CANCEL->{performClick();return true}
  };return true
 }
 override fun performClick():Boolean{super.performClick();return true}
}
