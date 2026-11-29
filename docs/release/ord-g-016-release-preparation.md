# ORD-G-016 Release Engineering Preparation

Status: PREPARATION ONLY — not a release artifact or complete platform-wide SBOM.
Generated from repository manifests at source SHA d8f8e57782b8a24f9299ea0d449b9dabb270a762 on 2026-11-29.
Source: https://github.com/alinor2pundamdag/SQrecorder

## Inventory coverage

- Cargo.lock: 69 package entries (including 7 first-party workspace crates); exact versions below.
- Android/Kotlin: direct build/plugin and declared direct test dependencies recorded below.
- Gradle transitive resolution: NOT captured. Repository has no checked-in Gradle dependency lock/verification metadata in the inspected paths. Do not call this inventory complete until a clean Gradle dependency resolution/export is attached.
- OS/toolchain package closure, Android SDK/NDK component hashes, container image digests: not fully pinned in one provenance artifact; see provenance.
- This inventory is not a vulnerability scan and contains no license/security clearance.

## Rust locked package inventory (Cargo.lock)

| Package | Version |
|---|---|
| `aead` | `0.6.1` |
| `aes` | `0.9.4` |
| `aes-gcm` | `0.11.1` |
| `block-buffer` | `0.12.1` |
| `bytes` | `1.12.2` |
| `cesu8` | `1.1.0` |
| `cfg-if` | `1.0.5` |
| `cipher` | `0.5.2` |
| `cmov` | `0.5.4` |
| `combine` | `4.6.9` |
| `cpubits` | `0.1.1` |
| `cpufeatures` | `0.3.1` |
| `crypto-common` | `0.2.2` |
| `ctr` | `0.10.1` |
| `ctutils` | `0.4.8` |
| `digest` | `0.11.3` |
| `getrandom` | `0.4.3` |
| `ghash` | `0.6.0` |
| `hybrid-array` | `0.4.15` |
| `inout` | `0.2.6` |
| `itoa` | `1.0.19` |
| `jni` | `0.21.1` |
| `jni-sys` | `0.3.1` |
| `jni-sys` | `0.4.1` |
| `jni-sys-macros` | `0.4.1` |
| `libc` | `0.2.191` |
| `log` | `0.4.35` |
| `memchr` | `2.8.3` |
| `polyval` | `0.7.3` |
| `proc-macro2` | `1.0.107` |
| `quote` | `1.0.47` |
| `r-efi` | `6.0.0` |
| `ryu-js` | `1.0.4` |
| `same-file` | `1.0.6` |
| `serde` | `1.0.229` |
| `serde_core` | `1.0.229` |
| `serde_derive` | `1.0.229` |
| `serde_json` | `1.0.154` |
| `serde_json_canonicalizer` | `0.3.2` |
| `sha2` | `0.11.2` |
| `sqrec-audio-dsp-graph` | `0.1.0` |
| `sqrec-audio-pcm` | `0.1.0` |
| `sqrec-durable-store` | `0.1.0` |
| `sqrec-native-abi` | `0.1.0` |
| `sqrec-session-journal` | `0.1.0` |
| `sqrec-vault-crypto` | `0.1.0` |
| `sqrec-windows-durable-rename` | `0.1.0` |
| `syn` | `2.0.119` |
| `syn` | `3.0.10` |
| `thiserror` | `1.0.69` |
| `thiserror-impl` | `1.0.69` |
| `typenum` | `1.20.1` |
| `unicode-ident` | `1.0.27` |
| `universal-hash` | `0.6.1` |
| `walkdir` | `2.5.1` |
| `winapi-util` | `0.1.11` |
| `windows-link` | `0.2.1` |
| `windows-sys` | `0.45.0` |
| `windows-sys` | `0.61.2` |
| `windows-targets` | `0.42.2` |
| `windows_aarch64_gnullvm` | `0.42.2` |
| `windows_aarch64_msvc` | `0.42.2` |
| `windows_i686_gnu` | `0.42.2` |
| `windows_i686_msvc` | `0.42.2` |
| `windows_x86_64_gnu` | `0.42.2` |
| `windows_x86_64_gnullvm` | `0.42.2` |
| `windows_x86_64_msvc` | `0.42.2` |
| `zeroize` | `1.9.2` |
| `zmij` | `1.0.23` |

## Android/Kotlin direct declarations

- Kotlin Multiplatform Gradle plugin: 2.4.21
- Android Kotlin Multiplatform library plugin: 9.3.0
- Android application plugin: 9.3.0
- Android app: compileSdk 36, minSdk 23, targetSdk 36; Java compatibility 17
- Gradle wrapper/action version in CI: Gradle 9.7.0; setup-gradle action v6.4.1 (pinned commit in workflow)
- JUnit: 4.13.2
- AndroidX test runner: 1.6.2
- AndroidX test ext JUnit: 1.2.1
- CI action refs are SHA-pinned in workflow; see workflow files for source versions.

## Release notes draft

- SQVE v2 is the intended new-write/finalization format; SQVE v1 is legacy read/verification only. No downgrade.
- Encrypted capture sink and SQJ durability/recovery are in integration progress; no production-ready claim.
- API23 authentication gate is infrastructure debt; API36 exact-head CI has one observed green run at this source SHA.
- Known blockers: full SQJ commitment binding/reconciliation, completed fault matrix with executed tests, independent security review, physical-device QA, complete resolved SBOM/provenance and final two-Android-green gate.
- Breaking changes: none declared for this candidate; compatibility policy still requires reviewer confirmation before release.

## Release checklist

- [ ] Complete and execute all fault-matrix cases with recorded outputs/labels/anchor states.
- [ ] Generate complete resolved SBOM for Cargo + Gradle/platform dependencies; scan and review licenses/CVEs.
- [ ] Reproducible release build and provenance attestation.
- [ ] Record public signing-certificate/key fingerprint from release-signing owner (never upload private key).
- [ ] Independent crypto review completed and findings resolved.
- [ ] API23 secure-lockscreen gate passed on provisioned runner (or explicit accepted release waiver by owner; currently blocked).
- [ ] Two consecutive Android workflow successes at same final SHA; second run ID distinct.
- [ ] Physical-device QA matrix passed.
- [ ] User QA and accessibility/privacy review passed.
- [ ] PR #7 approved and merged only under a separate release authorization.

No release package or signing operation was performed by this preparation commit.
