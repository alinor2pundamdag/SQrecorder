package com.alinor.sqrecorder.asr

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import java.io.Closeable

class AIEnginesTest {
    private class FakeAsr : TranscriptionBackend {
        var started = 0
        var stopped = 0
        var closed = 0
        var text: ((String) -> Unit)? = null
        var failure: ((Throwable) -> Unit)? = null
        override fun start(onText: (String) -> Unit, onError: (Throwable) -> Unit) {
            started++; text = onText; failure = onError
        }
        override fun stop() { stopped++ }
        override fun close() { closed++ }
    }

    @Test fun transcriptionStartsAndChangesState() {
        val backend = FakeAsr()
        val engine = TranscriptionEngine(backend)
        engine.startListening()
        assertEquals(1, backend.started)
        assertEquals(TranscriptionStatus.LISTENING, engine.status.value)
    }

    @Test fun transcriptionFlowEmitsTrimmedText() = runBlocking {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend)
        val result = async(start = CoroutineStart.UNDISPATCHED) { engine.getTranscriptionFlow().first() }
        engine.startListening(); backend.text!!("  hello SQRecorder  ")
        assertEquals("hello SQRecorder", result.await())
    }

    @Test fun transcriptionDropsBlankRecognition() = runBlocking {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend)
        val result = async(start = CoroutineStart.UNDISPATCHED) { engine.getTranscriptionFlow().first() }
        engine.startListening(); backend.text!!("  "); backend.text!!("recognized")
        assertEquals("recognized", result.await())
    }

    @Test fun transcriptionStopCallsBackendAndUpdatesState() {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend)
        engine.startListening(); engine.stopListening()
        assertEquals(1, backend.stopped)
        assertEquals(TranscriptionStatus.STOPPED, engine.status.value)
    }

    @Test fun transcriptionPermissionIsCheckedBeforeBackend() {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend) { false }
        try { engine.startListening(); fail("expected permission failure") }
        catch (_: SecurityException) { }
        assertEquals(0, backend.started)
        assertEquals(TranscriptionStatus.FAILED, engine.status.value)
    }

    @Test fun transcriptionBackendFailureMovesToFailed() {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend)
        engine.startListening(); backend.failure!!(IllegalStateException("test"))
        assertEquals(TranscriptionStatus.FAILED, engine.status.value)
    }

    @Test fun transcriptionCloseReleasesRecognizer() {
        val backend = FakeAsr(); val engine = TranscriptionEngine(backend)
        engine.close()
        assertEquals(1, backend.closed)
        assertEquals(TranscriptionStatus.IDLE, engine.status.value)
    }

    @Test fun vadSilenceProducesNoSpeakerTurns() {
        val engine = DiarizationEngine()
        engine.processAudioChunk(ByteArray(3200))
        assertTrue(engine.getSpeakerTurns().isEmpty())
    }

    @Test fun vadVoicedPcmCreatesSpeakerSegment() {
        val engine = DiarizationEngine()
        engine.processAudioChunk(voicedPcm(1600, 9000))
        val turns = engine.getSpeakerTurns()
        assertEquals(1, turns.size)
        assertEquals("Speaker B", turns.first().speakerLabel)
        assertTrue(turns.first().endMs > turns.first().startMs)
    }

    @Test fun vadRejectsIncompletePcm16Sample() {
        val engine = DiarizationEngine()
        try { engine.processAudioChunk(byteArrayOf(1)); fail("expected malformed PCM rejection") }
        catch (_: IllegalArgumentException) { }
    }

    @Test fun vadKeepsSampleTimelineAcrossChunks() {
        val engine = DiarizationEngine()
        engine.processAudioChunk(voicedPcm(1600, 9000))
        engine.processAudioChunk(ByteArray(3200))
        engine.processAudioChunk(voicedPcm(1600, 9000))
        val turns = engine.getSpeakerTurns()
        assertEquals(2, turns.size)
        assertTrue(turns[1].startMs >= 200L)
    }

    @Test fun vadResetClearsSegmentsAndTimeline() {
        val engine = DiarizationEngine()
        engine.processAudioChunk(voicedPcm(1600, 9000))
        engine.reset()
        assertTrue(engine.getSpeakerTurns().isEmpty())
        engine.processAudioChunk(voicedPcm(1600, 9000))
        assertEquals(0L, engine.getSpeakerTurns().first().startMs)
    }

    @Test fun vadAnalyzeShortArrayCompatibilityWorks() {
        val engine = DiarizationEngine()
        assertEquals(1, engine.analyze(ShortArray(1600) { if (it % 4 < 2) 9000 else -9000 }).size)
    }

    @Test fun translationEmitsBackendResult() = runBlocking {
        val engine = TranslationEngine(TranslationBackend { text, lang -> "$lang:$text" })
        assertEquals("es:hello", engine.translate("hello", "es").first())
    }

    @Test fun translationRejectsBlankInput() = runBlocking {
        val engine = TranslationEngine(TranslationBackend { text, _ -> text })
        try { engine.translate(" ", "fr").first(); fail("expected blank text rejection") }
        catch (_: IllegalArgumentException) { }
    }

    @Test fun translationRejectsMalformedLanguageTag() = runBlocking {
        val engine = TranslationEngine(TranslationBackend { text, _ -> text })
        try { engine.translate("hello", "not a tag!").first(); fail("expected language validation") }
        catch (_: IllegalArgumentException) { }
    }

    @Test fun translationPassesTargetLanguageUnmodifiedAfterTrim() = runBlocking {
        var language = ""
        val engine = TranslationEngine(TranslationBackend { text, tag -> language = tag; text })
        engine.translate("bonjour", " fr-CA ").first()
        assertEquals("fr-CA", language)
    }

    private fun voicedPcm(samples: Int, amplitude: Int): ByteArray {
        val bytes = ByteArray(samples * 2)
        for (i in 0 until samples) {
            val value = if (i % 4 < 2) amplitude else -amplitude
            bytes[i * 2] = value.toByte()
            bytes[i * 2 + 1] = (value shr 8).toByte()
        }
        return bytes
    }
}
