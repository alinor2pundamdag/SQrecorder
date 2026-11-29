package com.alinor.sqrecorder.domain

import kotlinx.datetime.Instant
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class RecordingMetadataTest {
    @Test
    fun builderCreatesSerializableMetadata() {
        val created = Instant.fromEpochMilliseconds(1_700_000_000_000L)
        val metadata = RecordingMetadata.Builder()
            .id("rec-01")
            .title("Field recording")
            .duration(12_500L)
            .createdAt(created)
            .tags(listOf("outdoor", "voice"))
            .checksums(mapOf("SHA-256" to "ab".repeat(32)))
            .build()

        val encoded = Json.encodeToString(metadata)
        val decoded = Json.decodeFromString<RecordingMetadata>(encoded)
        assertEquals(metadata, decoded)
        assertEquals(created, decoded.updatedAt)
    }

    @Test
    fun rejectsNegativeDurationAndTimeRegression() {
        val created = Instant.fromEpochMilliseconds(100L)
        assertFailsWith<IllegalArgumentException> {
            RecordingMetadata.Builder().id("id").title("title").duration(-1)
                .createdAt(created).build()
        }
        assertFailsWith<IllegalArgumentException> {
            RecordingMetadata.Builder().id("id").title("title").createdAt(created)
                .updatedAt(Instant.fromEpochMilliseconds(99L)).build()
        }
    }
}
