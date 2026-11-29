package com.alinor.sqrecorder.capability

import com.alinor.sqrecorder.domain.AudioDspProvider

/** Capability predicate used for deterministic runtime provider selection. */
public data class ProviderSelectionCriteria(
    public val requiredCapabilities: Set<String> = emptySet(),
    public val preferredProviderName: String? = null,
)

/**
 * Registry of providers discovered by a platform adapter. Registration is explicit:
 * the registry never instantiates providers or assumes a backend is available.
 *
 * Calls that mutate this registry must be serialized by the platform owner.
 */
public class ProviderRegistry {
    private val providersByName: MutableMap<String, AudioDspProvider> = mutableMapOf()

    /** Returns false for invalid names or duplicate registration; never overwrites. */
    public fun register(provider: AudioDspProvider): Boolean {
        if (provider.name.isBlank() || provider.capabilities.any(String::isBlank)) return false
        if (provider.name in providersByName) return false
        providersByName[provider.name] = provider
        return true
    }

    /** Lists only providers currently reporting runtime availability. */
    public fun discover(): List<AudioDspProvider> =
        providersByName.values.filter { it.isAvailable }.sortedBy { it.name }

    /** Preferred provider wins only if it satisfies every criterion. */
    public fun select(criteria: ProviderSelectionCriteria): AudioDspProvider? {
        val eligible = discover().filter { provider ->
            criteria.requiredCapabilities.all { it in provider.capabilities }
        }
        return criteria.preferredProviderName
            ?.let { preferred -> eligible.firstOrNull { it.name == preferred } }
            ?: eligible.firstOrNull()
    }
}
