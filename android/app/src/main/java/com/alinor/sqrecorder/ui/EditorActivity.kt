package com.alinor.sqrecorder.ui
import android.app.Activity
import android.os.Bundle
import android.widget.*
import java.io.File
/** Stores a non-destructive edit range; never mutates the source recording. */
class EditorActivity:Activity(){
 private lateinit var source:File;private lateinit var start:SeekBar;private lateinit var end:SeekBar;private lateinit var status:TextView
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);source=File(intent.getStringExtra(EXTRA_PATH).orEmpty());if(!source.isFile){finish();return}
 val root=LinearLayout(this).apply{orientation=1;setPadding(20,20,20,20)};root.addView(TextView(this).apply{text="Trim editor — source remains unchanged"});status=TextView(this);root.addView(status)
 val max=source.length().coerceAtMost(Int.MAX_VALUE.toLong()).toInt().coerceAtLeast(1);start=SeekBar(this).apply{this.max=max};end=SeekBar(this).apply{this.max=max;progress=max};root.addView(TextView(this).apply{text="Start byte"});root.addView(start);root.addView(TextView(this).apply{text="End byte"});root.addView(end)
 val refresh={val a=start.progress;val b=end.progress;status.text=if(a<b)"Selection: $a to $b bytes" else "Invalid range"}
 val listener=object:SeekBar.OnSeekBarChangeListener{override fun onProgressChanged(s:SeekBar?,p:Int,u:Boolean)=refresh();override fun onStartTrackingTouch(s:SeekBar?){};override fun onStopTrackingTouch(s:SeekBar?){}}
 start.setOnSeekBarChangeListener(listener);end.setOnSeekBarChangeListener(listener)
 root.addView(Button(this).apply{text="Save edit recipe";setOnClickListener{if(start.progress<end.progress){getSharedPreferences("sq_edit_recipes",0).edit().putString(source.canonicalPath,"${start.progress}:${end.progress}").apply();status.text="Edit recipe saved"}}})
 setContentView(root);refresh()}
 companion object{const val EXTRA_PATH="editor.path"}
}