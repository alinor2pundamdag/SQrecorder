package com.alinor.sqrecorder.data

import kotlinx.coroutines.flow.Flow

public class LibraryRepository(private val database: RecordingDatabase) {
    private val dao get() = database.recordingDao

    public fun getRecordings(): Flow<List<RecordingEntity>> = dao.getAll()

    public suspend fun addRecording(recording: RecordingEntity) {
        require(recording.id.isNotBlank()) { "Recording id must not be blank" }
        require(recording.filePath.isNotBlank()) { "Recording path must not be blank" }
        try { dao.insert(recording) }
        catch (e: Throwable) { throw LibraryRepositoryException("Failed to save recording", e) }
    }

    public suspend fun deleteRecording(id: String) {
        require(id.isNotBlank()) { "Recording id must not be blank" }
        try { dao.delete(id) }
        catch (e: Throwable) { throw LibraryRepositoryException("Failed to delete recording", e) }
    }

    public fun searchRecordings(query: String): Flow<List<RecordingEntity>> = dao.search(query.trim())
}

public class LibraryRepositoryException(message: String, cause: Throwable) : Exception(message, cause)
