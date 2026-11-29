package com.alinor.sqrecorder.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class CapabilityContractTest {
    @Test
    fun absentFeatureIsUnknownAndFailClosed() {
        val device = DeviceCapability(
            platform = CapabilityPlatform.ANDROID,
            features = mapOf(
                RecorderFeature.AUDIO_CAPTURE to FeatureAvailability(AvailabilityStatus.AVAILABLE),
            ),
        )
        assertEquals(AvailabilityStatus.UNKNOWN,
            device.availability(RecorderFeature.SQVE_V2_ENCRYPTION).status)
        assertFalse(device.availability(RecorderFeature.SQVE_V2_ENCRYPTION).isAvailable)
    }

    @Test
    fun unavailableFeatureRequiresDiagnosticReason() {
        kotlin.test.assertFailsWith<IllegalArgumentException> {
            FeatureAvailability(AvailabilityStatus.UNAVAILABLE)
        }
    }
}
