package com.alinor.sqrecorder.ui.library

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alinor.sqrecorder.ui.player.PlayerActivity
import java.io.File
import java.text.DateFormat
import java.util.Date
import java.util.Locale

/** Private recording browser. Encrypted SQVE files are marked locked, never treated as plaintext. */
class LibraryFragment : Fragment() {
    private lateinit var model: LibraryViewModel
    private lateinit var adapter: RecordingAdapter
    private lateinit var query: EditText
    private lateinit var sort: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        model = ViewModelProvider(this, LibraryViewModel.Factory(requireContext().filesDir)).get(LibraryViewModel::class.java)
    }

    override fun onCreateView(inflater: android.view.LayoutInflater, container: ViewGroup?, state: Bundle?): View {
        val root = LinearLayout(requireContext()).apply { orientation = LinearLayout.VERTICAL; setPadding(16, 12, 16, 8) }
        query = EditText(requireContext()).apply { hint = "Search recordings"; singleLine = true }
        sort = Spinner(requireContext()).apply {
            adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item,
                listOf("Newest first", "Oldest first", "Name A–Z", "Largest first"))
        }
        root.addView(query, LinearLayout.LayoutParams(-1, -2))
        root.addView(sort, LinearLayout.LayoutParams(-1, -2))
        val list = RecyclerView(requireContext()).apply { layoutManager = LinearLayoutManager(context); setHasFixedSize(true) }
        adapter = RecordingAdapter { recording ->
            startActivity(PlayerActivity.intent(requireContext(), recording.file.absolutePath, recording.file.name))
        }
        list.adapter = adapter
        root.addView(list, LinearLayout.LayoutParams(-1, 0, 1f))
        query.addTextChangedListener(SimpleTextWatcher { model.setQuery(it) })
        sort.onItemSelectedListener = SimpleItemSelectedListener { model.setSort(it) }
        model.recordings.observe(viewLifecycleOwner) { adapter.submit(it) }
        return root
    }
}

data class LibraryRecording(val file: File, val modified: Long, val bytes: Long) {
    val displayName: String get() = file.nameWithoutExtension.replace('_', ' ')
}

class LibraryViewModel(private val root: File) : ViewModel() {
    private val all = MutableLiveData<List<LibraryRecording>>(emptyList())
    private val _recordings = MutableLiveData<List<LibraryRecording>>(emptyList())
    val recordings: LiveData<List<LibraryRecording>> = _recordings
    private var query = ""
    private var sortMode = 0

    init { refresh() }
    fun refresh() {
        val dir = File(root, "recordings")
        val files = dir.listFiles()?.filter { it.isFile && (it.extension.equals("sqve", true) || it.extension.equals("wav", true) || it.extension.equals("m4a", true)) }
            .orEmpty().map { LibraryRecording(it, it.lastModified(), it.length()) }
        all.value = files
        applyFilter()
    }
    fun setQuery(value: String) { query = value.trim().lowercase(Locale.ROOT); applyFilter() }
    fun setSort(value: Int) { sortMode = value; applyFilter() }
    private fun applyFilter() {
        val result = all.value.orEmpty().filter { it.file.name.lowercase(Locale.ROOT).contains(query) }
        _recordings.value = when (sortMode) {
            1 -> result.sortedBy { it.modified }
            2 -> result.sortedBy { it.displayName.lowercase(Locale.ROOT) }
            3 -> result.sortedByDescending { it.bytes }
            else -> result.sortedByDescending { it.modified }
        }
    }
    class Factory(private val root: File) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T = LibraryViewModel(root) as T
    }
}

private class RecordingAdapter(private val click: (LibraryRecording) -> Unit) : RecyclerView.Adapter<RecordingAdapter.Holder>() {
    private var rows: List<LibraryRecording> = emptyList()
    fun submit(items: List<LibraryRecording>) { rows = items; notifyDataSetChanged() }
    override fun getItemCount() = rows.size
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val text = TextView(parent.context).apply { textSize = 16f; setPadding(12, 16, 12, 16) }
        return Holder(text)
    }
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val row = rows[position]
        holder.text.text = "${row.displayName}\n${DateFormat.getDateTimeInstance().format(Date(row.modified))} • ${row.bytes / 1024} KB" +
            if (row.file.extension.equals("sqve", true)) "\nEncrypted • authentication required" else ""
        holder.itemView.setOnClickListener { click(row) }
    }
    class Holder(val text: TextView) : RecyclerView.ViewHolder(text)
}
private class SimpleTextWatcher(private val changed: (String) -> Unit) : android.text.TextWatcher {
    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { changed(s?.toString().orEmpty()) }
    override fun afterTextChanged(s: android.text.Editable?) = Unit
}
private class SimpleItemSelectedListener(private val selected: (Int) -> Unit) : android.widget.AdapterView.OnItemSelectedListener {
    override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) { selected(position) }
    override fun onNothingSelected(parent: android.widget.AdapterView<*>?) = Unit
}
