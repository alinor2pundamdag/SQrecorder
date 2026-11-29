package com.alinor.sqrecorder.ui

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import java.io.File
import java.text.DateFormat
import java.util.Date
import java.util.Locale

/** Private recording library. SQVE entries are listed as locked metadata, never decoded as audio. */
class LibraryFragment : Fragment() {
 private lateinit var list: RecyclerView
 private lateinit var adapter: RecordingAdapter
 private lateinit var empty: TextView
 private var all: List<RecordingRow> = emptyList()
 private var query = ""
 private var folder = "All folders"
 private var tag = "All tags"
 private var sort = Sort.DATE_DESC
 private var layoutMode = LayoutMode.CARDS

 override fun onCreateView(inflater: android.view.LayoutInflater, parent: ViewGroup?, state: Bundle?): View {
  val context=requireContext()
  val root=LinearLayout(context).apply{orientation=LinearLayout.VERTICAL;setPadding(16,12,16,8)}
  val search=EditText(context).apply{hint="Search recordings";setSingleLine(true)}
  root.addView(search,LinearLayout.LayoutParams(-1,-2))
  val filters=LinearLayout(context).apply{orientation=LinearLayout.HORIZONTAL}
  val folderSpinner=Spinner(context); val tagSpinner=Spinner(context); val sortSpinner=Spinner(context)
  fun spinner(s:Spinner,items:List<String>){s.adapter=ArrayAdapter(context,android.R.layout.simple_spinner_dropdown_item,items)}
  spinner(folderSpinner,listOf("All folders"));spinner(tagSpinner,listOf("All tags"))
  spinner(sortSpinner,listOf("Newest","Oldest","Duration","Name A–Z"))
  filters.addView(folderSpinner,LinearLayout.LayoutParams(0,-2,1f));filters.addView(tagSpinner,LinearLayout.LayoutParams(0,-2,1f));filters.addView(sortSpinner,LinearLayout.LayoutParams(0,-2,1f))
  root.addView(filters)
  val modes=RadioGroup(context).apply{orientation=RadioGroup.HORIZONTAL}
  val modeIds=LayoutMode.entries.map{mode->RadioButton(context).apply{text=mode.label;id=View.generateViewId();tag=mode}.also{modes.addView(it)}}
  modes.check(modeIds.first().id);root.addView(modes)
  list=RecyclerView(context);adapter=RecordingAdapter{row->startActivity(PlayerActivity.intent(context,row.file.absolutePath,row.title))}
  list.adapter=adapter;root.addView(list,LinearLayout.LayoutParams(-1,0,1f))
  empty=TextView(context).apply{text="No recordings yet";textSize=18f;gravity=android.view.Gravity.CENTER;visibility=View.GONE}
  root.addView(empty,LinearLayout.LayoutParams(-1,0,1f))
  search.addTextChangedListener(object:android.text.TextWatcher{
   override fun beforeTextChanged(s:CharSequence?,start:Int,count:Int,after:Int){}
   override fun onTextChanged(s:CharSequence?,start:Int,before:Int,count:Int){query=s?.toString().orEmpty();render()}
   override fun afterTextChanged(s:android.text.Editable?){}
  })
  folderSpinner.onItemSelectedListener=selection{folder=it;render()}
  tagSpinner.onItemSelectedListener=selection{tag=it;render()}
  sortSpinner.onItemSelectedListener=object:android.widget.AdapterView.OnItemSelectedListener{
   override fun onItemSelected(p:android.widget.AdapterView<*>?,v:View?,position:Int,id:Long){sort=Sort.entries[position];render()}
   override fun onNothingSelected(p:android.widget.AdapterView<*>?){}
  }
  modes.setOnCheckedChangeListener{group,id->layoutMode=group.findViewById<RadioButton>(id)?.tag as? LayoutMode?:LayoutMode.CARDS;adapter.mode=layoutMode;render()}
  refresh()
  return root
 }
 override fun onResume(){super.onResume();if(::list.isInitialized)refresh()}
 private fun refresh(){
  val dir=File(requireContext().filesDir,"recordings")
  all=dir.listFiles()?.filter{it.isFile&&it.extension.lowercase(Locale.ROOT) in setOf("sqve","wav","m4a","flac")}
   .orEmpty().map{RecordingRow(it,it.lastModified(),it.length(),it.parentFile?.name.orEmpty(),it.nameWithoutExtension.substringAfterLast('_',"General"))}
  val folders=listOf("All folders")+all.map{it.folder}.distinct().sorted()
  val tags=listOf("All tags")+all.map{it.tag}.distinct().sorted()
  (view as? LinearLayout)?.let{root->(root.getChildAt(1) as? LinearLayout)?.let{row->
   (row.getChildAt(0) as? Spinner)?.let{setItems(it,folders,folder)}
   (row.getChildAt(1) as? Spinner)?.let{setItems(it,tags,tag)}
  }}
  render()
 }
 private fun setItems(s:Spinner,items:List<String>,selected:String){s.adapter=ArrayAdapter(requireContext(),android.R.layout.simple_spinner_dropdown_item,items);s.setSelection(items.indexOf(selected).coerceAtLeast(0),false)}
 private fun render(){
  val filtered=all.filter{it.title.contains(query,true)||it.file.name.contains(query,true)}
   .filter{folder=="All folders"||it.folder==folder}.filter{tag=="All tags"||it.tag==tag}
  val sorted=when(sort){Sort.DATE_DESC->filtered.sortedByDescending{it.modified};Sort.DATE_ASC->filtered.sortedBy{it.modified};Sort.DURATION->filtered.sortedBy{it.durationMs};Sort.NAME->filtered.sortedBy{it.title.lowercase(Locale.ROOT)}}
  adapter.submit(sorted);empty.visibility=if(sorted.isEmpty())View.VISIBLE else View.GONE;list.visibility=if(sorted.isEmpty())View.GONE else View.VISIBLE
 }
 private fun selection(changed:(String)->Unit)=object:android.widget.AdapterView.OnItemSelectedListener{
  override fun onItemSelected(p:android.widget.AdapterView<*>?,v:View?,position:Int,id:Long){changed(p?.getItemAtPosition(position)?.toString().orEmpty())}
  override fun onNothingSelected(p:android.widget.AdapterView<*>?){}
 }
 private data class RecordingRow(val file:File,val modified:Long,val durationMs:Long,val folder:String,val tag:String){
  val title get()=file.nameWithoutExtension.replace('_',' ')
 }
 private enum class Sort{DATE_DESC,DATE_ASC,DURATION,NAME}
 private enum class LayoutMode(val label:String){CARDS("Cards"),TABLE("Table"),TIMELINE("Timeline")}
 private class RecordingAdapter(private val click:(RecordingRow)->Unit):RecyclerView.Adapter<RecordingAdapter.Holder>(){
  private var rows=emptyList<RecordingRow>();var mode=LayoutMode.CARDS
  fun submit(value:List<RecordingRow>){rows=value;notifyDataSetChanged()}
  override fun getItemCount()=rows.size
  override fun onCreateViewHolder(parent:ViewGroup,type:Int)=Holder(TextView(parent.context).apply{setPadding(14,12,14,12);textSize=16f})
  override fun onBindViewHolder(holder:Holder,position:Int){val r=rows[position];holder.text.text=when(mode){
   LayoutMode.CARDS->"▣  ${r.title}\n${DateFormat.getDateTimeInstance().format(Date(r.modified))} • ${r.file.length()/1024} KB\n${r.folder}  ·  #${r.tag}"
   LayoutMode.TABLE->"${r.title}     ${DateFormat.getDateInstance().format(Date(r.modified))}     ${r.file.length()/1024} KB"
   LayoutMode.TIMELINE->"${DateFormat.getDateInstance().format(Date(r.modified))}\n●  ${r.title}  ·  ${r.folder}"
  }+if(r.file.extension.equals("sqve",true))"\n🔒 Encrypted — authentication required" else "";holder.itemView.setOnClickListener{click(r)}}
  class Holder(val text:TextView):RecyclerView.ViewHolder(text)
 }
}
