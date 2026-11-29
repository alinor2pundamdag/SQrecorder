# ORD-G-006 fault-injection matrix and evidence

Evidence status: source/test inventory only until exact final-head CI executes. No physical crash, ENOSPC device, or owner-device run is claimed here.

| Fault point | Expected integrity label | Required recovery/result | Existing source/test evidence | ORD-G-006 status |
|---|---|---|---|---|
| Crash-cut during encrypted chunk write | UNKNOWN for incomplete terminal chunk; prior authenticated complete chunks may be recovered only after full verification | Keep .sqve.part + SQJ; verify all chunk records/tags/footer; never finalize truncated stream | SqveV2EncryptedWavSink.verifyFinished enforces framing, sequence, tag decrypt, footer count/length/digest/EOF; sink test covers tamper | Truncated-final-chunk test and crash-cut device run pending |
| ENOSPC while writing stage | WARNING if orderly stop and frame loss accounted; otherwise UNKNOWN | No final publish; append integrity incident if journal writable; preserve stage and journal; never mark finalized | core/durable-store: streaming_writer_failure_preserves_stage_and_never_commits; new injected_enospc_after_partial_stage_write_preserves_bytes_and_never_commits | Added; exact-head test output pending |
| Force-stop/process death | UNKNOWN until SQJ and encrypted artifact reconciled | Read-only startup scan; no truncation, deletion, overwrite or auto-promotion; authenticated recovery must classify partial/final/orphan | CaptureForegroundService.inspectUnfinishedCaptureJournals; CaptureSessionJournal.scan; staged_recovery_is_not_deleted | Owner/device force-stop and authenticated reconciliation pending |
| Sink consumer failure | KNOWN_GAP only if failed block sequence/frame range proven; otherwise UNKNOWN | Stop/unblock producer; queue drain fails closed; do not finalize; preserve partial + incident | CaptureQueuePump.consume/onConsumerFailure; native queue terminal failure; bounded_capture.rs queue-fault tests | App-level sink failure test and exact-head runtime pending |
| Queue overrun/contention | KNOWN_GAP when queue event identifies lost submission; UNKNOWN if event metadata itself overflows | Controlled stop, terminal queue state, integrity incident; no silent drop and no CLEAN finalized take | bounded_capture.rs: overflow_fails_closed_and_records_integrity_flag, producer_never_waits_on_consumer_lock_and_fault_is_terminal, event_overflow_fails_closed_and_preserves_queue_integrity_signal | Source tests exist; exact-head run pending |

## Publication crash windows

| Cut | Required state classification |
|---|---|
| Before stage sync | Stage may be incomplete; UNKNOWN; preserve |
| After stage sync, before verification | Staged candidate; WARNING/UNKNOWN until authenticated full verification |
| After verification, before no-clobber publish | Verified stage; recovery may retry only after re-verification and identity binding |
| After final hard-link/publish, before parent fsync | UNKNOWN durability; preserve both names if present |
| After parent fsync, before stage unlink | Final + stage same inode/content; reconcile idempotently; do not overwrite |
| After stage unlink, before second parent fsync | Final present; durable state must be rechecked |
| After publish, before SQJ completion record/anchor | Final present + journal incomplete; append completion only after artifact/header/footer/hash re-verification and exact session binding |
| After SQJ completion/anchor | CLEAN only if final artifact verifies, journal chain and anchor verify, and all capture intervals are accounted |

Batch gate: each row requires executable test or DEVICE-QA evidence, integrity-label assertion, preserved evidence path, and exact final-SHA CI result. Existing source tests are not substitute for all rows.
