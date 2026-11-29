package com.alinor.sqrecorder.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class RecordingStateTest {
    @Test
    fun validLifecycleAndPauseResumeSequence() {
        var state = RecordingState()
        val sequence = listOf(
            RecordingEvent.Prepare, RecordingEvent.Start, RecordingEvent.Pause,
            RecordingEvent.Resume, RecordingEvent.Stop, RecordingEvent.Finish,
        )
        sequence.forEach { event ->
            state = assertIs<RecordingTransition.Accepted>(state.transition(event)).state
        }
        assertEquals(RecordingLifecycle.COMPLETED, state.lifecycle)
    }

    @Test
    fun invalidLifecycleDoesNotMutateSnapshot() {
        val initial = RecordingState()
        val result = assertIs<RecordingTransition.Rejected>(initial.transition(RecordingEvent.Pause))
        assertEquals(initial, result.state)
    }

    @Test
    fun integrityEscalatesIndependentlyAndNeverClears() {
        var state = RecordingState(lifecycle = RecordingLifecycle.RECORDING)
        state = assertIs<RecordingTransition.Accepted>(
            state.transition(RecordingEvent.IntegrityChanged(RecordingIntegrity.KNOWN_GAP))
        ).state
        state = assertIs<RecordingTransition.Accepted>(
            state.transition(RecordingEvent.IntegrityChanged(RecordingIntegrity.WARNING))
        ).state
        assertEquals(RecordingLifecycle.RECORDING, state.lifecycle)
        assertEquals(RecordingIntegrity.KNOWN_GAP, state.integrity)
    }

    @Test
    fun failureIsTerminalAndRequiresCode() {
        val accepted = assertIs<RecordingTransition.Accepted>(
            RecordingState(lifecycle = RecordingLifecycle.RECORDING)
                .transition(RecordingEvent.Fail("CAPTURE_IO"))
        )
        assertEquals("CAPTURE_IO", accepted.state.errorCode)
        assertIs<RecordingTransition.Rejected>(accepted.state.transition(RecordingEvent.Start))
    }
}
