package com.alinor.sqrecorder.capability

import com.alinor.sqrecorder.domain.AudioDspProvider
import com.alinor.sqrecorder.domain.AvailabilityStatus
import com.alinor.sqrecorder.domain.FeatureAvailability
import com.alinor.sqrecorder.domain.FeatureAvailabilityMatrix
import com.alinor.sqrecorder.domain.FeatureAvailabilityState
import com.alinor.sqrecorder.domain.RecorderFeature
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CapabilityManifestIntegrationTest {
    private fun manifest() = CapabilityManifest(
        deviceCapabilities = mapOf("audio.input.channels" to "2"),
        featureAvailability = mapOf("audio.capture" to "SUPPORTED"),
        providerRegistry = listOf(
            ProviderManifestEntry("native", "audio", setOf("pcm.s16le"), available = true),
        ),
    )

    private class FakeProvider(
        override val name: String,
        override val capabilities: Set<String>,
        override val isAvailable: Boolean = true,
    ) : AudioDspProvider

    @Test
    fun manifestSchemaValidatesVersionAndRequiredCollections() {
        assertEquals(ManifestValidation.Valid, manifest().validate())
        assertEquals(
            ManifestValidation.UnsupportedSchema(99),
            manifest().copy(schemaVersion = 99).validate(),
        )
        assertEquals(
            ManifestValidation.DuplicateProvider,
            manifest().copy(providerRegistry = listOf(
                ProviderManifestEntry("same", "audio", emptySet(), true),
                ProviderManifestEntry("same", "dsp", emptySet(), true),
            )).validate(),
        )
    }

    @Test
    fun providerDiscoveryAndSelectionRequireLiveProviderAndCapabilities() {
        val registry = ProviderRegistry()
        assertTrue(registry.register(FakeProvider("cpu", setOf("dsp.eq", "dsp.limiter"))))
        assertTrue(registry.register(FakeProvider("unavailable", setOf("dsp.eq"), false)))
        assertFalse(registry.register(FakeProvider("cpu", setOf("dsp.eq"))))
        assertEquals(listOf("cpu"), registry.discover().map { it.name })
        assertEquals(
            "cpu",
            registry.select(ProviderSelectionCriteria(setOf("dsp.limiter"), "cpu"))?.name,
        )
        assertNull(registry.select(ProviderSelectionCriteria(setOf("gpu.required"))))
    }

    @Test
    fun featureMatrixMapsAllKnownFeaturesAndUnknownFailsClosed() {
        val matrix = FeatureAvailabilityMatrix.unknown()
        assertEquals(AvailabilityStatus.UNKNOWN,
            matrix.availability(RecorderFeature.SQVE_V2_ENCRYPTION).status)
        val partial = FeatureAvailability(AvailabilityStatus.LIMITED, "backend constraint")
        assertEquals(FeatureAvailabilityState.PARTIAL, partial.manifestState)
        assertEquals(
            FeatureAvailabilityState.NEEDS_PERMISSION,
            FeatureAvailability(AvailabilityStatus.NEEDS_PERMISSION, "permission not granted")
                .manifestState,
        )
        assertFalse(matrix.availability(RecorderFeature.AUDIO_CAPTURE).isAvailable)
    }
}
