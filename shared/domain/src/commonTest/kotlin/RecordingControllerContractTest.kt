package com.alinor.sqrecorder.domain

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class RecordingControllerContractTest {
    private class TestController : RecordingController {
        private val mutableEvents = MutableSharedFlow<RecordingControllerEvent>(extraBufferCapacity = 8)
        override val events: SharedFlow<RecordingControllerEvent> = mutableEvents
        private var state = RecordingState()

        override suspend fun start() { apply(RecordingEvent.Prepare); apply(RecordingEvent.Start) }
        override suspend fun pause() { apply(RecordingEvent.Pause) }
        override suspend fun resume() { apply(RecordingEvent.Resume) }
        override suspend fun stop() { apply(RecordingEvent.Stop); apply(RecordingEvent.Finish) }
        override fun getCurrentState(): RecordingState = state

        private fun apply(command: RecordingEvent) {
            val previous = state
            when (val result = state.transition(command)) {
                is RecordingTransition.Accepted -> state = result.state
                is RecordingTransition.Rejected -> error("unexpected test transition: ${result.error}")
            }
            mutableEvents.tryEmit(RecordingControllerEvent.StateChanged(previous, state, command))
        }
    }

    @Test
    fun contractExposesSnapshotAndSharedFlow() {
        val controller: RecordingController = TestController()
        assertNotNull(controller.events)
        assertEquals(RecordingLifecycle.IDLE, controller.getCurrentState().lifecycle)
    }
}
