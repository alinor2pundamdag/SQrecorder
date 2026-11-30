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

    @Test fun schemaDefinesExactly78UniqueSettings() {
        assertEquals(78, SettingsSchema.all.size)
        assertEquals(78, SettingsSchema.byId.size)
    }

    @Test fun everySettingDefaultSatisfiesItsValidator() {
        SettingsSchema.all.forEach { spec -> assertTrue("Invalid default: ${spec.id}", validDefault(spec)) }
    }

    @Test fun everyCategoryHasSettings() {
        SettingCategory.entries.forEach { category -> assertTrue(SettingsSchema.byCategory.getValue(category).isNotEmpty()) }
    }

    @Test fun allSettingsHaveStableNamespacedKeys() {
        SettingsSchema.all.forEach { spec -> assertTrue(spec.storageKey.startsWith("sqrecorder_v2_")) }
    }

    @Test fun schemaIdsDoNotDuplicate() {
        assertEquals(SettingsSchema.all.size, SettingsSchema.all.map { it.id }.toSet().size)
    }

    @Test fun sampleRateRejectsBelowMinimum() {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        assertFalse(spec.validate(7999))
    }

    @Test fun sampleRateRejectsAboveMaximum() {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        assertFalse(spec.validate(192001))
    }

    @Test fun sampleRateAcceptsBoundaryValues() {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        assertTrue(spec.validate(8000)); assertTrue(spec.validate(192000))
    }

    @Test fun noiseGateAcceptsItsDocumentedRange() {
        val spec = SettingsSchema.byId.getValue(SettingId.NOISE_GATE) as IntSetting
        assertTrue(spec.validate(-120)); assertTrue(spec.validate(0))
    }

    @Test fun noiseGateRejectsOutOfRangeValues() {
        val spec = SettingsSchema.byId.getValue(SettingId.NOISE_GATE) as IntSetting
        assertFalse(spec.validate(-121)); assertFalse(spec.validate(1))
    }

    @Test fun doubleValidatorRejectsNaNAndInfinity() {
        val spec = SettingsSchema.byId.getValue(SettingId.GAIN) as DoubleSetting
        assertFalse(spec.validate(Double.NaN)); assertFalse(spec.validate(Double.POSITIVE_INFINITY))
    }

    @Test fun doubleValidatorAcceptsRangeEndpoints() {
        val spec = SettingsSchema.byId.getValue(SettingId.GAIN) as DoubleSetting
        assertTrue(spec.validate(0.0)); assertTrue(spec.validate(4.0))
    }

    @Test fun textValidatorEnforcesMaximumLength() {
        val spec = TextSetting(SettingId.AUDIO, SettingCategory.AUDIO, "", 3)
        assertTrue(spec.validate("abc")); assertFalse(spec.validate("abcd"))
    }

    @Test fun choiceValidatorRejectsUnknownChoice() {
        val spec = SettingsSchema.byId.getValue(SettingId.THEME) as ChoiceSetting
        assertFalse(spec.validate("neon"))
    }

    @Test fun choiceValidatorAcceptsDeclaredChoice() {
        val spec = SettingsSchema.byId.getValue(SettingId.THEME) as ChoiceSetting
        assertTrue(spec.validate("dark"))
    }

    @Test fun booleanSettingUpdatePersists() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.VOICE_FOCUS) as BooleanSetting
        repository.update(spec, true); assertTrue(repository.observe(spec).first())
    }

    @Test fun doubleSettingUpdatePersists() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.GAIN) as DoubleSetting
        repository.update(spec, 1.75); assertEquals(1.75, repository.observe(spec).first(), 0.0001)
    }

    @Test fun textSettingUpdatePersists() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.FILENAME_TEMPLATE) as TextSetting
        repository.update(spec, "take-{timestamp}"); assertEquals("take-{timestamp}", repository.observe(spec).first())
    }

    @Test fun choiceSettingUpdatePersists() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.THEME) as ChoiceSetting
        repository.update(spec, "dark"); assertEquals("dark", repository.observe(spec).first())
    }

    @Test fun resetRestoresSchemaDefault() = runBlocking {
        val spec = SettingsSchema.byId.getValue(SettingId.SAMPLE_RATE) as IntSetting
        repository.update(spec, 96000); repository.reset(spec)
        assertEquals(spec.defaultValue, repository.observe(spec).first())
    }

    @Test fun allSettingsArePresentInSnapshot() = runBlocking {
        val snapshot = repository.snapshot()
        SettingsSchema.all.forEach { spec -> assertTrue("Missing setting: ${spec.id}", snapshot.contains(spec.id)) }
    }

    @Test fun findResolvesCaseInsensitiveSettingNames() {
        assertEquals(SettingId.SAMPLE_RATE, SettingsSchema.find("sample_rate")?.id)
        assertEquals(SettingId.SAMPLE_RATE, SettingsSchema.find("SAMPLE-RATE")?.id)
    }

    private fun validDefault(spec: SettingSpec<*>): Boolean = when (spec) {
        is BooleanSetting -> spec.validate(spec.defaultValue)
        is IntSetting -> spec.validate(spec.defaultValue)
        is DoubleSetting -> spec.validate(spec.defaultValue)
        is TextSetting -> spec.validate(spec.defaultValue)
        is ChoiceSetting -> spec.validate(spec.defaultValue)
    }

}
