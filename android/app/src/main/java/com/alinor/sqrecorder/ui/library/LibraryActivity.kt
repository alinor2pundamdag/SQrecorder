package com.alinor.sqrecorder.ui.library
import androidx.fragment.app.FragmentActivity
import android.os.Bundle
import android.widget.FrameLayout
class LibraryActivity: FragmentActivity() {
 override fun onCreate(savedInstanceState:Bundle?) {
  super.onCreate(savedInstanceState)
  val frame=FrameLayout(this).apply { id=android.view.View.generateViewId() }; setContentView(frame)
  if(savedInstanceState==null) supportFragmentManager.beginTransaction().replace(frame.id,LibraryFragment()).commit()
 }
}
