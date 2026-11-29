package com.alinor.sqrecorder.ui.library
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
/** Compatibility entry point delegates to the canonical library implementation. */
class LibraryFragment:Fragment(){
 override fun onCreateView(inflater:android.view.LayoutInflater,container:ViewGroup?,state:Bundle?):View{
  val host=android.widget.FrameLayout(requireContext()).apply{id=View.generateViewId()}
  if(state==null)childFragmentManager.beginTransaction().replace(host.id,com.alinor.sqrecorder.ui.LibraryFragment()).commit()
  return host
 }
}
