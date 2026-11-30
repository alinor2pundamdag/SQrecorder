package com.alinor.sqrecorder.processing
import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
/** URI-based SAF/cloud-provider backup. Restore validates and stages before publishing without overwrites. */
class BackupRestoreManager(context:Context,private val maxBytes:Long=512L*1024*1024){
 private val app=context.applicationContext;private val root get()=File(app.filesDir,"recordings").canonicalFile
 suspend fun export(uri:Uri):Result<Long> = withContext(Dispatchers.IO){runCatching{
  val stream=app.contentResolver.openOutputStream(uri)?:error("Backup output unavailable");var bytes=0L
  ZipOutputStream(stream).use{zip->if(root.exists())root.walkTopDown().filter{it.isFile}.forEach{file->
   val name=file.relativeTo(root).invariantSeparatorsPath;require(name.isNotBlank()&&!name.startsWith("../"));zip.putNextEntry(ZipEntry("recordings/"+name));file.inputStream().use{bytes+=it.copyTo(zip)};zip.closeEntry()
  }};bytes
 }}
 suspend fun restore(uri:Uri):Result<Int> = withContext(Dispatchers.IO){runCatching{
  val stage=File(app.cacheDir,"sqrestore-"+UUID.randomUUID());check(stage.mkdirs());val staged=mutableListOf<File>();var total=0L
  try{
   val source=app.contentResolver.openInputStream(uri)?:error("Backup input unavailable")
   ZipInputStream(source).use{zip->while(true){val e=zip.nextEntry?:break;val name=e.name.replace('\\','/')
    require(!name.startsWith("/")&&name.split('/').none{it==".."}&&name.startsWith("recordings/")){"Unsafe archive entry"}
    if(!e.isDirectory){val f=File(stage,name.removePrefix("recordings/"));require(f.canonicalPath.startsWith(stage.canonicalPath+File.separator));f.parentFile?.mkdirs()
     f.outputStream().use{out->val buf=ByteArray(16384);while(true){val n=zip.read(buf);if(n<0)break;total+=n;require(total<=maxBytes){"Backup size limit exceeded"};out.write(buf,0,n)}};staged+=f};zip.closeEntry()
   }}
   check(root.exists()||root.mkdirs());val dest=staged.map{File(root,it.relativeTo(stage).path).canonicalFile}
   require(dest.all{it.path.startsWith(root.path+File.separator)&&!it.exists()}){"Restore conflict or invalid destination"}
   val published=mutableListOf<File>();try{staged.zip(dest).forEach{(s,d)->d.parentFile?.mkdirs();check(s.renameTo(d)){"Atomic publish failed: "+d.name};published+=d}}catch(t:Throwable){published.forEach{it.delete()};throw t};published.size
  }finally{stage.deleteRecursively()}
 }}
}