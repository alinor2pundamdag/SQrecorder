# Amendments Register — Canonical A1–A33

A1 — File naming: SQ_YYYYMMDD_HHMMSS_e<epoch>.
A2 — Schema freeze file.
A3 — Journal JSON-per-line + fsync batches.
A4 — Channel IDs: sq_recording, sq_downloads, sq_reminders, sq_errors.
A5 — Strings: English + Filipino (EN+fil).
A6 — R8 base rules at release batch.
A7 — Minimum tests per batch.
A8 — Crash journal local-only; zero upload.
A9 — Recovery key: base32 8×4, shown once.
A10 — Widget refresh is event-driven only.
A11 — Thermal MODERATE=downgrade; SEVERE=stop. Battery ≤5% while unplugged=stop.
A12 — Log tags: SQ_*.
A13 — .sqbackup ZIP contains manifest, recordings, transcripts, checksums.
A14 — FileProvider content-URI only.
A15 — Deep links: sqrec://.
A16 — Asset inventory list.
A17 — Versioning + CHANGELOG per release.
A18 — sw600dp rail navigation.
A19 — Option catalog frozen at 78 (local track).
A20 — Vosk interim ASR behind AsrEngine interface; models download-only.
A21 — Splash: no WebView; interim poster + native motion; final 7s H.264 MP4 via MediaPlayer + SurfaceView.
A22 — Keystore outside project directory + 2 backups + gitignore.
A23 — Release ≤25 MB per ABI split.
A24 — Runtime acceptance = owner-device QA; mark DEVICE-QA PENDING until signed off.
A25 — Gradle/CLI self-verification allowed; never in user-facing scripts.
A26 — TalkBack contentDescription mandatory.
A27 — ABI selection = splits only; no ndk.abiFilters.
A28 — Vosk 0.3.75 + JNA pinned from POM.
A29 — Resume-sequence rule.
A30 — Documentation honesty enforced.
A31 — E3 = waveform FPS cap; U2 = waveform style (local track).
A32 — Closure evidence set mandatory.
A33 — ABI-conditional 16 KB policy.


> Supersedes the prior UNKNOWN/noncanonical placeholder. Canonical source: user-conveyed ORD-G-005 planner text; source SHA is this commit.
