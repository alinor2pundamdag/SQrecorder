package com.alinor.sqrecorder.ui.library
import android.os.Bundle
import android.widget.FrameLayout
import androidx.fragment.app.FragmentActivity
import com.alinor.sqrecorder.data.RecordingRepository
import com.alinor.sqrecorder.ui.LibraryDataSource
import com.alinor.sqrecorder.ui.LibraryRecording
import com.alinor.sqrecorder.ui.LibraryRepositoryHost
import kotlinx.coroutines.flow.map
class LibraryActivity:FragmentActivity(),LibraryRepositoryHost{
 private val repository by lazy{RecordingRepository(applicationContext)}
 override val libraryDataSource:LibraryDataSource=object:LibraryDataSource{
  override fun recordings()=repository.getRecordings().map{rows->rows.map{r->LibraryRecording(r.id.toString(),r.title,r.filePath,r.durationMs,r.createdAt,r.sizeBytes)}}
  override suspend fun delete(id:String){val key=id.toLongOrNull()?:throw IllegalArgumentException("Invalid recording ID");check(repository.deleteRecording(key)){"Recording does not exist"}}
 }
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val frame=FrameLayout(this).apply{id=android.view.View.generateViewId()};setContentView(frame)
  if(savedInstanceState==null)supportFragmentManager.beginTransaction().replace(frame.id,LibraryFragment()).commit()}
}