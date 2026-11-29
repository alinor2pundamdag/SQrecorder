package com.alinor.sqrecorder.domain

/** Host identity supplied by a platform adapter; domain code never queries OS APIs. */
public enum class CapabilityPlatform {
    ANDROID, IOS, WATCHOS, DESKTOP_JVM, WINDOWS, MACOS, LINUX, UNKNOWN,
}

public enum class RecorderFeature {
    AUDIO_CAPTURE,
    PAUSE_RESUME,
    BACKGROUND_CAPTURE,
    HARDWARE_AUDIO_SOURCE,
    SQVE_V2_ENCRYPTION,
    AUTHENTICATED_VAULT_ACCESS,
    SPEECH_TRANSCRIPTION,
}

public enum class AvailabilityStatus {
    AVAILABLE,
    LIMITED,
    UNAVAILABLE,
    UNKNOWN,
}

public data class FeatureAvailability(
    public val status: AvailabilityStatus,
    public val reason: String? = null,
) {
    init {
        require(reason == null || reason.isNotBlank()) { "reason must be null or non-blank" }
        require(status != AvailabilityStatus.UNAVAILABLE || reason != null) {
            "UNAVAILABLE must include an adapter-provided reason"
        }
    }

    public val isAvailable: Boolean get() = status == AvailabilityStatus.AVAILABLE
}

public data class DeviceCapability(
    public val platform: CapabilityPlatform,
    public val osVersion: String? = null,
    public val deviceModel: String? = null,
    public val features: Map<RecorderFeature, FeatureAvailability>,
) {
    init {
        require(osVersion == null || osVersion.isNotBlank())
        require(deviceModel == null || deviceModel.isNotBlank())
    }

    /** Missing feature reports UNKNOWN; absence is never interpreted as supported. */
    public fun availability(feature: RecorderFeature): FeatureAvailability =
        features[feature] ?: FeatureAvailability(AvailabilityStatus.UNKNOWN)
}

/**
 * Platform implementation reports capabilities from real platform probes.
 * The shared domain does not manufacture defaults or bypass platform restrictions.
 */
/**
 * Runtime provider contract returned by platform adapters. Implementations must
 * report actual initialized/discovered backends, not compile-time possibilities.
 */
public interface AudioDspProvider {
    public val name: String
    public val capabilities: Set<String>
    public val isAvailable: Boolean
}

/** Shared contract; OS probing and provider construction remain platform-owned. */
public interface CapabilityProbe {
    public suspend fun checkDeviceCapabilities(): DeviceCapability
    public suspend fun isFeatureAvailable(feature: RecorderFeature): FeatureAvailability

    /** Batch-6 canonical entry point; preserves the existing adapter contract. */
    public suspend fun probeDevice(): DeviceCapability = checkDeviceCapabilities()

    /** Returns null unless the named provider was actually discovered. */
    public suspend fun getProvider(name: String): AudioDspProvider? = null
}
