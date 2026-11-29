# Canonical amendments register

A1–A33 canonical texts were absent at source `450fabc9263368a9e366df834e1aad9c3815f425` (2026-11-28). Individual status/approval UNKNOWN; do not invent or assign A-numbers. Existing ADRs remain separate. Planner must restore/approve the canonical register before deviation closure.

## A34 — Run-closure rule (planner-mandated)

Before any report, re-poll every cited workflow run to its final conclusion. If any remains in progress at delivery, label it IN PROGRESS with poll timestamp and record it under OPEN RUNS in `docs/PROJECT_STATE.md`; the next session closes all OPEN RUNS before new work. No cited run may remain unclosed across sessions. Approved/active ORD-G-008.

## A35 — SQVE v2 authenticated footer TLV (planner-approved)

One minimal authenticated extension only: footer TLV `type=0x0001`, `len=64`, `value=commitment[32] || chunk_root[32]`; canonical big-endian fields; insert before footer-MAC calculation so existing footer MAC authenticates the TLV; update all affected length fields; unknown critical TLV fails closed; bump SQVE v2 profile minor version and regenerate golden vectors. SQVE v1 wire format remains unchanged. Approved for ORD-G-008; implementation/evidence pending.
