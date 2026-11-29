package com.alinor.sqrecorder.domain

import kotlin.test.Test
import kotlin.test.assertEquals

class VaultAnchorStateTest {
    @Test
    fun pendingAnchorHasUnlockBadgeWithoutChangingIntegrityClassification() {
        val presentation = VaultSealPresentation(
            anchorState = VaultAnchorState.PENDING,
            integrity = VaultIntegrityState.KNOWN_GAP,
        )
        assertEquals("Encrypted - seal pending unlock", presentation.badge())
        assertEquals(VaultIntegrityState.KNOWN_GAP, presentation.integrity)
    }

    @Test
    fun anchorStatesAreIndependentFromIntegrity() {
        val cleanPending = VaultSealPresentation(VaultAnchorState.PENDING, VaultIntegrityState.CLEAN)
        val cleanAnchored = VaultSealPresentation(VaultAnchorState.ANCHORED, VaultIntegrityState.CLEAN)
        assertEquals(cleanPending.integrity, cleanAnchored.integrity)
        assertEquals("Encrypted - authenticated seal", cleanAnchored.badge())
        assertEquals(
            "Encrypted - seal verification required",
            VaultSealPresentation(VaultAnchorState.FAILED, VaultIntegrityState.UNKNOWN).badge(),
        )
    }
}
