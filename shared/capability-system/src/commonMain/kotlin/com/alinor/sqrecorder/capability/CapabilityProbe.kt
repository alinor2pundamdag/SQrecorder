package com.alinor.sqrecorder.capability

/** Cross-platform snapshot of capabilities relevant to audio capture. */
public data class DeviceCapabilities(
    public val hasMicrophone: Boolean,
    public val hasStorage: Boolean,
    public val maxSampleRate: Int,
    public val supportedFormats: Set<String>,
)

public interface CapabilityProbe {
    public fun probe(): DeviceCapabilities
}
