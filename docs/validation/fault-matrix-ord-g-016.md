# ORD-G-016 Fault Matrix — Execution Evidence

Baseline SHA: d8f8e57782b8a24f9299ea0d449b9dabb270a762. This file distinguishes expected protocol outcome from test execution. It does not mark scenarios complete.

| Case | Expected integrity | Expected anchor_state | Evidence-preserving requirement | Executed in ORD-G-016? |
|---|---|---|---|---|
| Journal record durable; crash before chunk write | KNOWN_GAP when missing committed chunk proven; otherwise UNKNOWN | PENDING | Retain SQJ and partial SQVE; never auto-promote | NO — test not implemented/executed |
| ENOSPC during chunk write | UNKNOWN or KNOWN_GAP based on durable journal head | PENDING | Preserve partial bytes + journal; fail closed | NO |
| Force-stop after publish, before anchor | WARNING/UNKNOWN until reconcile | PENDING | Published SQVE + journal retained; restart scan read-only | NO |
| Orphan .sqve.part with valid terminal commitment | WARNING pending authenticated verification | PENDING; anchor only after authenticated action | Do not delete/promote automatically | NO |
| Orphan .sqve.part with invalid commitment | FAILED only after mismatch is cryptographically established | FAILED | Preserve exact bytes and diagnostics | NO |
| Unfinished SQJ reconciliation | UNKNOWN or KNOWN_GAP after sequence/chunk reconciliation | PENDING | Report orphan, missing final, mismatched stage; no truncation | NO |
| Mid-finalize / mid-anchor (prior matrix) | UNKNOWN until durable state verified | PENDING absent verified anchor receipt | Journaled cut point and artifact hashes | NO |
| ENOSPC during SQJ/anchor publish | UNKNOWN; fail closed | PENDING | Keep terminal writer latch and evidence | NO |

**T1 STOP:** No local Android build/test/emulator command execution is available through the connected GitHub API interface. Source-level inspection cannot produce actual fault test results, test counts, or exit codes. Do not fabricate test classes/results or mark this matrix complete. A repository runner must implement and execute these cases, then replace NO with run ID, test name, assertion result, artifact digest and exact integrity/anchor outcome.
