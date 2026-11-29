# SQRecorder Splash Animation — Precision Signal Assembly

## Purpose and status

This file specifies the visual reference in [`splash_animation.html`](./splash_animation.html). It is a design specification and acceptance reference only; it is not production animation code and must not be embedded as a WebView-based splash implementation.

## Locked visual parameters

- **Nominal assembly duration:** 700 ms (the five phase milestones culminate at the settle/glow start).
- **Canvas:** 320 × 320 CSS px; SVG viewBox 400 × 400.
- **Palette:**
  - Background: `#282B4A`
  - Outline: `#F1EADA`
  - Trace: `#A8E6CF`
  - Fill: `#C9826B`
  - Final signal-bar color: background `#282B4A`

## Motion sequence and timing

| Phase | Time | Motion | Timing / easing |
|---|---:|---|---|
| 1 — Hexagonal outline | 0–100 ms | Outline fades from transparent to visible | 100 ms, `ease-out`, delay 0 |
| 2 — Cyan trace | 100–350 ms | Trace draws along the hexagon using dash offset | 250 ms, `ease-in-out`, delay 100 ms |
| 3 — Signal bars assembly | 350–600 ms | Three bars scale vertically into place, staggered | Each 150 ms, `cubic-bezier(0.34, 1.56, 0.64, 1)`; delays 350 / 400 / 450 ms |
| 4 — Color fill | 500–650 ms | Hex fill reveals; bars transition to dark final color | 150 ms, `ease-out`; fill delay 500 ms, bars delay 550 ms |
| 5 — Settle and glow | Begins at 700 ms | Ring pulses gently and loops | 2500 ms, `ease-in-out`, infinite; opacity 0.2→0.5→0.2 and scale 0.95→1.05→0.95 |

The provided source is authoritative for exact CSS values and animation delays. Phase ranges describe the intended visual beats; individual bar animations are staggered and therefore overlap. The settle/glow is a continuing idle treatment after the 700 ms assembly milestone, not part of a finite one-shot endpoint.

## Browser compatibility

The reference uses inline SVG, CSS animations/keyframes, CSS transforms, cubic-bezier easing, and SVG/CSS filter effects. It is intended for current evergreen Chromium, Firefox, and Safari browsers with SVG and CSS animation support. No external libraries, fonts, network assets, or build step are required.

Compatibility is specified, not empirically certified in this repository: a browser-render check must be recorded separately before claiming tested browser support. The `REPLAY` control reloads the single HTML document.

## Acceptance criteria

1. Background and shapes use the locked palette above.
2. The sequence visually reads as outline → cyan trace → staggered signal bars → coral fill/dark bars → glow settle.
3. Phase timings and easing match the source CSS.
4. The file opens directly as a standalone HTML document without external dependencies.
5. Production implementation remains platform-native and follows the separately locked SQRecorder splash contract; this HTML is not a production dependency.
