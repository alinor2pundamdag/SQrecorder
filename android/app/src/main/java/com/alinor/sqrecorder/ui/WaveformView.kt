package com.alinor.sqrecorder.ui
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.view.View
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

/** Low-allocation PCM ribbon/scope waveform with pan, pinch zoom, FPS and input level meter. */
open class WaveformView @JvmOverloads constructor(context:Context,attrs:AttributeSet?=null):View(context,attrs){
 private val paint=Paint(Paint.ANTI_ALIAS_FLAG).apply{strokeWidth=2f;strokeCap=Paint.Cap.ROUND}
 private var envelope=FloatArray(0);private var zoom=1f;private var pan=0f;private var dragX=0f
 private var fps=30;private var lastFrame=0L;private var level=0f
 var playbackPosition:Float=0f
  set(v){field=v.coerceIn(0f,1f);invalidate()}
 var targetFps:Int
  get()=fps
  set(v){fps=if(v==15||v==30||v==60)v else 30;invalidate()}
 private val scaler=ScaleGestureDetector(context,object:ScaleGestureDetector.SimpleOnScaleGestureListener(){
  override fun onScale(d:ScaleGestureDetector):Boolean{zoom=(zoom*d.scaleFactor).coerceIn(1f,32f);invalidate();return true}
 })
 /** Convert S16 PCM into an amplitude envelope; memory bounded to 8192 points. */
 fun drawWaveform(pcm:ShortArray){
  if(pcm.isEmpty()){envelope=FloatArray(0);invalidate();return}
  val bins=min(8192,pcm.size);val stride=max(1,(pcm.size+bins-1)/bins);val out=FloatArray((pcm.size+stride-1)/stride)
  for(i in out.indices){var peak=0f;val end=min(pcm.size,(i+1)*stride);for(j in i*stride until end)peak=max(peak,abs(pcm[j].toInt()).toFloat()/32768f);out[i]=peak}
  envelope=out;invalidate()
 }
 /** Update the live peak meter using a bounded block of PCM. */
 fun updateLevel(pcm:ShortArray,size:Int=pcm.size){if(size<=0){level=0f;invalidate();return};var peak=0f;for(i in 0 until min(size,pcm.size))peak=max(peak,abs(pcm[i].toInt()).toFloat()/32768f);level=peak;postInvalidate()}
 override fun onDraw(canvas:Canvas){
  super.onDraw(canvas);val now=System.nanoTime();val interval=1_000_000_000L/fps
  if(now-lastFrame<interval){postInvalidateDelayed(max(1L,(interval-(now-lastFrame))/1_000_000L));return};lastFrame=now
  val w=width.toFloat();val h=height.toFloat();if(w<=0||h<=0)return
  val center=h*.56f;val shown=max(1,(envelope.size/zoom).toInt());val start=(pan*(envelope.size-shown)).toInt().coerceIn(0,max(0,envelope.size-shown))
  paint.color=0xff4b83d1.toInt()
  if(envelope.isNotEmpty())for(x in 0 until width){val idx=(start+(x.toFloat()/w*shown).toInt()).coerceIn(0,envelope.lastIndex);val a=envelope[idx]*center*.86f;canvas.drawLine(x.toFloat(),center-a,x.toFloat(),center+a,paint)}
  // Input level meter is an independent strip, not a substitute for the waveform.
  paint.color=0xff6cae75.toInt();canvas.drawRect(0f,h-8f,w*level,h,paint)
  paint.color=0xffe08a32.toInt();val px=playbackPosition*w;canvas.drawLine(px,0f,px,h-10f,paint)
 }
 override fun onTouchEvent(e:MotionEvent):Boolean{
  scaler.onTouchEvent(e);when(e.actionMasked){
   MotionEvent.ACTION_DOWN->{dragX=e.x;return true}
   MotionEvent.ACTION_MOVE->{if(!scaler.isInProgress&&zoom>1f)pan=(pan-(e.x-dragX)/max(1f,width.toFloat())).coerceIn(0f,1f);dragX=e.x;invalidate();return true}
   MotionEvent.ACTION_UP,MotionEvent.ACTION_CANCEL->{performClick();return true}
   MotionEvent.ACTION_POINTER_UP->{invalidate();return true}
  };return true
 }
 override fun performClick():Boolean{super.performClick();return true}
}
