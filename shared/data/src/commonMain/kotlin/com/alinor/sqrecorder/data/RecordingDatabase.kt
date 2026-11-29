package com.alinor.sqrecorder.data

import kotlinx.coroutines.flow.Flow

public data class RecordingEntity(
    val id: String,
    val title: String,
    val filePath: String,
    val duration: Long,
    val createdAt: Long,
    val sizeBytes: Long
)

/** Adapter boundary for SQLDelight/Room platform implementations. Schema contract is v1. */
public interface RecordingDao {
    public suspend fun insert(recording: RecordingEntity)
    public fun getAll(): Flow<List<RecordingEntity>>
    public suspend fun delete(id: String)
    public fun search(query: String): Flow<List<RecordingEntity>>
}

public interface RecordingDatabase {
    public val recordingDao: RecordingDao
    public val schemaVersion: Int get() = 1
}
