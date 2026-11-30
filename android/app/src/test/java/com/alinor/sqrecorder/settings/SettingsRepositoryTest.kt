package com.alinor.sqrecorder.settings

import android.content.ContextWrapper
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.Before
import org.junit.After
import org.junit.rules.TemporaryFolder

class SettingsRepositoryTest {
    @get:Rule
    val temporaryFolder = TemporaryFolder()

    private lateinit var scope: CoroutineScope
    private lateinit var repository: SettingsRepository

    @Before
    fun setUp() {
        scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
        val file = temporaryFolder.newFile("settings.preferences_pb")
        val store = PreferenceDataStoreFactory.create(
            scope = scope,
            produceFile = { file },
        )
        repository = SettingsRepository(ContextWrapper(null), store)
    }

    @After
    fun tearDown() {
        scope.cancel()
    }

    @Test
    fun defaultsAreAppliedWithoutStoredPreferences() = runBlocking {
        val snapshot = repository.snapshot()
        val sampleRate = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        val voiceFocus = SettingsSchema.byId.getValue(SettingId.VOICE_FOCUS) as BooleanSetting
        assertEquals(48000, snapshot[sampleRate])
        assertFalse(snapshot[voiceFocus])
        assertEquals(78, SettingsSchema.all.size)
    }

    @Test
    fun savingSettingPersistsAndCanBeReadBack() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        repository.update(spec, 44100)
        assertEquals(44100, repository.observe(spec).first())
        assertEquals(44100, repository.snapshot()[spec])
    }

    @Test
    fun flowEmitsNewValueAfterSettingChanges() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        val values = Channel<Int>(capacity = 2)
        val collector = launch {
            repository.observe(spec).take(2).collect { values.send(it) }
        }
        assertEquals(48000, values.receive())
        repository.update(spec, 96000)
        assertEquals(96000, values.receive())
        collector.join()
    }

    @Test
    fun invalidChoiceIsRejectedBeforePersistence() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.QUALITY) as ChoiceSetting
        val rejected = runCatching { repository.update(spec, "unrecognized") }.isFailure
        assertTrue(rejected)
        assertEquals(spec.defaultValue, repository.observe(spec).first())
    }
}
