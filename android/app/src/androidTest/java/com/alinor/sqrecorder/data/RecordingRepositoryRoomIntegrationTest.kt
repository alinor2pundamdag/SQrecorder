package com.alinor.sqrecorder.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RecordingRepositoryRoomIntegrationTest {
    private lateinit var database: RecordingDatabase
    private lateinit var dao: RecordingDao

    @Before
    fun createInMemoryDatabase() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(
            context,
            RecordingDatabase::class.java,
        ).allowMainThreadQueries().build()
        dao = database.recordingDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun insertObserveAndDeleteRecordingMetadata() = runBlocking {
        val rowId = dao.insert(
            RecordingEntity(
                title = "integration-test",
                filePath = "/private/test/integration-test.wav",
                durationMs = 1_250L,
                createdAt = 1_700_000_000_000L,
                sizeBytes = 4_096L,
            ),
        )

        val saved = dao.getAll().first()
        assertEquals(1, saved.size)
        assertEquals(rowId, saved.single().id)
        assertEquals("integration-test", saved.single().title)

        assertEquals(1, dao.deleteById(rowId))
        assertTrue(dao.getAll().first().isEmpty())
    }
}
