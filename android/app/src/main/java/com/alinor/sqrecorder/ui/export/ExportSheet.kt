package com.alinor.sqrecorder.ui.export

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.io.File

/** Export UI; never bypasses the SQVE authentication gate or silently transcodes unsupported codecs. */
class ExportSheet:BottomSheetDialogFragment(){
 private var sourcePath:String?=null
 private lateinit var format:RadioGroup
 private lateinit var titleField:EditText
 private lateinit var artistField:EditText
 private var selectedFormat="WAV"
 private val createDocument=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){result->
  if(result.resultCode==Activity.RESULT_OK){
   val uri=result.data?.data
   if(uri!=null)writeSelected(uri)
  }
 }
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);sourcePath=arguments?.getString(ARG_PATH)}
 override fun onCreateView(inflater:android.view.LayoutInflater,container:android.view.ViewGroup?,state:Bundle?):View{
  val root=LinearLayout(requireContext()).apply{orientation=LinearLayout.VERTICAL;setPadding(24,20,24,24)}
  root.addView(TextView(requireContext()).apply{text="Export recording";textSize=20f})
  format=RadioGroup(requireContext()).apply{orientation=RadioGroup.VERTICAL}
  listOf("WAV","M4A","FLAC").forEach{label->format.addView(RadioButton(requireContext()).apply{text=label;id=View.generateViewId()})}
  format.check(format.getChildAt(0).id)
  format.setOnCheckedChangeListener{group,id->selectedFormat=(group.findViewById<RadioButton>(id)?.text?.toString()?: "WAV")}
  root.addView(format)
  titleField=EditText(requireContext()).apply{hint="Title (metadata)"}
  artistField=EditText(requireContext()).apply{hint="Artist (metadata)"}
  root.addView(titleField);root.addView(artistField)
  root.addView(Button(requireContext()).apply{text="Save to Downloads";setOnClickListener{exportToDownloads()}})
  root.addView(Button(requireContext()).apply{text="Choose destination…";setOnClickListener{chooseDestination()}})
  return root
 }
 private fun chooseDestination(){
  if(isEncrypted()){showError("SQVE export requires authenticated decryption; encrypted bytes will not be copied as a plaintext export.");return}
  val mime=if(selectedFormat=="M4A")"audio/mp4" else if(selectedFormat=="FLAC")"audio/flac" else "audio/wav"
  createDocument.launch(Intent(Intent.ACTION_CREATE_DOCUMENT).setType(mime).putExtra(Intent.EXTRA_TITLE,suggestedName()))
 }
 private fun exportToDownloads(){
  if(isEncrypted()){showError("Unlock and authenticate this SQVE recording before export.");return}
  if(selectedFormat!="WAV"){showError("$selectedFormat transcoding is not yet provided by the codec pipeline. Choose WAV to preserve source bytes.");return}
  val context=requireContext();val file=sourceFile()?:run{showError("Source file is unavailable.");return}
  if(android.os.Build.VERSION.SDK_INT>=29){
   val values=android.content.ContentValues().apply{put(android.provider.MediaStore.Downloads.DISPLAY_NAME,suggestedName());put(android.provider.MediaStore.Downloads.MIME_TYPE,"audio/wav");put(android.provider.MediaStore.Downloads.IS_PENDING,1)}
   val uri=context.contentResolver.insert(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI,values)?:run{showError("Downloads destination could not be created.");return}
   try{context.contentResolver.openOutputStream(uri)?.use{out->file.inputStream().use{it.copyTo(out)}}?:error("Destination stream unavailable")
    values.clear();values.put(android.provider.MediaStore.Downloads.IS_PENDING,0);context.contentResolver.update(uri,values,null,null);dismiss()
   }catch(e:Exception){context.contentResolver.delete(uri,null,null);showError("Export failed: ${e.message}")}
  }else chooseDestination()
 }
 private fun writeSelected(uri:Uri){
  if(selectedFormat!="WAV"){showError("The selected M4A/FLAC encoder is not installed; no output was written.");return}
  val file=sourceFile()?:run{showError("Source file unavailable.");return}
  try{requireContext().contentResolver.openOutputStream(uri)?.use{out->file.inputStream().use{it.copyTo(out)}}?:error("Destination stream unavailable");dismiss()}
  catch(e:Exception){showError("Export failed: ${e.message}")}
 }
 private fun sourceFile()=sourcePath?.let(::File)?.takeIf{it.isFile}
 private fun isEncrypted()=sourcePath?.endsWith(".sqve",true)==true
 private fun suggestedName()=(titleField.text.toString().trim().takeIf{it.isNotEmpty()}?:sourceFile()?.nameWithoutExtension?: "SQRecorder-export")+".wav"
 private fun showError(message:String){android.app.AlertDialog.Builder(requireContext()).setMessage(message).setPositiveButton("OK",null).show()}
 companion object{
  private const val ARG_PATH="export.source"
  fun newInstance(path:String)=ExportSheet().apply{arguments=Bundle().apply{putString(ARG_PATH,path)}}
 }
}
