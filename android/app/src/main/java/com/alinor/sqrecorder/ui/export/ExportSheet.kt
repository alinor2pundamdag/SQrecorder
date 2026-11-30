package com.alinor.sqrecorder.ui.export
import android.app.Activity
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.whenCreated
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException

/** Exports only authenticated plaintext sources; encrypted SQVE files are never copied as audio. */
class ExportSheet:BottomSheetDialogFragment(){
 private var sourcePath:String?=null;private lateinit var formats:RadioGroup;private lateinit var titleField:EditText;private lateinit var artistField:EditText;private lateinit var progress:ProgressBar;private lateinit var downloads:Button;private lateinit var appFolder:Button;private lateinit var custom:Button
 private var selectedFormat="WAV"
 private val createDocument=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){result->if(result.resultCode==Activity.RESULT_OK)result.data?.data?.let(::writeSelected)}
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);sourcePath=arguments?.getString(ARG_PATH)}
 override fun onCreateView(inflater:android.view.LayoutInflater,container:android.view.ViewGroup?,state:Bundle?):View{
  val root=inflater.inflate(com.alinor.sqrecorder.R.layout.bottom_sheet_export,container,false)
  formats=root.findViewById(com.alinor.sqrecorder.R.id.export_format);titleField=root.findViewById(com.alinor.sqrecorder.R.id.export_title);artistField=root.findViewById(com.alinor.sqrecorder.R.id.export_artist);progress=root.findViewById(com.alinor.sqrecorder.R.id.export_progress)
  downloads=root.findViewById(com.alinor.sqrecorder.R.id.export_downloads);appFolder=root.findViewById(com.alinor.sqrecorder.R.id.export_app_folder);custom=root.findViewById(com.alinor.sqrecorder.R.id.export_custom)
  listOf("WAV","M4A","FLAC").forEach{f->formats.addView(RadioButton(requireContext()).apply{text=f;id=View.generateViewId()})};formats.check(formats.getChildAt(0).id)
  formats.setOnCheckedChangeListener{g,id->selectedFormat=g.findViewById<RadioButton>(id)?.text?.toString()?: "WAV"}
  downloads.setOnClickListener{exportToDownloads()};appFolder.setOnClickListener{exportToAppFolder()};custom.setOnClickListener{chooseDestination()}
  return root
 }
 private fun sourceFile():File?=sourcePath?.let(::File)?.takeIf{it.isFile}
 private fun supported():Boolean{if(isEncrypted()){toast("Unlock and authenticate this SQVE recording before export.");return false};if(selectedFormat!="WAV"){toast("$selectedFormat encoder is unavailable; no export was written.");return false};if(sourceFile()==null){toast("Source recording is unavailable.");return false};return true}
 private fun isEncrypted()=sourcePath?.endsWith(".sqve",true)==true
 private fun exportToDownloads(){if(!supported())return;val context=requireContext().applicationContext;val name=exportName()
  runExport{val values=ContentValues().apply{put(MediaStore.Downloads.DISPLAY_NAME,name);put(MediaStore.Downloads.MIME_TYPE,"audio/wav");if(android.os.Build.VERSION.SDK_INT>=29)put(MediaStore.Downloads.IS_PENDING,1)}
   val uri=context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,values)?:throw IOException("Downloads destination could not be created")
   try{copyToUri(context,uri);if(android.os.Build.VERSION.SDK_INT>=29){values.clear();values.put(MediaStore.Downloads.IS_PENDING,0);context.contentResolver.update(uri,values,null,null)}}catch(e:Exception){context.contentResolver.delete(uri,null,null);throw e}}
 }
 private fun exportToAppFolder(){if(!supported())return;val context=requireContext().applicationContext;val source=sourceFile()!!;runExport{val folder=File(context.filesDir,"exports");if(!folder.exists()&&!folder.mkdirs())throw IOException("Cannot create app export folder");var target=File(folder,exportName());if(target.exists())target=File(folder,source.nameWithoutExtension+"-"+System.currentTimeMillis()+".wav");source.inputStream().use{input->target.outputStream().use{input.copyTo(it)}}}
 }
 private fun chooseDestination(){if(!supported())return;createDocument.launch(Intent(Intent.ACTION_CREATE_DOCUMENT).setType("audio/wav").putExtra(Intent.EXTRA_TITLE,exportName()))}
 private fun writeSelected(uri:Uri){if(!supported())return;val context=requireContext().applicationContext;runExport{copyToUri(context,uri)}}
 private fun copyToUri(context:Context,uri:Uri){val source=sourceFile()?:throw IOException("Source file is missing");context.contentResolver.openOutputStream(uri,"w")?.use{out->source.inputStream().use{it.copyTo(out)}}?:throw IOException("Destination stream unavailable")}
 private fun runExport(action:suspend()->Unit){setBusy(true);lifecycleScope.launch{try{withContext(Dispatchers.IO){action()};toast("Export complete")}catch(e:Exception){toast("Export failed: ${e.message?:e.javaClass.simpleName}")}finally{if(isAdded)setBusy(false)}}}
 private fun setBusy(b:Boolean){progress.visibility=if(b)View.VISIBLE else View.GONE;downloads.isEnabled=!b;appFolder.isEnabled=!b;custom.isEnabled=!b}
 private fun exportName():String{val clean=titleField.text.toString().trim().takeIf{it.isNotEmpty()}?:sourceFile()?.nameWithoutExtension?: "SQRecorder-export";return clean.replace(Regex("[/\\\\\\u0000-\\u001f]"),"_").take(120)+".wav"}
 private fun toast(message:String){if(isAdded)android.widget.Toast.makeText(requireContext(),message,android.widget.Toast.LENGTH_LONG).show()}
 companion object{private const val ARG_PATH="export.source";fun newInstance(path:String)=ExportSheet().apply{arguments=Bundle().apply{putString(ARG_PATH,path)}}}
}