package com.alinor.sqrecorder.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SettingsUiState(
    val snapshot: SettingsState? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
)

/** UI-facing coordinator. Parsing and schema validation happen before DataStore writes. */
class SettingsViewModel(
    private val repository: SettingsRepository,
) : ViewModel() {
    private val mutableState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = mutableState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeSettings()
                .catch { failure ->
                    mutableState.update {
                        it.copy(isLoading = false, errorMessage = failure.message ?: "Unable to read settings")
                    }
                }
                .collect { snapshot ->
                    mutableState.value = SettingsUiState(snapshot = snapshot, isLoading = false)
                }
        }
    }

    fun setBoolean(id: SettingId, value: Boolean) = save(id, value.toString())

    fun setChoice(id: SettingId, value: String) = save(id, value)

    fun setInput(id: SettingId, value: String) = save(id, value)

    fun reset(id: SettingId) {
        val spec = SettingsSchema.byId[id] ?: return
        viewModelScope.launch {
            runCatching { repository.reset(spec) }
                .onFailure { failure ->
                    mutableState.update { it.copy(errorMessage = failure.message ?: "Unable to reset setting") }
                }
        }
    }

    private fun save(id: SettingId, raw: String) {
        val spec = SettingsSchema.byId[id]
        if (spec == null) {
            mutableState.update { it.copy(errorMessage = "Unknown setting: $id") }
            return
        }
        val parsed: Any? = when (spec) {
            is BooleanSetting -> raw.toBooleanStrictOrNull()
            is IntSetting -> raw.toIntOrNull()
            is DoubleSetting -> raw.toDoubleOrNull()?.takeIf { it.isFinite() }
            is TextSetting -> raw
            is ChoiceSetting -> raw
        }
        if (parsed == null || !isValid(spec, parsed)) {
            mutableState.update { it.copy(errorMessage = "Invalid value for ${id.name.lowercase().replace('_', ' ')}") }
            return
        }

        viewModelScope.launch {
            runCatching { persist(spec, parsed) }
                .onFailure { failure ->
                    mutableState.update { it.copy(errorMessage = failure.message ?: "Unable to save setting") }
                }
                .onSuccess {
                    mutableState.update { it.copy(errorMessage = null) }
                }
        }
    }

    private fun isValid(spec: SettingSpec<*>, value: Any): Boolean = when (spec) {
        is BooleanSetting -> spec.validate(value as Boolean)
        is IntSetting -> spec.validate(value as Int)
        is DoubleSetting -> spec.validate(value as Double)
        is TextSetting -> spec.validate(value as String)
        is ChoiceSetting -> spec.validate(value as String)
    }

    private suspend fun persist(spec: SettingSpec<*>, value: Any) {
        when (spec) {
            is BooleanSetting -> repository.update(spec, value as Boolean)
            is IntSetting -> repository.update(spec, value as Int)
            is DoubleSetting -> repository.update(spec, value as Double)
            is TextSetting -> repository.update(spec, value as String)
            is ChoiceSetting -> repository.update(spec, value as String)
        }
    }
}
