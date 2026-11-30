package com.alinor.sqrecorder.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.io.File

@Entity(tableName = "recordings")
data class RecordingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val filePath: String,
    val durationMs: Long,
    val createdAt: Long,
    val sizeBytes: Long,
)

@Dao
interface RecordingDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(recording: RecordingEntity): Long

    @Query("SELECT * FROM recordings ORDER BY createdAt DESC, id DESC")
    fun getAll(): Flow<List<RecordingEntity>>

    @Query("SELECT * FROM recordings WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): RecordingEntity?

    @Query("DELETE FROM recordings WHERE id = :id")
    suspend fun deleteById(id: Long): Int
}

@Database(entities = [RecordingEntity::class], version = 1, exportSchema = false)
abstract class RecordingDatabase : RoomDatabase() {
    abstract fun recordingDao(): RecordingDao

    companion object {
        @Volatile private var instance: RecordingDatabase? = null

        fun getInstance(context: Context): RecordingDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    RecordingDatabase::class.java,
                    "sqrecorder-recordings.db",
                ).build().also { instance = it }
            }
    }
}

/** Room-backed recording metadata repository. Audio remains in app-private files. */
class RecordingRepository(
    context: Context,
    private val dao: RecordingDao = RecordingDatabase.getInstance(context).recordingDao(),
) {
    private val recordingsDirectory = File(context.applicationContext.filesDir, "recordings")

    suspend fun saveRecording(recording: RecordingEntity): Long = withContext(Dispatchers.IO) {
        require(recording.title.isNotBlank()) { "Recording title must not be blank" }
        require(recording.durationMs >= 0L && recording.createdAt >= 0L && recording.sizeBytes >= 0L)
        val file = File(recording.filePath).canonicalFile
        val root = recordingsDirectory.canonicalFile
        require(file.path.startsWith(root.path + File.separator)) {
            "Recording path must be inside the private recordings directory"
        }
        require(file.isFile) { "Recording file does not exist" }
        dao.insert(recording.copy(filePath = file.path, sizeBytes = file.length()))
    }

    fun getRecordings(): Flow<List<RecordingEntity>> = dao.getAll()

    suspend fun deleteRecording(recordingId: Long): Boolean = withContext(Dispatchers.IO) {
        require(recordingId > 0L) { "Recording ID must be positive" }
        val row = dao.findById(recordingId) ?: return@withContext false
        val file = File(row.filePath).canonicalFile
        val root = recordingsDirectory.canonicalFile
        require(file.path.startsWith(root.path + File.separator)) {
            "Refusing to delete a file outside the private recordings directory"
        }
        if (file.exists() && !file.delete()) {
            throw IllegalStateException("Could not delete recording file")
        }
        dao.deleteById(recordingId) == 1
    }
}
