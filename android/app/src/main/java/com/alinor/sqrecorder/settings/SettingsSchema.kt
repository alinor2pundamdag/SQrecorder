package com.alinor.sqrecorder.settings

/** Stable persisted setting identifiers; storage keys are the lowercase enum names. */
enum class SettingId {
    RECORDING,
    AUDIO,
    QUALITY,
    FORMAT,
    SAMPLE_RATE,
    CHANNELS,
    BITRATE,
    GAIN,
    AUTO_GAIN,
    NOISE_GATE,
    VOICE_FOCUS,
    MONITORING,
    PAUSE_RESUME,
    FILENAME_TEMPLATE,
    TIMESTAMP,
    METADATA,
    STORAGE,
    DIRECTORY,
    MAX_DURATION,
    SPLIT_SIZE,
    SCREEN_LOCK,
    NOTIFICATION,
    WAVEFORM,
    WAVEFORM_COLOR,
    WAVEFORM_FPS,
    PLAYBACK_SPEED,
    SKIP_SILENCE,
    LOOP_MODE,
    SEEK_STEP,
    PLAYER_VOLUME,
    EXPORT_FORMAT,
    EXPORT_METADATA,
    EXPORT_DESTINATION,
    OVERWRITE_POLICY,
    SHARE_AFTER_EXPORT,
    TRASH_RETENTION,
    SEARCH_SCOPE,
    SORT_ORDER,
    SORT_DIRECTION,
    FILTER_FAVORITES,
    FILTER_DATE,
    FILTER_DURATION,
    LIBRARY_DENSITY,
    THEME,
    ACCENT,
    DYNAMIC_COLOR,
    FONT_SCALE,
    HIGH_CONTRAST,
    HAPTICS,
    KEEP_SCREEN_ON,
    LANGUAGE,
    DATE_FORMAT,
    TIME_FORMAT,
    PRIVACY_LOCK,
    BIOMETRIC_UNLOCK,
    AUTO_LOCK,
    VAULT_ENABLED,
    VAULT_TIMEOUT,
    VAULT_BACKUP,
    BACKUP_LOCATION,
    BACKUP_SCHEDULE,
    RESTORE_POLICY,
    CLOUD_SYNC,
    SYNC_WIFI_ONLY,
    SYNC_ENCRYPTION,
    TRANSCRIPTION,
    TRANSCRIPTION_LANGUAGE,
    DIARIZATION,
    SPEAKER_LABELS,
    TRANSCRIPT_EXPORT,
    AUDIO_PROCESSING,
    NORMALIZATION,
    COMPRESSION,
    FADE_EDGES,
    TRIM_SILENCE,
    RECOVERY_SCAN,
    INTEGRITY_CHECK,
    DIAGNOSTICS
}

enum class SettingCategory { AUDIO, STORAGE, UI, ADVANCED }

sealed class SettingSpec<T : Any>(
    val id: SettingId,
    val category: SettingCategory,
    val defaultValue: T,
    val validate: (T) -> Boolean,
) {
    val storageKey: String = "sqrecorder_v2_${id.name.lowercase()}"
}

class BooleanSetting(id: SettingId, category: SettingCategory, default: Boolean) :
    SettingSpec<Boolean>(id, category, default, { true })

class IntSetting(
    id: SettingId, category: SettingCategory, default: Int, min: Int, max: Int,
) : SettingSpec<Int>(id, category, default, { it in min..max })

class DoubleSetting(
    id: SettingId, category: SettingCategory, default: Double, min: Double, max: Double,
) : SettingSpec<Double>(id, category, default, { it.isFinite() && it in min..max })

class TextSetting(
    id: SettingId, category: SettingCategory, default: String, maxLength: Int = 512,
) : SettingSpec<String>(id, category, default, { it.length <= maxLength })

class ChoiceSetting(
    id: SettingId, category: SettingCategory, default: String, val choices: Set<String>,
) : SettingSpec<String>(id, category, default, { it in choices })

