package com.alinor.sqrecorder.ui
import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alinor.sqrecorder.R
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date

interface LibraryRepositoryHost { val libraryDataSource: LibraryDataSource }
interface LibraryDataSource { fun recordings(): Flow<List<LibraryRecording>>; suspend fun delete(id: String) }
data class LibraryRecording(val id:String,val title:String,val filePath:String,val durationMs:Long,val createdAt:Long,val sizeBytes:Long,val tags:Set<String> = emptySet(),val transcriptText:String?=null)
class LibraryViewModel(private val source:LibraryDataSource):ViewModel(){
 private val mutableItems=MutableStateFlow<List<LibraryRecording>>(emptyList());val items=mutableItems.asStateFlow()
 init{viewModelScope.launch{source.recordings().collect{mutableItems.value=it}}}
 fun delete(id:String)=viewModelScope.launch{runCatching{source.delete(id)}}
}
class LibraryFragment:Fragment(){
 private lateinit var model:LibraryViewModel;private lateinit var adapter:RecordingAdapter;private lateinit var empty:TextView
 private var query="";private var sortIndex=0
 override fun onCreateView(inflater:LayoutInflater,parent:ViewGroup?,state:Bundle?):View{
  val host=requireActivity() as? LibraryRepositoryHost?:error("LibraryActivity must provide LibraryRepositoryHost")
  model=ViewModelProvider(this,object:ViewModelProvider.Factory{@Suppress("UNCHECKED_CAST") override fun <T:ViewModel> create(type:Class<T>):T=LibraryViewModel(host.libraryDataSource) as T})[LibraryViewModel::class.java]
  val root=inflater.inflate(R.layout.fragment_library,parent,false);val search=root.findViewById<TextInputEditText>(R.id.library_search)
  val sort=root.findViewById<Spinner>(R.id.library_sort);empty=root.findViewById(R.id.library_empty)
  adapter=RecordingAdapter(requireContext(),::confirmDelete);val list=root.findViewById<RecyclerView>(R.id.library_list);list.layoutManager=LinearLayoutManager(requireContext());list.adapter=adapter
  sort.adapter=ArrayAdapter(requireContext(),android.R.layout.simple_spinner_dropdown_item,listOf("Date · newest","Date · oldest","Duration · longest","Size · largest"))
  sort.onItemSelectedListener=object:android.widget.AdapterView.OnItemSelectedListener{override fun onItemSelected(p:android.widget.AdapterView<*>?,v:View?,i:Int,id:Long){sortIndex=i;render(model.items.value)};override fun onNothingSelected(p:android.widget.AdapterView<*>?){}}
  search.addTextChangedListener(object:android.text.TextWatcher{override fun beforeTextChanged(s:CharSequence?,a:Int,c:Int,d:Int)=Unit;override fun onTextChanged(s:CharSequence?,a:Int,b:Int,c:Int){query=s?.toString()?.trim().orEmpty();render(model.items.value)};override fun afterTextChanged(s:android.text.Editable?)=Unit})
  viewLifecycleOwner.lifecycleScope.launch{model.items.collect(::render)};return root
 }
 private fun render(items:List<LibraryRecording>){val filtered=items.filter{it.title.contains(query,true)};val rows=when(sortIndex){1->filtered.sortedBy{it.createdAt};2->filtered.sortedByDescending{it.durationMs};3->filtered.sortedByDescending{it.sizeBytes};else->filtered.sortedByDescending{it.createdAt}}
 adapter.submit(rows);empty.visibility=if(rows.isEmpty())View.VISIBLE else View.GONE;empty.text=if(items.isEmpty())"No recordings yet" else "No recordings match “$query”"}
 private fun confirmDelete(item:LibraryRecording){AlertDialog.Builder(requireContext()).setTitle("Delete recording?").setMessage("Delete “${item.title}”? This cannot be undone.").setNegativeButton("Cancel",null).setPositiveButton("Delete"){_,_->model.delete(item.id)}.show()}
 private class RecordingAdapter(private val context:android.content.Context,private val delete:(LibraryRecording)->Unit):RecyclerView.Adapter<RecordingAdapter.Holder>(){
  private var rows:List<LibraryRecording> = emptyList();fun submit(items:List<LibraryRecording>){rows=items;notifyDataSetChanged()}
  override fun getItemCount()=rows.size
  override fun onCreateViewHolder(parent:ViewGroup,type:Int):Holder{val card=com.google.android.material.card.MaterialCardView(context).apply{radius=18f;cardElevation=1f;useCompatPadding=true;addView(TextView(context).apply{setPadding(18,14,18,14);textSize=16f})};return Holder(card,card.getChildAt(0) as TextView)}
  override fun onBindViewHolder(holder:Holder,position:Int){val item=rows[position];holder.label.text="${item.title}\n${DateFormat.getDateTimeInstance().format(Date(item.createdAt))} · ${item.durationMs/1000}s · ${item.sizeBytes/1024} KB"
   holder.itemView.setOnClickListener{context.startActivity(PlayerActivity.intent(context,item.filePath,item.title))}
   holder.itemView.setOnLongClickListener{delete(item);true};holder.itemView.contentDescription="Play ${item.title}; long press to delete"}
  class Holder(view:View,val label:TextView):RecyclerView.ViewHolder(view)
 }
}