package com.alinor.sqrecorder.domain

import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

/**
 * Portable recording catalog metadata. [duration] is elapsed milliseconds;
 * it is descriptive metadata, not a cryptographic or journal time source.
 */
@Serializable
public data class RecordingMetadata(
    public val id: String,
    public val title: String,
    public val duration: Long,
    public val createdAt: Instant,
    public val updatedAt: Instant,
    public val tags: List<String> = emptyList(),
    public val transcript: String? = null,
    /** Algorithm label to digest string; digest format is owned by the producer. */
    public val checksums: Map<String, String> = emptyMap(),
) {
    init {
        require(id.isNotBlank()) { "id must not be blank" }
        require(title.isNotBlank()) { "title must not be blank" }
        require(duration >= 0L) { "duration must be non-negative milliseconds" }
        require(updatedAt >= createdAt) { "updatedAt must not precede createdAt" }
        require(tags.none { it.isBlank() }) { "tags must not contain blank values" }
        require(checksums.keys.none { it.isBlank() }) { "checksum algorithm names must not be blank" }
        require(checksums.values.none { it.isBlank() }) { "checksum values must not be blank" }
    }

    public class Builder {
        private var id: String? = null
        private var title: String? = null
        private var duration: Long = 0L
        private var createdAt: Instant? = null
        private var updatedAt: Instant? = null
        private var tags: List<String> = emptyList()
        private var transcript: String? = null
        private var checksums: Map<String, String> = emptyMap()

        public fun id(value: String): Builder = apply { id = value }
        public fun title(value: String): Builder = apply { title = value }
        public fun duration(valueMillis: Long): Builder = apply { duration = valueMillis }
        public fun createdAt(value: Instant): Builder = apply { createdAt = value }
        public fun updatedAt(value: Instant): Builder = apply { updatedAt = value }
        public fun tags(value: Iterable<String>): Builder = apply { tags = value.toList() }
        public fun transcript(value: String?): Builder = apply { transcript = value }
        public fun checksums(value: Map<String, String>): Builder = apply { checksums = value.toMap() }

        public fun build(): RecordingMetadata {
            val creation = requireNotNull(createdAt) { "createdAt is required" }
            return RecordingMetadata(
                id = requireNotNull(id) { "id is required" },
                title = requireNotNull(title) { "title is required" },
                duration = duration,
                createdAt = creation,
                updatedAt = updatedAt ?: creation,
                tags = tags.toList(),
                transcript = transcript,
                checksums = checksums.toMap(),
            )
        }
    }
}
