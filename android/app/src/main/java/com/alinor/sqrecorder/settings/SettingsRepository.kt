package com.alinor.sqrecorder.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.sqRecorderSettings by preferencesDataStore(name = "sqrecorder_settings")

/** Immutable, typed snapshot of every registered setting. */
class SettingsState internal constructor(private val values: Map<SettingId, Any>) {
    operator fun <T : Any> get(spec: SettingSpec<T>): T =
        (values[spec.id] ?: spec.defaultValue) as T

    fun contains(id: SettingId): Boolean = values.containsKey(id)
    fun asMap(): Map<SettingId, Any> = values.toMap()
}

/**
 * Preferences-backed settings store. The schema owns keys, defaults and validation;
 * this repository owns persistence and safe decoding.
 */
class SettingsRepository(
    context: Context,
    private val dataStore: DataStore<Preferences> = context.applicationContext.sqRecorderSettings,
) {
    val settings: Flow<SettingsState> = dataStore.data.map { preferences ->
        val snapshot = SettingsSchema.all.associate { spec ->
            spec.id to readValue(spec, preferences)
        }
        SettingsState(snapshot)
    }

    fun observeSettings(): Flow<SettingsState> = settings

    fun <T : Any> observe(spec: SettingSpec<T>): Flow<T> =
        settings.map { state -> state[spec] }

    suspend fun <T : Any> update(spec: SettingSpec<T>, value: T) {
        require(spec.validate(value)) { "Invalid value for setting '${spec.id.name}'" }
        dataStore.edit { preferences ->
            when (spec) {
                is BooleanSetting -> preferences[booleanPreferencesKey(spec.storageKey)] = value as Boolean
                is IntSetting -> preferences[intPreferencesKey(spec.storageKey)] = value as Int
                is DoubleSetting -> preferences[doublePreferencesKey(spec.storageKey)] = value as Double
                is TextSetting -> preferences[stringPreferencesKey(spec.storageKey)] = value as String
                is ChoiceSetting -> preferences[stringPreferencesKey(spec.storageKey)] = value as String
            }
        }
    }

    suspend fun reset(spec: SettingSpec<*>) {
        dataStore.edit { preferences ->
            when (spec) {
                is BooleanSetting -> preferences.remove(booleanPreferencesKey(spec.storageKey))
                is IntSetting -> preferences.remove(intPreferencesKey(spec.storageKey))
                is DoubleSetting -> preferences.remove(doublePreferencesKey(spec.storageKey))
                is TextSetting -> preferences.remove(stringPreferencesKey(spec.storageKey))
                is ChoiceSetting -> preferences.remove(stringPreferencesKey(spec.storageKey))
            }
        }
    }

    suspend fun snapshot(): SettingsState = settings.first()

    private fun readValue(spec: SettingSpec<*>, preferences: Preferences): Any =
        when (spec) {
            is BooleanSetting -> preferences[booleanPreferencesKey(spec.storageKey)] ?: spec.defaultValue
            is IntSetting -> preferences[intPreferencesKey(spec.storageKey)] ?: spec.defaultValue
            is DoubleSetting -> preferences[doublePreferencesKey(spec.storageKey)] ?: spec.defaultValue
            is TextSetting -> preferences[stringPreferencesKey(spec.storageKey)] ?: spec.defaultValue
            is ChoiceSetting -> preferences[stringPreferencesKey(spec.storageKey)] ?: spec.defaultValue
        }
}
