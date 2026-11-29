package com.alinor.sqrecorder.domain

/**
 * SQAC sealing is orthogonal to recording integrity. PENDING means the
 * encrypted artifact is durably published and commitment-bound, but has not
 * yet received a user-authenticated append-only SQAC anchor.
 */
public enum class VaultAnchorState {
    PENDING,
    ANCHORED,
    FAILED,
}

/** User-facing state projection; it must never be used as an authorization decision. */
public data class VaultSealPresentation(
    public val anchorState: VaultAnchorState,
    public val integrity: VaultIntegrityState,
) {
    public fun badge(): String = when (anchorState) {
        VaultAnchorState.PENDING -> "Encrypted - seal pending unlock"
        VaultAnchorState.ANCHORED -> "Encrypted - authenticated seal"
        VaultAnchorState.FAILED -> "Encrypted - seal verification required"
    }
}

/** Integrity remains independently classified; anchoring cannot improve it. */
public enum class VaultIntegrityState {
    CLEAN,
    WARNING,
    KNOWN_GAP,
    UNKNOWN,
}