/** Single source of truth for defaults, type constraints, categories and UI metadata. */
object SettingsSchema {
    val all: List<SettingSpec<out Any>> = listOf(
        BooleanSetting(SettingId.RECORDING, SettingCategory.AUDIO, false),
        TextSetting(SettingId.AUDIO, SettingCategory.AUDIO, ""),
        ChoiceSetting(SettingId.QUALITY, SettingCategory.AUDIO, "standard", setOf("standard", "high", "lossless")),
        ChoiceSetting(SettingId.FORMAT, SettingCategory.AUDIO, "wav", setOf("wav", "flac", "m4a")),
        IntSetting(SettingId.SAMPLE_RATE, SettingCategory.AUDIO, 48000, 8000, 192000),
        IntSetting(SettingId.CHANNELS, SettingCategory.AUDIO, 1, 1, 2),
        IntSetting(SettingId.BITRATE, SettingCategory.AUDIO, 256000, 0, 10000000),
        DoubleSetting(SettingId.GAIN, SettingCategory.AUDIO, 1.0, 0.0, 4.0),
        BooleanSetting(SettingId.AUTO_GAIN, SettingCategory.AUDIO, false),
        IntSetting(SettingId.NOISE_GATE, SettingCategory.AUDIO, -60, -120, 0),
        BooleanSetting(SettingId.VOICE_FOCUS, SettingCategory.AUDIO, false),
        BooleanSetting(SettingId.MONITORING, SettingCategory.AUDIO, false),
        BooleanSetting(SettingId.PAUSE_RESUME, SettingCategory.AUDIO, true),
        TextSetting(SettingId.FILENAME_TEMPLATE, SettingCategory.AUDIO, "{timestamp}"),
        BooleanSetting(SettingId.TIMESTAMP, SettingCategory.AUDIO, true),
        BooleanSetting(SettingId.METADATA, SettingCategory.AUDIO, true),
        TextSetting(SettingId.STORAGE, SettingCategory.STORAGE, ""),
        TextSetting(SettingId.DIRECTORY, SettingCategory.STORAGE, ""),
        IntSetting(SettingId.MAX_DURATION, SettingCategory.STORAGE, 0, 0, 10000000),
        TextSetting(SettingId.SPLIT_SIZE, SettingCategory.STORAGE, ""),
        BooleanSetting(SettingId.SCREEN_LOCK, SettingCategory.UI, false),
        IntSetting(SettingId.NOTIFICATION, SettingCategory.UI, 1, 0, 10000000),
        BooleanSetting(SettingId.WAVEFORM, SettingCategory.UI, false),
        TextSetting(SettingId.WAVEFORM_COLOR, SettingCategory.UI, "system"),
        BooleanSetting(SettingId.WAVEFORM_FPS, SettingCategory.UI, false),
        IntSetting(SettingId.PLAYBACK_SPEED, SettingCategory.UI, 100, 0, 10000000),
        BooleanSetting(SettingId.SKIP_SILENCE, SettingCategory.UI, false),
        TextSetting(SettingId.LOOP_MODE, SettingCategory.UI, "off"),
        BooleanSetting(SettingId.SEEK_STEP, SettingCategory.UI, false),
        IntSetting(SettingId.PLAYER_VOLUME, SettingCategory.UI, 100, 0, 10000000),
        ChoiceSetting(SettingId.EXPORT_FORMAT, SettingCategory.STORAGE, "wav", setOf("wav", "flac", "m4a")),
        TextSetting(SettingId.EXPORT_METADATA, SettingCategory.STORAGE, "all"),
        BooleanSetting(SettingId.EXPORT_DESTINATION, SettingCategory.STORAGE, false),
        IntSetting(SettingId.OVERWRITE_POLICY, SettingCategory.STORAGE, 0, 0, 10000000),
        BooleanSetting(SettingId.SHARE_AFTER_EXPORT, SettingCategory.STORAGE, false),
        TextSetting(SettingId.TRASH_RETENTION, SettingCategory.STORAGE, "30d"),
        BooleanSetting(SettingId.SEARCH_SCOPE, SettingCategory.UI, false),
        IntSetting(SettingId.SORT_ORDER, SettingCategory.UI, 0, 0, 10000000),
        ChoiceSetting(SettingId.SORT_DIRECTION, SettingCategory.UI, "ascending", setOf("ascending", "descending")),
        TextSetting(SettingId.FILTER_FAVORITES, SettingCategory.UI, "all"),
        BooleanSetting(SettingId.FILTER_DATE, SettingCategory.UI, false),
        IntSetting(SettingId.FILTER_DURATION, SettingCategory.UI, 0, 0, 10000000),
        ChoiceSetting(SettingId.LIBRARY_DENSITY, SettingCategory.UI, "comfortable", setOf("comfortable", "compact")),
        ChoiceSetting(SettingId.THEME, SettingCategory.UI, "system", setOf("system", "light", "dark")),
        BooleanSetting(SettingId.ACCENT, SettingCategory.UI, false),
        IntSetting(SettingId.DYNAMIC_COLOR, SettingCategory.UI, 0, 0, 10000000),
        DoubleSetting(SettingId.FONT_SCALE, SettingCategory.UI, 1.0, 0.5, 2.0),
        TextSetting(SettingId.HIGH_CONTRAST, SettingCategory.UI, "normal"),
        BooleanSetting(SettingId.HAPTICS, SettingCategory.UI, false),
        BooleanSetting(SettingId.KEEP_SCREEN_ON, SettingCategory.UI, false),
        ChoiceSetting(SettingId.LANGUAGE, SettingCategory.UI, "system", setOf("system", "en")),
        TextSetting(SettingId.DATE_FORMAT, SettingCategory.UI, "yyyy-MM-dd"),
        BooleanSetting(SettingId.TIME_FORMAT, SettingCategory.UI, false),
        IntSetting(SettingId.PRIVACY_LOCK, SettingCategory.ADVANCED, 0, 0, 10000000),
        BooleanSetting(SettingId.BIOMETRIC_UNLOCK, SettingCategory.ADVANCED, false),
        TextSetting(SettingId.AUTO_LOCK, SettingCategory.ADVANCED, "5m"),
        BooleanSetting(SettingId.VAULT_ENABLED, SettingCategory.STORAGE, false),
        IntSetting(SettingId.VAULT_TIMEOUT, SettingCategory.STORAGE, 0, 0, 10000000),
        BooleanSetting(SettingId.VAULT_BACKUP, SettingCategory.STORAGE, false),
        TextSetting(SettingId.BACKUP_LOCATION, SettingCategory.STORAGE, ""),
        BooleanSetting(SettingId.BACKUP_SCHEDULE, SettingCategory.STORAGE, false),
        IntSetting(SettingId.RESTORE_POLICY, SettingCategory.STORAGE, 0, 0, 10000000),
        BooleanSetting(SettingId.CLOUD_SYNC, SettingCategory.STORAGE, false),
        BooleanSetting(SettingId.SYNC_WIFI_ONLY, SettingCategory.STORAGE, false),
        BooleanSetting(SettingId.SYNC_ENCRYPTION, SettingCategory.STORAGE, false),
        IntSetting(SettingId.TRANSCRIPTION, SettingCategory.ADVANCED, 0, 0, 10000000),
        ChoiceSetting(SettingId.TRANSCRIPTION_LANGUAGE, SettingCategory.ADVANCED, "auto", setOf("auto", "en", "fil")),
        TextSetting(SettingId.DIARIZATION, SettingCategory.ADVANCED, "automatic"),
        BooleanSetting(SettingId.SPEAKER_LABELS, SettingCategory.ADVANCED, false),
        IntSetting(SettingId.TRANSCRIPT_EXPORT, SettingCategory.ADVANCED, 0, 0, 10000000),
        ChoiceSetting(SettingId.AUDIO_PROCESSING, SettingCategory.ADVANCED, "off", setOf("off", "standard", "enhanced")),
        DoubleSetting(SettingId.NORMALIZATION, SettingCategory.ADVANCED, 0.0, -100.0, 100.0),
        BooleanSetting(SettingId.COMPRESSION, SettingCategory.ADVANCED, false),
        IntSetting(SettingId.FADE_EDGES, SettingCategory.ADVANCED, 0, 0, 10000000),
        BooleanSetting(SettingId.TRIM_SILENCE, SettingCategory.ADVANCED, false),
        TextSetting(SettingId.RECOVERY_SCAN, SettingCategory.ADVANCED, "on_start"),
        BooleanSetting(SettingId.INTEGRITY_CHECK, SettingCategory.ADVANCED, false),
        IntSetting(SettingId.DIAGNOSTICS, SettingCategory.ADVANCED, 0, 0, 10000000),
    )

    val byId: Map<SettingId, SettingSpec<out Any>> = all.associateBy { it.id }
    val byCategory: Map<SettingCategory, List<SettingSpec<out Any>>> =
        SettingCategory.entries.associateWith { category -> all.filter { it.category == category } }

    init {
        check(all.size == 78) { "Settings catalog must contain exactly 78 settings" }
        check(byId.size == all.size) { "Settings IDs must be unique" }
        check(all.all(::defaultIsValid)) { "Every default must satisfy its validator" }
    }

    private fun defaultIsValid(spec: SettingSpec<*>): Boolean = when (spec) {
        is BooleanSetting -> spec.validate(spec.defaultValue)
        is IntSetting -> spec.validate(spec.defaultValue)
        is DoubleSetting -> spec.validate(spec.defaultValue)
        is TextSetting -> spec.validate(spec.defaultValue)
        is ChoiceSetting -> spec.validate(spec.defaultValue)
    }

    fun find(key: String): SettingSpec<out Any>? =
        SettingId.entries.firstOrNull { it.name.equals(key.replace('-', '_'), ignoreCase = true) }
            ?.let(byId::get)
}
