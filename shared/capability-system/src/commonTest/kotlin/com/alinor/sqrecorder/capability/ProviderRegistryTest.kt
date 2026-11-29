package com.alinor.sqrecorder.capability

import com.alinor.sqrecorder.domain.AudioDspProvider
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProviderRegistryTest {
    private data class FakeProvider(
        override val name: String,
        override val capabilities: Set<String>,
        override val isAvailable: Boolean = true,
    ) : AudioDspProvider

    @Test
    fun registrationRejectsBlankAndDuplicateNamesWithoutReplacingProvider() {
        val registry = ProviderRegistry()
        val first = FakeProvider("cpu", setOf("low-latency"))
        assertFalse(registry.register(FakeProvider(" ", emptySet())))
        assertTrue(registry.register(first))
        assertFalse(registry.register(FakeProvider("cpu", setOf("neural"))))
        assertEquals(listOf(first), registry.discover())
    }

    @Test
    fun discoveryReturnsOnlyAvailableProvidersInStableNameOrder() {
        val registry = ProviderRegistry()
        val unavailable = FakeProvider("unavailable", emptySet(), isAvailable = false)
        val z = FakeProvider("z-provider", setOf("cpu"))
        val a = FakeProvider("a-provider", setOf("cpu"))
        assertTrue(registry.register(unavailable))
        assertTrue(registry.register(z))
        assertTrue(registry.register(a))
        assertEquals(listOf(a, z), registry.discover())
    }

    @Test
    fun selectionHonorsRequiredCapabilitiesAndPreferredEligibleProvider() {
        val registry = ProviderRegistry()
        val cpu = FakeProvider("cpu", setOf("offline", "low-memory"))
        val nnapi = FakeProvider("nnapi", setOf("offline", "accelerated"))
        assertTrue(registry.register(cpu))
        assertTrue(registry.register(nnapi))

        assertEquals(
            nnapi,
            registry.select(ProviderSelectionCriteria(setOf("offline"), "nnapi")),
        )
        assertEquals(
            cpu,
            registry.select(ProviderSelectionCriteria(setOf("low-memory"), "nnapi")),
        )
        assertNull(registry.select(ProviderSelectionCriteria(setOf("gpu"))))
    }
}
