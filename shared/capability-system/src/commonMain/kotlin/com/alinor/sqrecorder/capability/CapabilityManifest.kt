package com.alinor.sqrecorder.capability

/**
 * Runtime capability snapshot. Values are adapter-observed; the shared layer must not
 * infer support from device names or silently promote unknown values.
 */
public data class CapabilityManifest(
    public val schemaVersion: Int = CURRENT_SCHEMA_VERSION,
    public val deviceCapabilities: Map<String, String>,
    public val featureAvailability: Map<String, String>,
    public val providerRegistry: List<ProviderManifestEntry>,
) {
    public fun validate(): ManifestValidation {
        if (schemaVersion != CURRENT_SCHEMA_VERSION) return ManifestValidation.UnsupportedSchema(schemaVersion)
        if (deviceCapabilities.keys.any(String::isBlank) ||
            deviceCapabilities.values.any(String::isBlank)
        ) return ManifestValidation.InvalidDeviceCapabilities
        if (featureAvailability.keys.any(String::isBlank) ||
            featureAvailability.values.any(String::isBlank)
        ) return ManifestValidation.InvalidFeatureAvailability
        if (providerRegistry.any { !it.isValid() }) return ManifestValidation.InvalidProvider
        if (providerRegistry.map { it.providerId }.distinct().size != providerRegistry.size) {
            return ManifestValidation.DuplicateProvider
        }
        return ManifestValidation.Valid
    }

    public companion object {
        public const val CURRENT_SCHEMA_VERSION: Int = 1
    }
}

public data class ProviderManifestEntry(
    public val providerId: String,
    public val providerType: String,
    public val advertisedCapabilities: Set<String>,
    public val available: Boolean,
) {
    public fun isValid(): Boolean =
        providerId.isNotBlank() &&
            providerType.isNotBlank() &&
            advertisedCapabilities.none(String::isBlank)
}

public sealed interface ManifestValidation {
    public data object Valid : ManifestValidation
    public data class UnsupportedSchema(public val found: Int) : ManifestValidation
    public data object InvalidDeviceCapabilities : ManifestValidation
    public data object InvalidFeatureAvailability : ManifestValidation
    public data object InvalidProvider : ManifestValidation
    public data object DuplicateProvider : ManifestValidation
}
