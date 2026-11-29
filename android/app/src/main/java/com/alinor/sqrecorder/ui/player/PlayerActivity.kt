package com.alinor.sqrecorder.ui.player
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackParameters
import androidx.media3.exoplayer.ExoPlayer
import com.alinor.sqrecorder.ui.common.WaveformView
import java.io.File
import java.util.Locale

/** Plays only plaintext WAV/M4A. SQVE playback requires the authenticated decrypt-to-stream adapter. */
class PlayerActivity : Activity() {
 private lateinit var player: ExoPlayer
 private lateinit var seek: SeekBar
 private lateinit var position: TextView
 private lateinit var wave: WaveformView
 private val handler = Handler(Looper.getMainLooper())
 private var path = ""
 private val ticker = object : Runnable {
  override fun run() {
   if (::player.isInitialized && player.duration > 0) {
    seek.max = player.duration.coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
    seek.progress = player.currentPosition.coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
    position.text = "${clock(player.currentPosition)} / ${clock(player.duration)}"
    wave.playbackPosition = (player.currentPosition.toFloat() / player.duration).coerceIn(0f, 1f)
   }
   handler.postDelayed(this, 200)
  }
 }
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  path = intent.getStringExtra(EXTRA_PATH).orEmpty()
  if (path.endsWith(".sqve", true)) {
   android.app.AlertDialog.Builder(this).setTitle("Encrypted recording")
    .setMessage("Playback remains authentication-gated. SQVE is not passed to a plaintext decoder.")
    .setPositiveButton("OK") { _, _ -> finish() }.show()
   return
  }
  val file = File(path)
  if (!file.isFile || !(file.extension.equals("wav", true) || file.extension.equals("m4a", true))) {
   Toast.makeText(this, "Unsupported or unavailable plaintext audio", Toast.LENGTH_LONG).show(); finish(); return
  }
  val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(20,16,20,16) }
  root.addView(TextView(this).apply { text = intent.getStringExtra(EXTRA_NAME).orEmpty(); textSize = 20f })
  wave = WaveformView(this); root.addView(wave, LinearLayout.LayoutParams(-1,150))
  position = TextView(this); root.addView(position)
  seek = SeekBar(this); root.addView(seek)
  seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
   override fun onProgressChanged(s: SeekBar?, p: Int, user: Boolean) { if (user) player.seekTo(p.toLong()) }
   override fun onStartTrackingTouch(s: SeekBar?) = Unit
   override fun onStopTrackingTouch(s: SeekBar?) = Unit
  })
  val controls = LinearLayout(this)
  fun button(label: String, action: () -> Unit) { controls.addView(Button(this).apply { text=label; setOnClickListener { action() } }, LinearLayout.LayoutParams(0,-2,1f)) }
  button("Play / Pause") { if (player.isPlaying) player.pause() else player.play() }
  button("Stop") { player.pause(); player.seekTo(0); seek.progress=0 }
  val speeds = floatArrayOf(.5f,.75f,1f,1.25f,1.5f,2f)
  val spinner = Spinner(this).apply { adapter=ArrayAdapter(this@PlayerActivity,android.R.layout.simple_spinner_dropdown_item,listOf("0.5×","0.75×","1×","1.25×","1.5×","2×")) }
  spinner.setSelection(2)
  spinner.onItemSelectedListener=object:AdapterView.OnItemSelectedListener {
   override fun onItemSelected(p:AdapterView<*>?,v:View?,i:Int,id:Long) { if (::player.isInitialized) player.playbackParameters=PlaybackParameters(speeds[i]) }
   override fun onNothingSelected(p:AdapterView<*>?)=Unit
  }
  root.addView(controls); root.addView(spinner); setContentView(root)
  loadPcmWaveform(file)\n  player=ExoPlayer.Builder(this).build()
  player.setMediaItem(MediaItem.fromUri(Uri.fromFile(file))); player.prepare(); handler.post(ticker)
 }
 private fun loadPcmWaveform(file:File){
  if(!file.extension.equals("wav",true))return
  try{java.io.RandomAccessFile(file,"r").use{raf->
   val length=(raf.length()-44).coerceAtLeast(0L).coerceAtMost(2_000_000L).toInt()/2
   raf.seek(44);val pcm=ShortArray(length)
   for(i in pcm.indices){val lo=raf.read();val hi=raf.read();if(lo<0||hi<0)break;pcm[i]=((hi shl 8)or lo).toShort()}
   wave.drawWaveform(pcm)
  }}catch(_:Exception){/* waveform is optional; playback still reports media decoder errors */}
 }
 override fun onDestroy() { handler.removeCallbacks(ticker); if (::player.isInitialized) player.release(); super.onDestroy() }
 private fun clock(ms:Long)=String.format(Locale.ROOT,"%d:%02d",ms/60000,(ms/1000)%60)
 companion object {
  private const val EXTRA_PATH="audio.path"; private const val EXTRA_NAME="audio.name"
  fun intent(c:Context,path:String,name:String)=Intent(c,PlayerActivity::class.java).putExtra(EXTRA_PATH,path).putExtra(EXTRA_NAME,name)
 }
}
