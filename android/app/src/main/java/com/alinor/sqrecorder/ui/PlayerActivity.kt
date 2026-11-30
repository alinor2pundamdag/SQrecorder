package com.alinor.sqrecorder.ui
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.fragment.app.FragmentActivity
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.alinor.sqrecorder.ui.waveform.WaveformView
import java.io.File
import java.util.Locale

/** ExoPlayer UI. Encrypted SQVE is deliberately refused until authenticated streaming decrypt is wired. */
class PlayerActivity:FragmentActivity(){
 private lateinit var exo:ExoPlayer
 private lateinit var seek:SeekBar
 private lateinit var waveform:WaveformView
 private lateinit var status:TextView
 private val handler=Handler(Looper.getMainLooper())
 private var userSeeking=false
 private var source:File?=null
 private val ticker=object:Runnable{override fun run(){
  if(::exo.isInitialized){val d=exo.duration.coerceAtLeast(0L);if(!userSeeking&&d>0){seek.max=d.coerceAtMost(Int.MAX_VALUE.toLong()).toInt();seek.progress=exo.currentPosition.coerceAtMost(Int.MAX_VALUE.toLong()).toInt()}
   status.text="${clock(exo.currentPosition)} / ${clock(d)}";waveform.playbackPosition=if(d>0)(exo.currentPosition.toFloat()/d).coerceIn(0f,1f)else 0f}
  handler.postDelayed(this,120)
 }}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val path=intent.getStringExtra(EXTRA_PATH).orEmpty();source=File(path)
  if(path.endsWith(".sqve",true)){android.app.AlertDialog.Builder(this).setTitle("Encrypted recording").setMessage("SQVE playback requires authenticated decrypt-to-stream. Encrypted bytes are never passed to ExoPlayer.").setPositiveButton("OK"){_,_->finish()}.show();return}
  val file=source!!
  if(!file.isFile||file.extension.lowercase(Locale.ROOT) !in setOf("wav","m4a","mp3","aac","ogg","flac")){finish();return}
  setContentView(com.alinor.sqrecorder.R.layout.activity_player)
  val root=findViewById<LinearLayout>(com.alinor.sqrecorder.R.id.player_content)
  val meta=MediaMetadataRetriever();try{meta.setDataSource(file.absolutePath)}catch(_:Exception){}
  root.addView(TextView(this).apply{text=intent.getStringExtra(EXTRA_NAME)?:file.nameWithoutExtension;textSize=20f})
  root.addView(TextView(this).apply{text="Date: ${java.text.DateFormat.getDateTimeInstance().format(java.util.Date(file.lastModified()))}  •  ${clock(meta.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull()?:0L)}  •  ${file.length()/1024} KB"})
  try{meta.release()}catch(_:Exception){}
  waveform=WaveformView(this);root.addView(waveform,LinearLayout.LayoutParams(-1,150))
  waveform.onSeek={fraction->if(::exo.isInitialized&&exo.duration>0)exo.seekTo((exo.duration*fraction).toLong())}
  status=TextView(this);root.addView(status)
  seek=SeekBar(this);root.addView(seek)
  seek.setOnSeekBarChangeListener(object:SeekBar.OnSeekBarChangeListener{
   override fun onProgressChanged(s:SeekBar?,v:Int,fromUser:Boolean){if(fromUser&&::exo.isInitialized)exo.seekTo(v.toLong().coerceAtMost(exo.duration.coerceAtLeast(0L)))}
   override fun onStartTrackingTouch(s:SeekBar?){userSeeking=true}
   override fun onStopTrackingTouch(s:SeekBar?){userSeeking=false}
  })
  val controls=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL}
  fun button(label:String,action:()->Unit){controls.addView(Button(this).apply{text=label;setOnClickListener{action()}},LinearLayout.LayoutParams(0,-2,1f))}
  button("Play"){exo.play()};button("Pause"){exo.pause()};button("Stop"){exo.pause();exo.seekTo(0)};button("−10s"){exo.seekTo((exo.currentPosition-10_000L).coerceAtLeast(0L))};button("+10s"){exo.seekTo((exo.currentPosition+10_000L).coerceAtMost(exo.duration.coerceAtLeast(0L)))}
  button("Export"){com.alinor.sqrecorder.ui.export.ExportSheet.newInstance(file.absolutePath).show(supportFragmentManager,"export-recording")}
  root.addView(controls)
  val speeds=floatArrayOf(.5f,1f,1.5f,2f)
  val speed=Spinner(this).apply{adapter=ArrayAdapter(this@PlayerActivity,android.R.layout.simple_spinner_dropdown_item,listOf("0.5×","1×","1.5×","2×"));setSelection(1)}
  speed.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{override fun onItemSelected(p:AdapterView<*>?,v:View?,i:Int,id:Long){if(::exo.isInitialized)exo.playbackParameters=PlaybackParameters(speeds[i])};override fun onNothingSelected(p:AdapterView<*>?){}}
  root.addView(speed)
  val options=LinearLayout(this).apply{orientation=LinearLayout.HORIZONTAL}
  val silence=CheckBox(this).apply{text="Skip silence (Y2)";setOnCheckedChangeListener{_,enabled->if(::exo.isInitialized)exo.setSkipSilenceEnabled(enabled)}}
  val loop=Spinner(this).apply{adapter=ArrayAdapter(this@PlayerActivity,android.R.layout.simple_spinner_dropdown_item,listOf("Loop: none","Loop: one","Loop: all"))}
  loop.onItemSelectedListener=object:AdapterView.OnItemSelectedListener{override fun onItemSelected(p:AdapterView<*>?,v:View?,i:Int,id:Long){if(::exo.isInitialized)exo.repeatMode=when(i){1->Player.REPEAT_MODE_ONE;2->Player.REPEAT_MODE_ALL;else->Player.REPEAT_MODE_OFF}};override fun onNothingSelected(p:AdapterView<*>?){}}
  options.addView(silence);options.addView(loop,LinearLayout.LayoutParams(0,-2,1f));root.addView(options);setContentView(root)
  exo=ExoPlayer.Builder(this).build();exo.setMediaItem(MediaItem.fromUri(Uri.fromFile(file)));exo.prepare();exo.playWhenReady=false
  exo.addListener(object:Player.Listener{override fun onPlaybackStateChanged(state:Int){if(state==Player.STATE_ENDED)status.text="Playback complete"}})
  readWaveform(file);handler.post(ticker)
 }
 private fun readWaveform(file:File){if(!file.extension.equals("wav",true))return;try{java.io.RandomAccessFile(file,"r").use{r->
  if(r.length()<44)return;val count=((r.length()-44).coerceAtMost(1_000_000L)/2).toInt();r.seek(44);val samples=ShortArray(count)
  for(i in samples.indices){val lo=r.read();val hi=r.read();if(lo<0||hi<0)break;samples[i]=((hi shl 8)or lo).toShort()}
  waveform.drawWaveform(samples);waveform.targetFps=30
 }}catch(_:Exception){}}
 override fun onDestroy(){handler.removeCallbacks(ticker);if(::exo.isInitialized)exo.release();super.onDestroy()}
 private fun clock(ms:Long)=String.format(Locale.ROOT,"%d:%02d",ms/60000,(ms/1000)%60)
 companion object{private const val EXTRA_PATH="audio.path";private const val EXTRA_NAME="audio.name";fun intent(c:Context,path:String,name:String)=Intent(c,PlayerActivity::class.java).putExtra(EXTRA_PATH,path).putExtra(EXTRA_NAME,name)}
}
