package com.alinor.sqrecorder.ui

import android.app.AlertDialog
import android.os.Bundle
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Activity adapter delegates operations to the shared:data LibraryRepository. */
public interface LibraryRepositoryHost { public val libraryDataSource: LibraryDataSource }
public interface LibraryDataSource {
    public fun recordings(): Flow<List<LibraryRecording>>
    public suspend fun delete(id: String)
}
public data class LibraryRecording(
    val id: String, val title: String, val filePath: String, val durationMs: Long,
    val createdAt: Long, val sizeBytes: Long, val tags: Set<String> = emptySet(),
    /** Optional persisted transcript metadata/text supplied by the repository; never infer from filenames. */
    val transcriptText: String? = null,
)

public class LibraryViewModel(private val source: LibraryDataSource) : ViewModel() {
    private val _items = MutableStateFlow<List<LibraryRecording>>(emptyList())
    public val items = _items.asStateFlow()
    init { viewModelScope.launch { source.recordings().collect { _items.value = it } } }
    public fun delete(id: String) = viewModelScope.launch { source.delete(id) }
}

public class LibraryFragment : Fragment() {
    private lateinit var adapter: RecordingAdapter
    private lateinit var model: LibraryViewModel
    private var query = ""
    private var newestFirst = true
    private var longestFirst = false
    private var dateWindowMs = 0L
    private var tagFilter = ""

    override fun onCreateView(inflater: android.view.LayoutInflater, parent: ViewGroup?, state: Bundle?): android.view.View {
        val host = requireActivity() as? LibraryRepositoryHost
            ?: error("Activity must implement LibraryRepositoryHost and connect LibraryRepository")
        model = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(type: Class<T>): T = LibraryViewModel(host.libraryDataSource) as T
        })[LibraryViewModel::class.java]
        val context = requireContext()
        val root = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL; setPadding(16, 16, 16, 8) }
        val search = EditText(context).apply { hint = "Search recordings"; setSingleLine(true) }
        root.addView(search, LinearLayout.LayoutParams(-1, -2))
        val filters = LinearLayout(context).apply { orientation = LinearLayout.HORIZONTAL }
        filters.addView(android.widget.Button(context).apply {
            text = "Date: all"
            setOnClickListener {
                dateWindowMs = when (dateWindowMs) { 0L -> 7L*24*60*60*1000; 7L*24*60*60*1000 -> 30L*24*60*60*1000; else -> 0L }
                text = when(dateWindowMs){0L->"Date: all";7L*24*60*60*1000->"Date: 7 days";else->"Date: 30 days"}
                render(model.items.value)
            }
        }, LinearLayout.LayoutParams(0,-2,1f))
        filters.addView(android.widget.Button(context).apply {
            text = "Sort: newest"
            setOnClickListener { longestFirst = !longestFirst; newestFirst = !newestFirst; text = if(longestFirst) "Sort: duration" else if(newestFirst) "Sort: newest" else "Sort: oldest"; render(model.items.value) }
        }, LinearLayout.LayoutParams(0,-2,1f))
        root.addView(filters, LinearLayout.LayoutParams(-1,-2))
        val tags = EditText(context).apply { hint = "Filter by tag"; setSingleLine(true) }
        root.addView(tags, LinearLayout.LayoutParams(-1,-2))
        tags.addTextChangedListener(object: android.text.TextWatcher {
            override fun beforeTextChanged(s:CharSequence?,start:Int,count:Int,after:Int)=Unit
            override fun onTextChanged(s:CharSequence?,start:Int,before:Int,count:Int){tagFilter=s?.toString().orEmpty();render(model.items.value)}
            override fun afterTextChanged(s:android.text.Editable?)=Unit
        })
        val list = RecyclerView(context).apply { layoutManager = LinearLayoutManager(context) }
        adapter = RecordingAdapter(::confirmDelete)
        list.adapter = adapter
        root.addView(list, LinearLayout.LayoutParams(-1, 0, 1f))
        search.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { query = s?.toString().orEmpty(); render(model.items.value) }
            override fun afterTextChanged(s: android.text.Editable?) = Unit
        })
        viewLifecycleOwner.lifecycleScope.launch { model.items.collect { render(it) } }
        return root
    }

    private fun render(items: List<LibraryRecording>) {
        val now = System.currentTimeMillis()
        val filtered = items.filter { item ->
            (item.title.contains(query, ignoreCase = true) || item.filePath.contains(query, ignoreCase = true)) &&
                (dateWindowMs == 0L || item.createdAt >= now - dateWindowMs) &&
                (tagFilter.isBlank() || item.tags.any { it.contains(tagFilter.trim(), ignoreCase = true) })
        }
        adapter.submit(when {
            longestFirst -> filtered.sortedByDescending { it.durationMs }
            newestFirst -> filtered.sortedByDescending { it.createdAt }
            else -> filtered.sortedBy { it.createdAt }
        })
    }

    private fun confirmDelete(item: LibraryRecording) {
        AlertDialog.Builder(requireContext()).setTitle("Delete recording?")
            .setMessage("Delete " + item.title + " from the library? This action cannot be undone.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ -> model.delete(item.id) }.show()
    }

    private class RecordingAdapter(private val delete: (LibraryRecording) -> Unit) : RecyclerView.Adapter<RecordingAdapter.Holder>() {
        private var rows: List<LibraryRecording> = emptyList()
        fun submit(value: List<LibraryRecording>) { rows = value; notifyDataSetChanged() }
        override fun getItemCount() = rows.size
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            Holder(TextView(parent.context).apply { setPadding(16, 14, 16, 14); textSize = 16f })
        override fun onBindViewHolder(holder: Holder, position: Int) {
            val item = rows[position]
            val badge = if (!item.transcriptText.isNullOrBlank()) "  •  Transcribed" else ""
            holder.label.text = item.title + badge + "\n" + (item.durationMs / 1000) + "s • " + (item.sizeBytes / 1024) + " KB"
            holder.itemView.setOnLongClickListener { delete(item); true }
        }
        class Holder(val label: TextView) : RecyclerView.ViewHolder(label)
    }
}
