package com.alinor.sqrecorder.ui
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
class BackupRestoreActivity:Activity(){
 private lateinit var status:TextView
 private val create=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){r->if(r.resultCode==RESULT_OK)r.data?.data?.let(::backup)}
 private val open=registerForActivityResult(ActivityResultContracts.StartActivityForResult()){r->if(r.resultCode==RESULT_OK)r.data?.data?.let(::restore)}
 override fun onCreate(s:Bundle?){super.onCreate(s);val root=LinearLayout(this).apply{orientation=1;setPadding(24,24,24,24)};status=TextView(this);root.addView(status)
 root.addView(Button(this).apply{text="Create backup";setOnClickListener{create.launch(Intent(Intent.ACTION_CREATE_DOCUMENT).setType("application/zip").putExtra(Intent.EXTRA_TITLE,"sqrecorder-backup.zip"))}})
 root.addView(Button(this).apply{text="Restore backup";setOnClickListener{open.launch(Intent(Intent.ACTION_OPEN_DOCUMENT).setType("application/zip").addCategory(Intent.CATEGORY_OPENABLE))}});setContentView(root)}
 private fun backup(uri:Uri){try{val files=File(filesDir,"recordings");contentResolver.openOutputStream(uri)?.use{raw->ZipOutputStream(raw).use{zip->if(files.exists())files.walkTopDown().filter{it.isFile}.forEach{f->zip.putNextEntry(ZipEntry("recordings/"+f.relativeTo(files).path));f.inputStream().use{it.copyTo(zip)};zip.closeEntry()}}}};status.text="Backup archive written"}catch(e:Exception){status.text="Backup failed: ${e.message}"}}
 private fun restore(uri:Uri){val stage=File(cacheDir,"restore-${System.nanoTime()}");try{require(stage.mkdirs());var total=0L;ZipInputStream(contentResolver.openInputStream(uri)?:error("Backup stream unavailable")).use{zip->while(true){val entry=zip.nextEntry?:break;val name=entry.name.replace('\\','/');require(!name.startsWith("/")&&!name.split('/').contains("..")&&name.startsWith("recordings/")){"Unsafe archive path"};if(entry.isDirectory)continue;val out=File(stage,name.removePrefix("recordings/"));require(out.canonicalPath.startsWith(stage.canonicalPath+File.separator));out.parentFile?.mkdirs();out.outputStream().use{sink->val buffer=ByteArray(32768);while(true){val n=zip.read(buffer);if(n<0)break;total+=n;require(total<=512L*1024*1024){"Backup exceeds 512 MiB restore limit"};sink.write(buffer,0,n)}};zip.closeEntry()}}
 val target=File(filesDir,"recordings");require(target.exists()||target.mkdirs());stage.walkTopDown().filter{it.isFile}.forEach{f->val dest=File(target,f.relativeTo(stage).path);dest.parentFile?.mkdirs();require(!dest.exists()){"Restore refuses overwrite: ${dest.name}"};check(f.renameTo(dest)||f.copyTo(dest).exists())};status.text="Restore staged and validated; files imported without overwrite"
 }catch(e:Exception){status.text="Restore rejected; staged data retained for inspection: ${e.message}"}}
}