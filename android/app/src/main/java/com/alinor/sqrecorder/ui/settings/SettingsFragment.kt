package com.alinor.sqrecorder.ui.settings

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alinor.sqrecorder.R
import com.alinor.sqrecorder.settings.*
import kotlinx.coroutines.launch

class SettingsFragment : Fragment(R.layout.fragment_settings) {
    private lateinit var model: SettingsViewModel
    private lateinit var adapter: SettingsAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        model = ViewModelProvider(this, object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                SettingsViewModel(SettingsRepository(requireContext().applicationContext)) as T
        })[SettingsViewModel::class.java]

        val error = view.findViewById<TextView>(R.id.settings_error)
        val list = view.findViewById<RecyclerView>(R.id.settings_list)
        list.layoutManager = LinearLayoutManager(requireContext())
        adapter = SettingsAdapter { id, value -> model.setInput(id, value) }
        list.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            model.uiState.collect { state ->
                error.text = state.errorMessage.orEmpty()
                state.snapshot?.let(adapter::submit)
            }
        }
    }

    private class SettingsAdapter(
        private val change: (SettingId, String) -> Unit,
    ) : RecyclerView.Adapter<SettingsAdapter.Holder>() {
        private sealed interface Row {
            data class Header(val category: SettingCategory) : Row
            data class Setting(val spec: SettingSpec<out Any>) : Row
        }

        private var rows: List<Row> = emptyList()
        private var snapshot: SettingsState? = null

        fun submit(state: SettingsState) {
            snapshot = state
            rows = SettingCategory.entries.flatMap { category ->
                listOf(Row.Header(category)) + SettingsSchema.byCategory.getValue(category).map { Row.Setting(it) }
            }
            notifyDataSetChanged()
        }

        override fun getItemCount() = rows.size
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder =
            Holder(LinearLayout(parent.context).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(16, 8, 16, 8)
            })

        override fun onBindViewHolder(holder: Holder, position: Int) {
            val root = holder.root
            root.removeAllViews()
            when (val row = rows[position]) {
                is Row.Header -> root.addView(TextView(root.context).apply {
                    text = row.category.name.lowercase().replaceFirstChar(Char::uppercase)
                    textSize = 19f
                    setTypeface(typeface, android.graphics.Typeface.BOLD)
                    setPadding(4, 16, 4, 8)
                })
                is Row.Setting -> bindSetting(root, row.spec)
            }
        }

        private fun bindSetting(root: LinearLayout, spec: SettingSpec<out Any>) {
            val context = root.context
            val title = TextView(context).apply {
                text = spec.id.name.lowercase().replace('_', ' ').replaceFirstChar(Char::uppercase)
                textSize = 15f
                setPadding(4, 6, 4, 4)
            }
            root.addView(title)
            val current = snapshot
            when (spec) {
                is BooleanSetting -> root.addView(Switch(context).apply {
                    isChecked = current?.get(spec) ?: spec.defaultValue
                    contentDescription = title.text.toString()
                    setOnCheckedChangeListener { _, checked -> change(spec.id, checked.toString()) }
                })
                is ChoiceSetting -> {
                    val options = spec.choices.toList()
                    val initial = current?.get(spec) ?: spec.defaultValue
                    root.addView(Spinner(context).apply {
                        adapter = ArrayAdapter(context, android.R.layout.simple_spinner_dropdown_item, options)
                        setSelection(options.indexOf(initial).coerceAtLeast(0))
                        onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
                            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) = Unit
                            override fun onItemSelected(parent: android.widget.AdapterView<*>?, child: View?, index: Int, id: Long) {
                                options.getOrNull(index)?.takeIf { it != initial }?.let { change(spec.id, it) }
                            }
                        }
                    })
                }
                is IntSetting, is DoubleSetting, is TextSetting -> root.addView(EditText(context).apply {
                    val initial = when (spec) {
                        is IntSetting -> (current?.get(spec) ?: spec.defaultValue).toString()
                        is DoubleSetting -> (current?.get(spec) ?: spec.defaultValue).toString()
                        is TextSetting -> current?.get(spec) ?: spec.defaultValue
                        else -> ""
                    }
                    setText(initial)
                    inputType = when (spec) {
                        is IntSetting -> android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_SIGNED
                        is DoubleSetting -> android.text.InputType.TYPE_CLASS_NUMBER or android.text.InputType.TYPE_NUMBER_FLAG_SIGNED or android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
                        else -> android.text.InputType.TYPE_CLASS_TEXT
                    }
                    setSingleLine(true)
                    setOnFocusChangeListener { _, focused -> if (!focused) change(spec.id, text.toString()) }
                    setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_DONE)
                })
            }
        }

        class Holder(val root: LinearLayout) : RecyclerView.ViewHolder(root)
    }
}
