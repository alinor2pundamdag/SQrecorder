# SQMOTION v1 — normative contract

Status: normative GitHub-track contract; implementation adapters remain batch-scoped.
Scope: startup/splash motion only. This contract must not introduce work on the audio-capture hot path.

## Semantic state

The shared semantic owner exposes:
- `SplashMotionState`: `IDLE`, `POSTER`, `MOTION_ACTIVE`, `COMPLETED`, `CANCELLED`, `FAILED`.
- `MotionPreference`: `SYSTEM`, `FULL`, `REDUCED`.
- `SplashMotionToken`: immutable request identity, monotonically increasing generation, and the resolved preference at request time.

The platform adapter owns decoder, surface, frame clock, and native playback lifecycle. UI observes semantic state and dispatches intent; it does not directly mutate shared state or capture lifecycle.

## Events and transitions

| Event | Valid source | Result |
|---|---|---|
| `START` | IDLE | POSTER, then MOTION_ACTIVE only after adapter reports playback started |
| `ASSET_READY` | POSTER | MOTION_ACTIVE if preference is FULL and token remains current; otherwise remain POSTER |
| `PLAYBACK_COMPLETED` | MOTION_ACTIVE | COMPLETED |
| `CANCEL` / `NAVIGATE_AWAY` | POSTER or MOTION_ACTIVE | CANCELLED; adapter releases playback resources |
| `PLAYBACK_ERROR` | POSTER or MOTION_ACTIVE | FAILED; show static poster/fallback |
| `RETRY` | FAILED or CANCELLED | POSTER with a new generation token |

Stale callbacks whose generation differs from the active token are ignored. Invalid transitions are rejected without changing state. Terminal states do not restart without a new token.

## Reduced-motion and startup rules

- Resolve `SYSTEM` against the OS accessibility preference before requesting motion.
- `REDUCED` never constructs or starts the video decoder; render the static poster and complete the startup route.
- A preference change to REDUCED while active cancels playback immediately and returns to POSTER.
- Startup and navigation are non-blocking: no waiting for video decode, asset I/O, or animation completion.
- Splash playback is isolated from microphone initialization, PCM queueing, journal writes, and Vault operations. It cannot hold a capture lock, schedule capture work, or change capture state.
- No WebView, network fetch, runtime asset download, audio track, or custom shader is part of v1.
- Interim delivery is poster + native motion. Final asset is owner-provided 7-second, 60-fps silent H.264/AVC MP4 played by MediaPlayer + SurfaceView. This spec does not produce or authorize an asset.

## Conformance

Adapters must test all transition rows, stale-token rejection, reduced-motion decoder bypass, playback cancellation/resource release, failure fallback, and proof that splash callbacks cannot mutate capture state. A contract document alone is not batch acceptance.
