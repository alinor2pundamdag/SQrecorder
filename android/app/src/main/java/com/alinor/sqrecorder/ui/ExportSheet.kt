package com.alinor.sqrecorder.ui
import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.io.File
import java.io.FileOutputStream

/** SAF/Downloads/private-folder export. SQVE is never copied without authenticated decrypt. */
class ExportSheet:BottomSheetDialogFragment(){
 private var sourcePath:String?=null;private var format="WAV";private var metadata="Standard";private var destination="SAF"
 private lateinit var progress:ProgressBar;private lateinit var progressText:TextView;private lateinit var name:EditText
 private val picker=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){r->if(r.resultCode==Activity.RESULT_OK)r.data?.data?.let{exportTo(it)}}
 override fun onCreate(s:Bundle?){super.onCreate(s);sourcePath=arguments?.getString(KEY_PATH)}
 override fun onCreateView(inflater:android.view.LayoutInflater,container:android.view.ViewGroup?,s:Bundle?):View{
  val c=requireContext();val root=LinearLayout(c).apply{orientation=LinearLayout.VERTICAL;setPadding(22,18,22,22)}
  root.addView(TextView(c).apply{text="Export recording";textSize=20f})
  name=EditText(c).apply{hint="Export filename"}
  root.addView(name)
  root.addView(label("Format"));root.addView(radio(listOf("WAV","M4A","FLAC")){format=it})
  root.addView(label("Metadata"));root.addView(radio(listOf("Basic","Standard","Complete")){metadata=it})
  root.addView(label("Destination"));root.addView(radio(listOf("SAF","Downloads","App folder")){destination=it})
  progress=ProgressBar(c,null,android.R.attr.progressBarStyleHorizontal).apply{max=100;visibility=View.GONE}
  progressText=TextView(c);root.addView(progress);root.addView(progressText)
  root.addView(Button(c).apply{text="Export";setOnClickListener{beginExport()}})
  return root
 }
 private fun label(s:String)=TextView(requireContext()).apply{text=s;textSize=14f}
 private fun radio(items:List<String>,selected:(String)->Unit):RadioGroup{
  val g=RadioGroup(requireContext()).apply{orientation=RadioGroup.HORIZONTAL}
  items.forEachIndexed{index,item->g.addView(RadioButton(requireContext()).apply{text=item;id=View.generateViewId();if(index==0)g.check(id)})}
  g.setOnCheckedChangeListener{group,id->selected(group.findViewById<RadioButton>(id)?.text?.toString()?:items.first())};return g
 }
 private fun beginExport(){
  if(sourcePath?.endsWith(".sqve",true)==true){error("Encrypted SQVE export requires authenticated decrypt-to-stream; no ciphertext is exported as plaintext.");return}
  if(format!="WAV"){error("$format encoding is not present in the codec pipeline. Export cancelled; no mislabeled file created.");return}
  val source=sourcePath?.let(::File)?.takeIf{it.isFile}?:run{error("Source recording unavailable");return}
  val outName=(name.text.toString().trim().ifEmpty{source.nameWithoutExtension}).replace(Regex("[^A-Za-z0-9._ -]"),"_")+".wav"
  when(destination){
   "SAF"->picker.launch(Intent(Intent.ACTION_CREATE_DOCUMENT).setType("audio/wav").putExtra(Intent.EXTRA_TITLE,outName))
   "Downloads"->exportDownloads(source,outName)
   else->exportPrivate(source,outName)
  }
 }
 private fun exportTo(uri:Uri){val src=sourcePath?.let(::File)?.takeIf{it.isFile}?:run{error("Source unavailable");return};copyWithProgress(src){requireContext().contentResolver.openOutputStream(uri,"w") ?: throw java.io.IOException("SAF stream unavailable")}}
 private fun exportPrivate(src:File,outName:String){val dir=File(requireContext().filesDir,"exports");if(!dir.exists()&&!dir.mkdirs()){error("Private export folder cannot be created");return};val dest=File(dir,outName);if(dest.exists()){error("Destination exists; refusing overwrite");return};copyWithProgress(src){FileOutputStream(dest)}}
 private fun exportDownloads(src:File,outName:String){
  if(android.os.Build.VERSION.SDK_INT<29){error("Downloads provider requires Android 10+. Select SAF for this device.");return}
  val values=ContentValues().apply{put(MediaStore.Downloads.DISPLAY_NAME,outName);put(MediaStore.Downloads.MIME_TYPE,"audio/wav");put(MediaStore.Downloads.IS_PENDING,1)}
  val uri=requireContext().contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI,values)?:run{error("Downloads item creation failed");return}
  try{copyWithProgress(src){requireContext().contentResolver.openOutputStream(uri,"w") ?: throw java.io.IOException("Downloads stream unavailable")};values.clear();values.put(MediaStore.Downloads.IS_PENDING,0);requireContext().contentResolver.update(uri,values,null,null)}
  catch(e:Exception){requireContext().contentResolver.delete(uri,null,null);error("Downloads export failed: ${e.message}")}
 }
 private fun copyWithProgress(src:File,open:() -> java.io.OutputStream){
  progress.visibility=View.VISIBLE;progress.progress=0;progressText.text="Metadata: $metadata"
  try{open().use{out->src.inputStream().use{input->val buffer=ByteArray(64*1024);var copied=0L;val total=src.length().coerceAtLeast(1L);while(true){val n=input.read(buffer);if(n<0)break;out.write(buffer,0,n);copied+=n;progress.progress=((copied*100/total).coerceIn(0,100)).toInt()};out.flush()}};progressText.text="Export complete";dismiss()}
  catch(e:Exception){progressText.text="Export failed; incomplete destination was not promoted";error("Export failed: ${e.message}")}
 }
 private fun error(s:String){android.app.AlertDialog.Builder(requireContext()).setMessage(s).setPositiveButton("OK",null).show()}
 companion object{private const val KEY_PATH="export.path";fun newInstance(path:String)=ExportSheet().apply{arguments=Bundle().apply{putString(KEY_PATH,path)}}}
}
