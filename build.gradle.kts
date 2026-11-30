plugins {
    kotlin("multiplatform") version "2.4.21" apply false
    kotlin("plugin.serialization") version "2.4.21" apply false
    id("com.android.kotlin.multiplatform.library") version "9.3.0" apply false
    id("com.android.application") version "9.3.0" apply false
    id("com.google.devtools.ksp") version "2.3.12" apply false
}

// Repository-wide source presence gate for the implementation packs.
tasks.register("verifyPackImplementation") {
    val required = listOf(
        "android/app/src/main/java/com/alinor/sqrecorder/audio/RecordingController.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/audio/AudioRecorder.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/audio/WavWriter.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/audio/VoiceFocusProcessor.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/settings/SettingsRepository.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/settings/SettingsSchema.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/LibraryFragment.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/PlayerActivity.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/WaveformView.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/ExportSheet.kt",
        "android/app/src/test/java/com/alinor/sqrecorder/fault/FaultTest.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/asr/TranscriptionEngine.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/asr/DiarizationEngine.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/processing/AudioProcessor.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/processing/NoiseReducer.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/EditorActivity.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/ui/BackupRestoreActivity.kt",
        "android/app/src/main/java/com/alinor/sqrecorder/vault/VaultManager.kt"
    )
    doLast {
        val missing = required.filterNot { file(it).isFile }
        check(missing.isEmpty()) { "Missing Pack implementation sources: \n" + missing.joinToString("\n") }
        println("Verified ${required.size} Pack source files")
    }
}
