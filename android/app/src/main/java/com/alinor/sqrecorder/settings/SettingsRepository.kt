package com.alinor.sqrecorder.settings

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sqSettings by preferencesDataStore(name="sqrecorder_settings")
class SettingsRepository(private val context: Context) {
 fun observe(key: String, default: String): Flow<String> = context.sqSettings.data.map { it[stringPreferencesKey(key)] ?: default }
 suspend fun put(key: String, value: String) { require(key.matches(Regex("[a-zA-Z0-9_.-]{1,80}"))); context.sqSettings.edit { it[stringPreferencesKey(key)]=value } }
 suspend fun remove(key: String) { context.sqSettings.edit { it.remove(stringPreferencesKey(key)) } }
 suspend fun snapshot(): Map<String,String> = context.sqSettings.data.map { p -> p.asMap().mapNotNull { (k,v)-> if(v is String) k.name to v else null }.toMap() }.let { kotlinx.coroutines.flow.first(it) }
}