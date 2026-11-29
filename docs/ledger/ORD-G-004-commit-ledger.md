# SQRecorder Git Commit Ledger — ORD-G-004 refreshed

Generated from GitHub commit history (author timestamp in UTC; author name; exact first-line subject). No chat-memory chronology.

## Current refs and set accounting
- Main history snapshot HEAD `b758efd3411010aaaa2ac3f4415ed89cb44177ff`: 39 commits.
- PR #2 head `d2a2489fe533a4b751fdcd5786977fd1b7687627`: 218 PR commits returned across pages (100+100+18).
- PR #7 head `897cde0a5e5df261a379a1b4e9c229ed42e1c363`: PR metadata reports 344 commits. Candidate history 559 minus B4 base history 219 = 344 candidate-exclusive commits, matching PR #7 commit count. The REST PR-commits endpoint caps results; commit-history set difference recovered the full list.
- Scope is all main commits plus all PR #2 and PR #7 commits. Not every unrelated branch is separately enumerated.

## Main — 39 commits
| SHA | Author date UTC | Author | Subject |
|---|---|---|---|
| `b758efd3411010aaaa2ac3f4415ed89cb44177ff` | 2026-11-29T00:35:50Z | Bannerism1 | docs(audit): update ORD-G-003 for API23 workflow fix and current candidate |
| `52c03ea619c6dfd9017dde79722d035fee3155ba` | 2026-11-29T00:34:15Z | Bannerism1 | docs(ledger): reconstruct complete main and PR commit histories |
| `291ed8c417ccdcb2575f8faef1f9f2e09d50592a` | 2026-11-29T00:33:01Z | Bannerism1 | docs(state): record active-job log access error and stop protocol |
| `b238b5ef0f5a063979f3875c737905d981876350` | 2026-11-29T00:32:53Z | Bannerism1 | docs(ledger): record final disclosure and state snapshot commit |
| `7ad413e3b8dbbd00e79844ef70c4f9ff87574447` | 2026-11-29T00:32:30Z | Bannerism1 | docs(state): finalize ORD-G-004 main snapshot and live CI state |
| `a809476565575812ba1570dc2780128383b3b208` | 2026-11-29T00:32:19Z | Bannerism1 | docs(ledger): append final state and disclosure snapshot commits |
| `eb45b51f0e7e2d5295ffe14a488f2db45bf5b0bd` | 2026-11-29T00:32:11Z | Bannerism1 | docs(audit): snapshot exact synchronized main and pending Android retry |
| `60affce57ae7fc33ab73a642cf3522447d08c230` | 2026-11-29T00:31:51Z | Bannerism1 | docs(state): close ORD-G-004 sync with latest main SHA and PR checks |
| `ea14c6cc13c16cf3645a1a220db3e0f03113ae40` | 2026-11-29T00:31:39Z | Bannerism1 | docs(ledger): record latest disclosure and prior ledger commits |
| `55c9723abdf4645f190e63a0549d41caa0e8b90a` | 2026-11-29T00:31:32Z | Bannerism1 | docs(audit): reconcile ORD-G-003 with current PR checks and main sync |
| `018e2dada949a4fd7e0f4f0111b7511c958a729f` | 2026-11-29T00:31:01Z | Bannerism1 | docs(ledger): record state refresh and current evidence commit metadata |
| `6ac74ed266b4e1a950b0db572542060e1f1162c1` | 2026-11-29T00:30:56Z | Bannerism1 | docs(state): update main snapshot and live API23 retry progress |
| `33b16221a93d0e6aaf9e0e6ea7b2c5e48419c200` | 2026-11-29T00:30:38Z | Bannerism1 | docs(ledger): append governance state and disclosure commit metadata |
| `52e8f7cada13547d57cd4a5f1aa2e1ae1850c969` | 2026-11-29T00:30:31Z | Bannerism1 | docs(audit): append ORD-G-004 exact-head refresh overlay |
| `00d457556a692f061e9295cf8a21b2b19bfa30ff` | 2026-11-29T00:29:54Z | Bannerism1 | docs(state): record ORD-G-004 current heads and exact CI evidence |
| `f8f6dd68dd3055ef89d1015f7b1e3d9209d0ed11` | 2026-11-29T00:29:35Z | Bannerism1 | docs(ledger): reconstruct main history and candidate delta from Git metadata |
| `653605ed31a06113111c1f9bc48d79003b3d890e` | 2026-11-29T00:29:26Z | Bannerism1 | docs(audit): refresh ORD-G-003 to current main and candidate heads |
| `75fa18d36120eb16edf7832491a9ad81e5eab4d9` | 2026-11-29T00:28:03Z | Bannerism1 | docs(readme): distinguish current Rust main from unreleased candidate work |
| `81094dfb2762f0a7e65b28ff5aa54fe78e0318df` | 2026-11-29T00:27:54Z | Bannerism1 | docs(governance): mark missing canonical master plan explicitly |
| `24382061ef83272fac947ea0ac058d60243d8eba` | 2026-11-29T00:27:52Z | Bannerism1 | docs(governance): initialize review and gate evidence register |
| `28c1ddebe2012bcded4792277e3e8549e7150bbb` | 2026-11-29T00:27:50Z | Bannerism1 | docs(governance): establish honest amendment register |
| `358971432416ebaf56f32cc9a4bcb95db4f7424a` | 2026-11-29T00:27:48Z | Bannerism1 | docs(governance): register ORD-G-004 and unresolved ORD-G-001 |
| `81d3bae73427581e6f844cb9355ec28c72fab7df` | 2026-11-29T00:27:46Z | Bannerism1 | docs(governance): add verified execution rules to main |
| `1ca46e8413759e595c94b49f3df9444c02bf0ee7` | 2026-11-27T05:55:25Z | Bannerism1 | docs: refresh B4 gate with verified journal CI evidence |
| `de641da53976d70ddfecbcc83135d426504d7785` | 2026-11-27T05:48:32Z | Bannerism1 | ci: add explicit workspace compile gate |
| `a10dc13e125c6c9015c025ffa990b165b0f39e88` | 2026-11-27T05:48:26Z | Bannerism1 | style: satisfy rustfmt journal validation |
| `87dcc87e63e34418766cb4d2cc31328dc9fe3e22` | 2026-11-27T05:48:15Z | Bannerism1 | ci: execute all journal test targets on current source |
| `64a4f4e10a2055403f63ba8d8bcd93e673206215` | 2026-11-27T05:47:57Z | Bannerism1 | fix: correct scanner escape byte literal from CI compiler result |
| `d3cf03bab9801b23454aea05a10473d34cf7d78c` | 2026-11-27T05:47:35Z | Bannerism1 | fix: format journal scanner and validate payload once |
| `638f510fadd4bd933593e49881205ca60dd5b2dd` | 2026-11-27T05:47:18Z | Bannerism1 | ci: separate formatting and journal test gates |
| `d7598e8866183dd6c7bd86c535b541e104fb6cd3` | 2026-11-27T05:46:57Z | Bannerism1 | docs: define evidence-based B4 full acceptance gate |
| `3e044a3712bf684102684287fdb91ad30acb516b` | 2026-11-27T05:46:48Z | Bannerism1 | security: pin checkout action and remove mutable toolchain action |
| `7888af2079429ff778ebcfac4ca69e34b5384e5f` | 2026-11-27T05:46:29Z | Bannerism1 | ci: add executable B4 journal acceptance gate |
| `44bba0cee6cb5fd58ce1fba5b02c59c73ca285b2` | 2026-11-27T05:46:23Z | Bannerism1 | build: wire session journal into workspace |
| `ca16cf5e380aaafda029bd6cebe18e6445fa87f9` | 2026-11-27T05:46:20Z | Bannerism1 | build: establish Rust workspace for B4 journal verification |
| `91c810a97e10338ab3cc226fae1f2bccbbcaf6d9` | 2026-11-27T05:37:08Z | Bannerism1 | fix: escape JSON scanner backslash byte literal |
| `910eb03d637f27f39e06e6f38ab2e9131ff4cb99` | 2026-11-27T05:36:50Z | Bannerism1 | docs: lock Android release signing continuity policy |
| `4ea0d815f004cc4f3334e1397de9ebda620bf0bc` | 2026-11-27T05:36:44Z | Bannerism1 | security: reject duplicate JSON keys in journal payloads |
| `c3e9c42dbf967bf651f1c3de99f23e3a15946705` | 2026-11-26T11:30:56Z | Alinor2pundamdag | Initial commit |

## PR #2 — 218 commits
| SHA | Author date UTC | Author | Subject |
|---|---|---|---|
| `2f5856cac7ca6aba9b9919e2447aba5274a1de98` | 2026-11-26T19:25:33Z | Bannerism1 | build: establish SQRecorder monorepo foundation (B1) |
| `d4fefc8ff2a77f384fa06a512b5cc93d84785fab` | 2026-11-26T19:27:12Z | Bannerism1 | feat: define native ABI v1 and canonical PCM block contract (B2) |
| `44ad72b2eb79639d10a33d80f5086710e1b70215` | 2026-11-26T19:28:13Z | Bannerism1 | test: add native ABI layout and PCM contract fixtures (B2) |
| `2b92a26dc645a1f59d8ca9949fbb0e8134c8c11a` | 2026-11-26T19:28:46Z | Bannerism1 | fix: complete capture lifecycle entry points in ABI v1 |
| `d244658197b12bcaf7ce54e7c8ff66934eee90a7` | 2026-11-26T19:30:05Z | Bannerism1 | feat: add KMP session lifecycle and integrity reducer (B3) |
| `a14273b37b44b8210b74a0cccdbf462b30a4925c` | 2026-11-26T19:33:29Z | Bannerism1 | docs: define Vault envelope and append-only journal contracts (B4) |
| `74d548961d24b0a6d80afffe81192163e1b0165c` | 2026-11-26T19:35:02Z | Bannerism1 | fix: tighten Vault envelope and chunk validation contracts |
| `c0a5da797e0783610c2688994f5bb98189942450` | 2026-11-26T19:35:19Z | Bannerism1 | fix: reject malformed base64 padding in Vault key wraps |
| `000c6e37bf91ac4202f46fdbc4410ae5d9237b2b` | 2026-11-26T19:37:15Z | Bannerism1 | feat: add bounded PCM and preallocated DSP graph foundations (B6) |
| `3d04c419e3bd500fe2d9b57e97bc0050a6475ad9` | 2026-11-26T19:38:04Z | Bannerism1 | fix: make DSP graph preparation allocation-failure safe |
| `d9f8ccc770d4cab9f5505d89c0b640d039e20b72` | 2026-11-26T19:40:06Z | Bannerism1 | feat: add runtime capability selector and model install planner (B7) |
| `2b91d0cfadb2fd31ea2e66d162262e90e8bd1c64` | 2026-11-26T19:41:14Z | Bannerism1 | fix: fail closed on invalid model storage snapshots |
| `518467b4c5d55acbd52f96308f6ec00e73067e11` | 2026-11-26T19:45:26Z | Bannerism1 | feat: add AES-GCM Vault chunk crypto and Rust validation gate (B4) |
| `0cbc6c65bc01bae630b371e69dbcd57e84c2237a` | 2026-11-26T19:47:44Z | Bannerism1 | fix: align Rust validation toolchain with runner release date |
| `a311c5c627e87cd973309c1d57ebd40f03460f16` | 2026-11-26T19:48:35Z | Bannerism1 | ci: format Rust sources and validate lock before committing |
| `6e1c34589ddee2c0fd0e1f15d7065a5e98cd21a9` | 2026-11-26T19:50:21Z | Bannerism1 | feat: implement SQVE v1 envelope writer and authenticated chunk framing |
| `5677d8e51a0125789eee34a4258a3187f0522210` | 2026-11-26T19:50:56Z | Bannerism1 | fix: address DSP graph Clippy findings |
| `a7e294609157b7c9d5fcc94ce0e4f1f510e88442` | 2026-11-26T19:52:55Z | Bannerism1 | fix: adopt current RustCrypto inout API and preserve chunk buffer borrow |
| `0b1e668f888d9030b68b738d08fec8b9f5e826d7` | 2026-11-26T19:53:55Z | Bannerism1 | fix: address PCM Clippy lint and record B4 CI evidence |
| `3c42764e6357d3d72e77b99bb3d7b6f4b9ce4227` | 2026-11-26T19:54:53Z | Bannerism1 | fix: remove Clippy needless borrow in Vault envelope hashing |
| `592c6fa635afeb50a422f0f400152dc8fabf1f79` | 2026-11-26T19:55:18Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `0c474194c19d44bb421fa9a57519a8ac7a92a19e` | 2026-11-26T19:56:22Z | Bannerism1 | feat: require authenticated Vault key sessions and ordered sealing |
| `48fbab5bcac2dbb5dc4138ba923f96bbee8ec863` | 2026-11-26T19:59:33Z | Bannerism1 | feat: add durable hash-chained session journal and recovery scanner |
| `24375ccb3ea81f614874b05cc57ee744e69165bd` | 2026-11-26T20:00:24Z | Bannerism1 | fix: remove unused journal parser helper |
| `b7d8ed111162999363dae0ca1ff9fecafcbdffb0` | 2026-11-26T20:00:48Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `81dfa9a201a1ac3fbf089517e3af21658713273f` | 2026-11-26T20:03:59Z | Bannerism1 | fix: validate journal payload schema and exercise partial-write recovery |
| `01026b54ca3949777f225ab0f6e9c6321507b5b4` | 2026-11-26T20:04:52Z | Bannerism1 | fix: bound journal metadata payloads during write and recovery |
| `562db549e450cc1c2ecb5076182e361f47ed930d` | 2026-11-26T20:05:22Z | Bannerism1 | fix: add missing journal verifier little-endian helper |
| `5584268501b22f5dc1784e41515c12b8c7674114` | 2026-11-27T05:02:20Z | Bannerism1 | test: preserve journal schema in tamper fixture |
| `80d15852b433bc16d2b8878cbfc94541c28e06ab` | 2026-11-27T05:15:56Z | Bannerism1 | test: locate tamper value by payload content |
| `64b22fedfb31ce9976da44e5eaee9bf2d50945d0` | 2026-11-27T05:16:19Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `65d25cf36c9e6abfe6b530eb69d6466e1ccbf4d8` | 2026-11-27T06:55:46Z | Bannerism1 | build(b4): add durable-store to approved workspace |
| `3d81f552d0cd5212745adbd8f8bc9b77a30430bd` | 2026-11-27T06:55:49Z | Bannerism1 | build(journal): pin JCS implementation in approved workspace |
| `ac3f9c83aa8e60bdf58fba31e83c18abc0d14c46` | 2026-11-27T06:55:52Z | Bannerism1 | feat(b4): add durable promotion and recovery crate |
| `fc0e3542ff762864697f72eac7d1fc4c13d1048e` | 2026-11-27T06:55:54Z | Bannerism1 | feat(b4): add durable promotion and recovery implementation |
| `ba7c41ecfe4ad86d69c78485f1c66c5bf926e59d` | 2026-11-27T06:55:57Z | Bannerism1 | feat(b4): harden approved SQJ journal and restart recovery |
| `bbfd05d1e2fb54f4c947e0be937fded26f8f9395` | 2026-11-27T06:57:05Z | Bannerism1 | ci(b4): validate hardening branch with pinned Rust contracts |
| `ff479172179e631af276abfc2eaab5bdb39ad4d3` | 2026-11-27T06:57:08Z | Bannerism1 | test(b4): cover empty-journal restart initialization |
| `ebad66cea792b5dcb482273de3d3e9f3c3e8b851` | 2026-11-27T06:57:50Z | Bannerism1 | fix(b4): satisfy strict Clippy error construction |
| `490ba9934ebdbd56d5c3e30ad19fa994f4ed5b3e` | 2026-11-27T06:58:11Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `edfb70005d5dedd400025416ec1bcad541306fd9` | 2026-11-27T06:58:38Z | Bannerism1 | test(b4): prove recovery discovery ignores symlink candidates |
| `281dca9d21633a16b93e92e761289e171ee4b200` | 2026-11-27T07:01:31Z | Bannerism1 | build(android): pin official KMP Android library plugin |
| `a2cf56797513271dd249ef7aaa440d73287e50e9` | 2026-11-27T07:01:33Z | Bannerism1 | build(android): include Vault Keystore KMP adapter |
| `4e80aa0067fee043ccd0771fd8a57eb7ee702acc` | 2026-11-27T07:01:35Z | Bannerism1 | feat(b4): add Android Vault Keystore adapter module |
| `0045e820cea3b73156d812b638ae3c5236ef0ee1` | 2026-11-27T07:02:27Z | Bannerism1 | feat(b4): implement authenticated Android RSA-OAEP Vault key access |
| `12f5d9025778d2d7beade6ea0b75484f7456aced` | 2026-11-27T07:03:11Z | Bannerism1 | testability(b4): expose internal OAEP contract helpers |
| `1a8ba2a8cad0313eb009297cd0f30ae4c8674610` | 2026-11-27T07:03:21Z | Bannerism1 | test(b4): pin Android OAEP key-wrap contract |
| `85d6f219b7883cb4a63082b2e56ef4c48e4da84f` | 2026-11-27T07:03:35Z | Bannerism1 | ci(b4): compile Android Keystore adapter and contract tests |
| `ecb17c83cd8f75d3afdd20d9a8ad4187cfebf961` | 2026-11-27T07:03:42Z | Bannerism1 | cleanup(b4): remove unused OAEP label cache |
| `ac187f0d799e4854f648cbfe87109eeea6f19730` | 2026-11-27T07:03:45Z | Bannerism1 | test(b4): assert non-secret key identifier format |
| `13a0c0074a5e46b8f5f05c29b7796b5ab1e44925` | 2026-11-27T07:03:52Z | Bannerism1 | build(b4): enable Android host tests explicitly |
| `a39bba9ee056d11e465d0951dc89a0a3d926481a` | 2026-11-27T07:03:55Z | Bannerism1 | test(b4): clean identifier contract assertions |
| `a5b01b54bc907d69ac62fb6d3c0c0bcfd7901373` | 2026-11-27T07:04:38Z | Bannerism1 | fix(b4): enforce SQVE MGF1-SHA256 on API 35+ only |
| `a7b5746a835c9c3c191944a784ef10730a1b0363` | 2026-11-27T07:04:52Z | Bannerism1 | ci(b4): cancel superseded Android validation runs |
| `5e1d0d9c7d049359ce55f537687eca11584a231d` | 2026-11-27T07:05:16Z | Bannerism1 | fix(build): configure Android-KMP host test source set |
| `be5e99978b3973ee7afe5728cc0624f9301573d0` | 2026-11-27T07:06:57Z | Bannerism1 | security(b4): block incompatible SQVE v1 OAEP key generation |
| `5bb7f63797ddce036e40cdfa31ae34ba9cdf3201` | 2026-11-27T07:06:59Z | Bannerism1 | test(b4): pin Android Keystore OAEP incompatibility gate |
| `4e61bb53cc7913de53aa8082511d35e79d092037` | 2026-11-27T07:08:08Z | Bannerism1 | build(b4): expose domain contracts to Android KMP target |
| `d6b3c3e55a5f9749f70f4d79ffb437de53185efd` | 2026-11-27T07:10:19Z | Bannerism1 | fix(kmp): correct safe key-id character predicate |
| `13c82b14abba0f06fbbe2822be94e490722f96c9` | 2026-11-27T07:13:03Z | Bannerism1 | docs/security(b4): gate incompatible OAEP contract and record validation |
| `dd2a1d6c3304e4da8877ec69e8cc5fb0c8553a53` | 2026-11-27T07:15:28Z | Bannerism1 | feat(b4): add authenticated journal anchor signer and gate OAEP |
| `35ab7dec46dba858382b2b9a2c676ec494ea436f` | 2026-11-27T07:16:02Z | Bannerism1 | test(b4): use byte-array prefix assertion for anchor domain |
| `bdda2b92b90cb5b3cc979180383f1c9cf046a4a0` | 2026-11-27T07:17:53Z | Bannerism1 | feat(b4): expose opaque Vault key and chunk ABI |
| `b592808ffa86f86b56d1885942e9e8dd9d4b0228` | 2026-11-27T07:18:12Z | Bannerism1 | fix(abi): align Vault status and handle lifecycle tests |
| `7b1487a61e23dbb54e8fa913fa62d940af380171` | 2026-11-27T07:18:41Z | Bannerism1 | feat(b4): expose native DEK handle destruction contract |
| `8bb691b74d0933334dea1d03e3226fcea9f1914b` | 2026-11-27T07:18:44Z | Bannerism1 | feat(b4): connect KMP Vault provider to native ABI bridge |
| `93dfd25aadecb0a62d7d3654445bcee4b51d4fe7` | 2026-11-27T07:19:04Z | Bannerism1 | fix(ffi): parenthesize capacity cast for Rust parser |
| `f901692dbcc3a28644cfe69da0bab5aa96e62a85` | 2026-11-27T07:19:52Z | Bannerism1 | fix(abi): use current atomic handle allocator API |
| `d99f5e6e0992e0f6bbaf1dd5c5f5c5782e86ab9e` | 2026-11-27T07:20:38Z | Bannerism1 | fix(test): remove mismatched generic anchor-key assertion |
| `bc47e16253d29aee99170c06320daf74fb204f48` | 2026-11-27T07:21:00Z | Bannerism1 | fix(abi): preserve Rust 1.88 MSRV in opaque handle allocator |
| `abb17e60535b5fc55b40571945265f9c8d9de55d` | 2026-11-27T07:21:21Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `cbbb9d6c426541cf9b9e2b556a8ee7ae0b19939a` | 2026-11-27T07:23:02Z | Bannerism1 | ci(android): enable branch dependency cache and retry transient Maven failures |
| `7950db6749165747dc855848ae759ad2743a5c1a` | 2026-11-27T07:23:38Z | Bannerism1 | feat(android): export JNI Vault key and chunk bridge |
| `b6ca43124ec1ed9cf2a49e1090dc051a73ad9e06` | 2026-11-27T07:24:41Z | Bannerism1 | fix(jni): import Vault buffer constants into bridge |
| `92f974f82605fe6ca7258254103154580938c531` | 2026-11-27T07:25:13Z | github-actions[bot] | chore: format and lock validated Rust workspace |
| `18e93a138da717fe28ea70611afa4a4b0150615d` | 2026-11-27T07:26:34Z | Bannerism1 | build(android): cross-compile and package Rust Vault JNI with 16 KB alignment |
| `e5391834d3ab3619b472fdf373183d3984576856` | 2026-11-27T07:26:53Z | Bannerism1 | docs(b4): record native ABI/JNI implementation and current gates |
| `a535b663ffed65445a234988d3a292861d54cdf8` | 2026-11-27T07:31:26Z | Bannerism1 | fix(android-ci): restore anchor test import and verify packaged JNI ABIs |
| `42a837614bfbfea6dca5bd7063f36911146760b9` | 2026-11-27T07:34:42Z | Bannerism1 | test(android): exercise JNI Vault bridge on API 36 emulator |
| `12d5920a2112b642c960d751144a82ec815015c6` | 2026-11-27T07:35:53Z | Bannerism1 | fix(test): remove ambiguous generic assertion in anchor key ID test |
| `91b89fa7ab3bb5ab40dc7d146f47ae4ff3db7017` | 2026-11-27T07:40:58Z | Bannerism1 | fix(vault): enforce bounded auth context for every decrypt |
| `b017a778f0653dc7934a6d797d5cf91b9810045f` | 2026-11-27T07:41:05Z | Bannerism1 | test(vault): cover bounded auth context on decrypt |
| `a015597d888b70003fd04e23531adffd489ebf49` | 2026-11-27T07:41:26Z | Bannerism1 | docs(b4): record bounded auth hardening and test coverage |
| `93221e987ad2e0bd540e09287645efb3503120be` | 2026-11-27T07:42:16Z | Bannerism1 | fix(journal): apply bounded auth context to anchor signing |
| `5f754a9fbbfaf94f48edd01c1b2f633c4430375e` | 2026-11-27T07:42:23Z | Bannerism1 | docs(b4): include bounded auth checks for journal anchors |
| `2b5dcfe7f4eda492b58d0bd47c8f75448610b361` | 2026-11-27T07:42:46Z | Bannerism1 | fix(vault): zeroize transient DEK buffers on all exits |
| `4e715b72681ffa6b08999e67cc15ab2728c5f4ce` | 2026-11-27T07:42:53Z | Bannerism1 | docs(b4): record FFI zeroization hardening |
| `6b320baae24bd2d736908160db38aa5bb8449127` | 2026-11-27T08:14:34Z | Bannerism1 | ci(rust): validate PRs without bot-mutating branches |
| `c3eb11ea6dbe1b1a29c708fc298f2880ea122c50` | 2026-11-27T08:15:00Z | Bannerism1 | ci(rust): check exact PR revision with read-only credentials |
| `cd871c6170ebbd656e04472ee82570db6fece6e8` | 2026-11-27T08:15:28Z | Bannerism1 | ci(rust): target main for B4 pull request validation |
| `049045644f40f5d4eb293e452a660860787f8b18` | 2026-11-27T08:16:15Z | Bannerism1 | docs(b4): distinguish historical CI from exact-head verification |
| `3d2fb857642becfb928d2537bf457dd1b084aa02` | 2026-11-27T08:16:51Z | Bannerism1 | docs(b4): correct latest exact-head verification reference |
| `52ce1797579e97f1e3f0fa161b7bc3a241d1a867` | 2026-11-27T08:24:09Z | Bannerism1 | docs(b4): refresh exact-head verification checkpoint |
| `7d43ccc1c435f60d5e8c3256d3aa69148b319293` | 2026-11-27T08:24:29Z | Bannerism1 | fix(b4): coerce zeroizing DEK arrays to byte slices |
| `1a1bc57968d63886ab2b1935773edb254aca6e1c` | 2026-11-27T08:25:14Z | Bannerism1 | test(b4): scope zeroize trait import to key lifecycle tests |
| `69800502d9b1fa322a1d346066e494403391472c` | 2026-11-27T08:26:15Z | Bannerism1 | docs(b4): record verified Rust CI and OAEP provider evidence |
| `e225e1194bcf1de345e3f62ac708bf78bde4a0a1` | 2026-11-27T08:36:39Z | Bannerism1 | test(b4): correct monotonic auth expiry boundary assertion |
| `b3226caf018eb817d4b424f27e924fd4209e175f` | 2026-11-27T08:36:49Z | Bannerism1 | docs(b4): record Android auth deadline test correction |
| `4b208a6c666969d22e8ef6aa70fc41cedd53127d` | 2026-11-27T08:55:54Z | Bannerism1 | ci(b4): enable emulator TCG fallback on hosted runner |
| `2c42593cb040d5a36a92a718997258ebcbf7d799` | 2026-11-27T08:56:14Z | Bannerism1 | docs(b4): record emulator runner failure and TCG fix |
| `97e2b00c9af249d0d92a1cdd14c5e1638187f4a9` | 2026-11-27T09:21:16Z | Bannerism1 | ci(b4): enable KVM before emulator test and extend boot timeout |
| `4a0439b717acad0f7b2e9a94449340d8e5a29c39` | 2026-11-27T09:21:34Z | Bannerism1 | ci(b4): correct emulator workflow timeout YAML |
| `d061d8f07592d054131af5c114963bc780776c50` | 2026-11-27T09:58:13Z | Bannerism1 | Update B4 acceptance evidence and gate checklist |
| `cdd5208f3ad57037a517bd4bc960196ea7fff42b` | 2026-11-27T10:25:06Z | Bannerism1 | docs: approve cross-platform SQVE v2 architecture and compatibility contract |
| `25de1cd2441191a6bec24be35689aaeaccc3be19` | 2026-11-27T10:25:08Z | Bannerism1 | docs: approve cross-platform SQVE v2 architecture and compatibility contract |
| `3b2fdd8a386b17eb27624a4204e0222465b6f0ad` | 2026-11-27T10:25:10Z | Bannerism1 | docs: approve cross-platform SQVE v2 architecture and compatibility contract |
| `eb6fdc0ce07a92e8c1e029cd93b240074f2f2755` | 2026-11-27T10:25:28Z | Bannerism1 | docs: update B4 evidence with PR3 Run36 and approved cross-platform SQVE v2 |
| `827a1ef48dd088ad4d8d9255545040c9a1af7368` | 2026-11-27T10:25:30Z | Bannerism1 | docs: extend system boundaries to all planned SQRecorder platforms |
| `d513bc6018e70a405e0a37ea3fc753f67e94d30a` | 2026-11-27T10:25:32Z | Bannerism1 | docs: clarify SQRecorder cross-platform target architecture |
| `5d080afd6f5de41f714967090a34e9e5ad9cb041` | 2026-11-27T10:27:37Z | Bannerism1 | build: declare shared domain native platform targets |
| `de41039f76db0a74fd4a2698743ae1078dd51c55` | 2026-11-27T10:27:39Z | Bannerism1 | ci: run Android contract gate for architecture and security doc changes |
| `6fd31da7892eae964ad8fa93771b7a1d02f6390e` | 2026-11-27T10:27:41Z | Bannerism1 | ci: include security and architecture docs in Rust contract triggers |
| `28855c6dcc310c3f6d4c33d12dbba4afa855d790` | 2026-11-27T10:27:43Z | Bannerism1 | security: specify SQVE v2 nonce and Android OAEP provider compatibility |
| `2a0fe3ad54535eeff4e61b827f83b8bfa758ed4c` | 2026-11-27T10:27:45Z | Bannerism1 | docs: correct SQVE v1 migration heading |
| `ef1231680b2ae49dde31bafebc63335ae6f7e926` | 2026-11-27T10:27:59Z | Bannerism1 | ci: add cross-platform Rust and KMP contract matrix |
| `9c909ba37321afb74f3942d55219cc304e497269` | 2026-11-27T10:28:21Z | Bannerism1 | docs: distinguish declared KMP targets from verified platform support |
| `982e7fc8c7088e96eeea24bcbffd9363035a30b5` | 2026-11-27T10:28:23Z | Bannerism1 | security: record Android OAEP MGF1 compatibility constraints |
| `7ed9039bce376979b185b7eece201369c99822ec` | 2026-11-27T10:28:26Z | Bannerism1 | security: make Android OAEP provider suite differences explicit |
| `ef8f5124073929aa2785b1d89ada3b1ef2c961f7` | 2026-11-27T10:28:29Z | Bannerism1 | ci: trigger Android contract workflow for architecture docs |
| `23c6f467041b51d8321e57cbe249a5ae7bd401df` | 2026-11-27T10:28:31Z | Bannerism1 | ci: trigger Rust contract workflow for security design changes |
| `44e051ca8b62992b9c9b8d8bcedb904e56013ff1` | 2026-11-27T10:29:30Z | Bannerism1 | docs: record cross-platform targets and exact-head CI status |
| `6bfe0d67c6e60048ef67c5209d3e0b5b405b2e27` | 2026-11-27T10:30:20Z | Bannerism1 | build: include portable capability system in Gradle project |
| `67089dc9c901fc6d42b2eb0bc182511a9b14046b` | 2026-11-27T10:30:22Z | Bannerism1 | build: add multiplatform capability system module |
| `d88e71c55c1bb799336dbf6be721ea516192d3d7` | 2026-11-27T10:30:25Z | Bannerism1 | ci: compile and test capability contracts in Android validation |
| `2458102018495de5804dd5444063ad6b99ef0918` | 2026-11-27T10:30:28Z | Bannerism1 | ci: test capability system across JVM native targets |
| `ad7bffe6359065a4d1bad8ad53a33ad344ff3e79` | 2026-11-27T10:31:10Z | Bannerism1 | feat: add strict cross-platform SQVE v2 metadata contract |
| `1c144dc34d274dcee062beb5538c91e108ee777b` | 2026-11-27T10:31:13Z | Bannerism1 | test: cover SQVE v2 metadata and recipient invariants |
| `7dbe744be5f509b22c38880ed67859193591fc4e` | 2026-11-27T10:31:45Z | Bannerism1 | security: bound and canonicalize SQVE v2 recipient metadata |
| `f9a3039069a3be23d72169109ab1911adf62ac92` | 2026-11-27T10:31:47Z | Bannerism1 | test: strengthen SQVE v2 contract assertions |
| `05120329fb1d57967e5a37a184b92a41c7cc8beb` | 2026-11-27T10:31:49Z | Bannerism1 | security: specify ECDH recipient wrap profile for SQVE v2 |
| `73e0d724f4549294c56e3830e4fb336945dbe4d2` | 2026-11-27T10:31:51Z | Bannerism1 | docs: include compiled capability selector and Vault v2 contracts |
| `9bfbf743e7970803df9bc7d4c96511a9158257c1` | 2026-11-27T10:32:07Z | Bannerism1 | docs: record capability module integration and SQVE v2 shared contract |
| `3b5f7ffaaf8205fc45c213ab991de39726b1f2ea` | 2026-11-27T10:32:36Z | Bannerism1 | ci: avoid requiring simulator runtime for common contract tests |
| `b68e72ad1a4863ec2f34cbdc89b5a4a2e6cc5363` | 2026-11-27T10:32:38Z | Bannerism1 | ci: run domain and capability common test suites |
| `f6f0e4d9242806a2ffd3e12929b7a83babc846fa` | 2026-11-27T10:32:48Z | Bannerism1 | ci: compile Apple test sources without simulator execution |
| `c1f1f5cc8a713e51060c53b2b5806358ccf3c08c` | 2026-11-27T10:33:11Z | Bannerism1 | security: cap SQVE v2 ephemeral public-key metadata |
| `133a9b1294f0786075be9e5e74b7e3da2b4039c0` | 2026-11-27T10:34:04Z | Bannerism1 | docs: record exact B4 source checkpoint and CI execution limitation |
| `86d294e3b13012f1d0c3d6e63b6fcb87dfe1c39e` | 2026-11-27T10:40:57Z | Bannerism1 | ci: include capability module in pull request matrix triggers |
| `f6079b922c4a51c38be621a0a8949887174f00cc` | 2026-11-27T10:40:59Z | Bannerism1 | ci: trigger capability tests on PR and disable checkout credentials |
| `d398a28db9b2a5a54ce88f3385b1ad495a0446f6` | 2026-11-27T10:42:26Z | Bannerism1 | build: enable Android KMP host tests for shared contracts |
| `a92ab84c5a6c7e81491d08b3b3f19ba8afb51785` | 2026-11-27T10:42:28Z | Bannerism1 | build: enable Android KMP host tests for shared contracts |
| `e595a7e59bcfd4646be5c40d299a6c02f54b5a75` | 2026-11-27T10:43:00Z | Bannerism1 | feat: integrate retained-key SQJ anchor verifier into B4 branch |
| `3b8159d62b6a57818790218b40c3221e44770f84` | 2026-11-27T10:43:03Z | Bannerism1 | test: integrate SQJ anchor verifier contract tests into B4 branch |
| `f12cc33002033a40fed50cea3e36290bf3e516c6` | 2026-11-27T10:43:29Z | Bannerism1 | feat: resolve historical journal anchor keys from retained Keystore aliases |
| `fc4950b3ce80125ec6a9183df37454d36212ee8b` | 2026-11-27T10:43:31Z | Bannerism1 | test: cover historical anchor key lookup and fail-closed behavior |
| `d9341840fc36b930a6f89bce1c6393d24be2ca38` | 2026-11-27T10:43:48Z | Bannerism1 | docs: refresh B4 exact-head verification and remaining acceptance blockers |
| `48100d6dd93b97a3f9b6f354d189ec3534a4134a` | 2026-11-27T10:45:19Z | Bannerism1 | feat: add append-only SQJ anchor public-key registry |
| `97921e783f8f2ba7aa0b3ed4628b4f27ef358787` | 2026-11-27T10:45:22Z | Bannerism1 | feat: expose retained anchor key registry from session journal |
| `67157e65fc981088373c5373aff6acca13572eea` | 2026-11-27T10:45:34Z | Bannerism1 | fix: tighten anchor registry parser bounds and magic comparison |
| `92e5a104768d0a20cbc3daa2bc986e75dda2c703` | 2026-11-27T10:46:19Z | Bannerism1 | feat: add portable SQJ anchor metadata and retained-key verifier |
| `74fbb78b7556e3c3368417bc663ba9206b3aee9e` | 2026-11-27T10:46:21Z | Bannerism1 | feat: expose portable SQJ anchor verification contract |
| `c63415481c4221ab171a2ff47f1124c3aac1a13b` | 2026-11-27T10:46:40Z | Bannerism1 | docs: record Rust anchor registry and verifier implementation limits |
| `36c5c0423baebde55a6f09b3df56f0fcb4d0cb8d` | 2026-11-27T10:47:50Z | Bannerism1 | fix: make shared identity wrappers Kotlin/Native portable |
| `196744c13f26e429efb05da00a4596f778211873` | 2026-11-27T10:47:53Z | Bannerism1 | fix: make shared identity wrappers Kotlin/Native portable |
| `556f788f974b4b55b8dfdd751c94b8275bd42807` | 2026-11-27T10:47:57Z | Bannerism1 | fix: make shared identity wrappers Kotlin/Native portable |
| `f9ca9348f3432b7b92214caa7115e60337da1436` | 2026-11-27T10:48:00Z | Bannerism1 | fix: make shared identity wrappers Kotlin/Native portable |
| `7bd27a221daae2acf3baef51bff6e07600e6724e` | 2026-11-27T10:48:34Z | Bannerism1 | style: format anchor key registry for rustfmt gate |
| `f17db436e461c35f9732ab4ebfcc870c62edae7d` | 2026-11-27T10:48:48Z | Bannerism1 | style: format portable anchor verifier for rustfmt gate |
| `678e9f64782e0b70a3d5249e2108efde5e2d2334` | 2026-11-27T10:48:51Z | Bannerism1 | style: format public anchor verifier exports |
| `51dff4d89acd1fefd0d5c1b954606b6b7009d124` | 2026-11-27T10:49:33Z | Bannerism1 | style: resolve remaining rustfmt indentation in anchor registry |
| `e8dbf40cb52a72c48e5412fededb7fea9a6b5c21` | 2026-11-27T10:49:41Z | Bannerism1 | style: align anchor registry parse continuation for rustfmt |
| `fb433b39eb04dd343332f6f9136570089ad02365` | 2026-11-27T10:50:53Z | Bannerism1 | build: add isolated Windows durable rename boundary |
| `1e84670f96a6615148c72c122c3ae5a57909675b` | 2026-11-27T10:50:55Z | Bannerism1 | build: wire Windows write-through rename adapter |
| `e9a3f497900ff50ea604f0122f597b8e0c31dd02` | 2026-11-27T10:50:58Z | Bannerism1 | build: lock Windows durable rename helper |
| `2de1b5c9bce44350161280340ccb133c1fe27a6d` | 2026-11-27T10:51:00Z | Bannerism1 | build: define minimal Windows durable rename crate |
| `8583ec5478a7985763fe7d2c16ce043cdfdc3060` | 2026-11-27T10:51:02Z | Bannerism1 | fix: use MoveFileExW write-through for Windows atomic promotion |
| `6764008d04d83ca0e0d7c1593b78f1d3fb80d928` | 2026-11-27T10:51:09Z | Bannerism1 | fix: use write-through Windows promotion and platform-specific directory sync |
| `3526906c18dca185f03c8a4a4e8c670d56ae383c` | 2026-11-27T10:51:26Z | Bannerism1 | ci: trigger all B4 contract gates for implementation and evidence changes |
| `b80ccb743f4ad2ebbe167c848bbfbac5f0baf054` | 2026-11-27T10:51:28Z | Bannerism1 | ci: trigger all B4 contract gates for implementation and evidence changes |
| `e9a07a7eb417922da5d03e658e3c39cc7819fe9c` | 2026-11-27T10:51:31Z | Bannerism1 | ci: trigger all B4 contract gates for implementation and evidence changes |
| `d700826ef7025a2b02da700920c3da825e724ea0` | 2026-11-27T10:52:16Z | Bannerism1 | style: fix cfg import order for durable store |
| `30004aaf7a82e6ff34d3db72dd1d111ed5a0bd20` | 2026-11-27T10:52:18Z | Bannerism1 | style: format Windows write-through rename helper |
| `51d1d09e6664d3a75aa2f6aa9664735936e1e5a7` | 2026-11-27T10:52:28Z | Bannerism1 | fix: restore durable store crate safety attribute and imports |
| `8466bc5248b4e2db8385df79af9d6e87041ea2a1` | 2026-11-27T10:53:21Z | Bannerism1 | fix: resolve Clippy bounds and unused import in key registry |
| `8a42440ade7c6e23e8259c4343216823f2510349` | 2026-11-27T10:53:23Z | Bannerism1 | fix: replace unit error in portable anchor signing payload API |
| `11492b3d34fc6867ead40686701e2d2866c475af` | 2026-11-27T10:53:45Z | Bannerism1 | feat: export typed anchor payload errors |
| `de30b61cec792a83fc138f1004204114e2c7f4e9` | 2026-11-27T10:54:37Z | Bannerism1 | style: align session journal anchor verifier exports |
| `1947d708e26f8f5f38f45450be01c4f2ead4b956` | 2026-11-27T10:55:29Z | Bannerism1 | fix: import journal sink error only in registry test module |
| `f24decba5865e1f219a85d23d419273fc0c9b38e` | 2026-11-27T10:58:26Z | Bannerism1 | ci: unblock current cross-platform matrix from stale concurrency group |
| `3adf086b027d1d4cffcfed37c40bceb39dbed192` | 2026-11-27T10:58:42Z | Bannerism1 | ci: synchronize all B4 contract workflows on workflow changes |
| `d1dc72384da05574afff79022b5e70bcd373298f` | 2026-11-27T10:58:45Z | Bannerism1 | ci: synchronize all B4 contract workflows on workflow changes |
| `663b809c257628d7d2f68103a1c3cea43c5bc63e` | 2026-11-27T10:58:47Z | Bannerism1 | ci: synchronize all B4 contract workflows on workflow changes |
| `c5a10efaaf4e749dde8e6c47e790c3a883530296` | 2026-11-27T10:59:29Z | Bannerism1 | feat: implement portable model install storage and trust planner |
| `19609e898ad90ec6ed3d4736b7ef933bfe1185b4` | 2026-11-27T10:59:32Z | Bannerism1 | test: cover model install planner overflow trust and idempotency |
| `4997fbd4ca44df0ead68eafe181124ea637d5daa` | 2026-11-27T10:59:50Z | Bannerism1 | ci: validate Rust contract gates alongside shared KMP changes |
| `1733db56a33c031273962c244778353a2dc9e3f5` | 2026-11-27T11:01:41Z | Bannerism1 | test: identify cross-platform durable promotion fault boundary failures |
| `1ce88b75082e62af29580d1357bf4055e3f6ce79` | 2026-11-27T11:02:19Z | Bannerism1 | style: format fault-injection diagnostic assertion |
| `31bab8539af221f576a56cd2cfb2f69bb73b790d` | 2026-11-27T11:06:19Z | Bannerism1 | ci: keep Android gate focused on JVM contracts and Android adapter |
| `44776e55505c7c1531ebf35162b81ca523130833` | 2026-11-27T11:07:53Z | Bannerism1 | docs: consolidate B4 implementation evidence and remaining gates |
| `6759dce49c2bd13ee4665560833e5d5d6492e23a` | 2026-11-27T11:08:13Z | Bannerism1 | ci: run Rust validation on B4 evidence updates |
| `4784ff128fd016d13337c5971de1f252a6107671` | 2026-11-27T13:39:37Z | Bannerism1 | docs(b4): record current exact-head evidence gap |
| `0bbda73c60cacbcbcc87d0d7f3ff222b59e3a0a5` | 2026-11-27T14:27:25Z | Bannerism1 | test(durable-store): isolate injected parent-sync failure on Windows |
| `28f1db5f846bf9a0a2c74f7d449e99d2b8414910` | 2026-11-27T14:27:34Z | Bannerism1 | docs(b4): record Windows durability test repair and rerun gate |
| `89ce951e51b98b6a837a98f2266889e72cfd6231` | 2026-11-27T14:28:07Z | Bannerism1 | test(durable-store): clarify platform-independent parent-sync fault boundary |
| `8e086020c23bef2eb3b355386b5106e5eaf7c002` | 2026-11-27T14:32:20Z | Bannerism1 | docs(b4): record passing Windows cross-platform durability rerun |
| `013e236b108259e4d1333cc3afb3817a9cec6b9f` | 2026-11-27T14:33:48Z | Bannerism1 | test(durable-store): model post-promotion state without Windows test rename |
| `2c45e2ea16e2ca238090da50abad59c04c11343a` | 2026-11-27T14:38:02Z | Bannerism1 | feat(durable-store): add bounded-memory streaming promotion |
| `04c35730c14a1a185c6f90d111e4c19fc9789fec` | 2026-11-27T14:38:54Z | Bannerism1 | style(durable-store): apply rustfmt to streaming promotion tests |
| `63b9f049cb10954dd6a715e3e3f732646f34cd94` | 2026-11-27T14:39:45Z | Bannerism1 | feat(vault): add bounded-memory SQVE v1 envelope verification |
| `ef5774729040f3c0b9e524f16958c033ae86109e` | 2026-11-27T14:39:57Z | Bannerism1 | fix(vault): use pattern assertions for envelope verification errors |
| `592bfab7b944f507e0abcf5d44b9cc7eebe4a779` | 2026-11-27T14:40:46Z | Bannerism1 | style(vault): apply rustfmt to SQVE verifier |
| `16cc302de870f1410362396e5bf2a01f08431d3d` | 2026-11-27T14:41:09Z | Bannerism1 | fix(vault): bound recipient count by serialized header size |
| `4efd0a1f7b217bb1305209adaeaa391722595257` | 2026-11-27T14:42:19Z | Bannerism1 | feat(vault): encrypt PCM streams with bounded reusable chunk buffer |
| `08aa9dd2c37b735559a5d586c10f7ee989d66ee5` | 2026-11-27T14:43:23Z | Bannerism1 | style(vault): apply rustfmt to streaming PCM encryption |
| `50c11cfc395ac372438e893e9de9bf1301e336b0` | 2026-11-27T14:43:49Z | Bannerism1 | fix(vault): distinguish truncated PCM from source I/O errors |
| `2fdc3667659f197c814371ca7b32051900384356` | 2026-11-27T14:44:54Z | Bannerism1 | feat(storage): add atomic no-clobber promotion primitive |
| `8c565a3983e4d72ad3de1f976a3630df1fbc679c` | 2026-11-27T14:45:09Z | Bannerism1 | feat(durable-store): promote new encrypted artifacts without clobber |
| `c6583f98659882a9903fc0981ed29fee38a07cf9` | 2026-11-27T14:46:36Z | Bannerism1 | style(storage): apply rustfmt to no-clobber promotion |
| `d550b32744bd17bfbdd62c4361ed6eca211f23f3` | 2026-11-27T14:47:15Z | Bannerism1 | style(storage): match rustfmt conditional brace layout |
| `81d8759df022c1f9a7f6a48b41b072a2094d0cdb` | 2026-11-27T15:18:35Z | Bannerism1 | docs(b4): record exact-head green CI and SQVE v2 scope |
| `aa153091449a56e1a8b697cb78384266a87270b2` | 2026-11-28T04:28:01Z | Bannerism1 | docs(b4): reconcile exact-head CI run evidence |
| `90adda9849bec1e61ebcbcbda31f82f6dd7515ec` | 2026-11-28T05:36:05Z | Bannerism1 | docs(b4): reconcile exact-head CI and remaining release gates |
| `5b4d01cdc1d5567a6836b90f2c08e44f8b64a58a` | 2026-11-28T05:38:11Z | Bannerism1 | test(durable-store): isolate parallel temp directories |
| `18277fe3a98d822e158241794ddc1faa2012d288` | 2026-11-28T05:39:02Z | Bannerism1 | style(durable-store): apply rustfmt to isolated fixture |
| `7be75c648abaafd92a103c830c20f08ca0b73013` | 2026-11-28T06:19:56Z | Bannerism1 | docs(security): lock SQVE v2 as current write format |
| `e0039cf6985a6a4542ba070917202c81d53648e3` | 2026-11-28T06:19:59Z | Bannerism1 | docs(b4): clarify SQVE v2 locked target |
| `01a910696dd803949c3c6a4b263709187ead7b45` | 2026-11-28T06:20:51Z | Bannerism1 | docs: declare SQVE v2 current locked write target |
| `d2a2489fe533a4b751fdcd5786977fd1b7687627` | 2026-11-28T08:16:20Z | Bannerism1 | docs(b4): cross-reference SQVE v2 streaming implementation evidence |

## PR #7 — 344 candidate-exclusive commits
| SHA | Author date UTC | Author | Subject |
|---|---|---|---|
| `897cde0a5e5df261a379a1b4e9c229ed42e1c363` | 2026-11-29T00:35:24Z | Bannerism1 | docs(validation): update exact-head API23 failure and CI correction |
| `efd29ed288084c3e001c05360e482cb873accfbe` | 2026-11-29T00:35:22Z | Bannerism1 | docs(b4): record repeated API23 PM failure and bounded CI recovery |
| `8e0be2d12f87b92e5489eb16b8d9b1074332a1c0` | 2026-11-29T00:35:05Z | Bannerism1 | ci(android): recover once from API23 package manager install failure |
| `b13c09faffc3ff46f23d4a91d531bca03ae7bb83` | 2026-11-28T15:12:22Z | Bannerism1 | docs(validation): record ORD-G-003 and API23 retry evidence |
| `89a4b786e386983183c451162a1050f9a45351b9` | 2026-11-28T15:11:40Z | Bannerism1 | docs(audit): finalize ORD-G-003 disclosure and ledger |
| `88198ba3479aab035ce356db40d3f97d0d6ff8ee` | 2026-11-28T15:11:07Z | Bannerism1 | docs(audit): append verified governance bootstrap ledger |
| `80abe5ba44d1a991a5654c211c78133777b3aff9` | 2026-11-28T15:10:36Z | Bannerism1 | docs(governance): bootstrap records and ORD-G-003 disclosure |
| `450fabc9263368a9e366df834e1aad9c3815f425` | 2026-11-28T14:46:34Z | Bannerism1 | docs(validation): record exact SQVE test fixture root cause |
| `da15fc0b16a5284fbef6c23ac4591b0e26fb3940` | 2026-11-28T14:45:59Z | Bannerism1 | test(android): use valid even PCM length in SQVE sink fixture |
| `4bde03e39608929b73a5aaa28f34d66640a46b9e` | 2026-11-28T14:34:51Z | Bannerism1 | docs: refresh B4 evidence with Android CI failure and correction |
| `0c4beeb9e755ed4cddff46c532171b2c200545aa` | 2026-11-28T14:34:07Z | Bannerism1 | ci: preserve Android unit test reports for failed candidate runs |
| `3427e60bf9ea35fa1f8b6d1ab3f0c4c688088f30` | 2026-11-28T14:33:51Z | Bannerism1 | test(android): use JVM NIO hard-link publisher in SQAC host tests |
| `91aa03858977ca2434564634e520a66f0aa85877` | 2026-11-28T14:33:46Z | Bannerism1 | testability: inject no-clobber SQAC hard-link publisher |
| `c3624259beeb937b07a4bdfc1b607804ea0c631b` | 2026-11-28T14:22:58Z | Bannerism1 | test(android): use secure NIO temp directories in unit tests |
| `dc20628e8b0dfe21cd3c6acaea9e1fddcb2e3a0e` | 2026-11-28T14:20:12Z | Bannerism1 | docs: refresh exact-head B4 verification ledger |
| `f3bae85e68c36e115b17a297fb3f44ee85feefe2` | 2026-11-28T14:20:03Z | Bannerism1 | docs: reconcile B4 evidence with CI root-cause fixes |
| `bef7e321edfd44fde27576b5160e702d19df3ba2` | 2026-11-28T14:16:24Z | Bannerism1 | fix(android): capture stable journal reference for queue callback |
| `f9d19aaf9e0bfa4234ebcd44e18bd015959ff2d6` | 2026-11-28T14:15:59Z | Bannerism1 | fix(android): import capture journal in foreground service |
| `cfe853273f5dae2869d838133ef36cb3fd0c61c9` | 2026-11-28T14:15:34Z | Bannerism1 | fix(android): keep SQVE sink open through staged verification |
| `2657d5ff11d3ba55bbbe9565a423c9b9c0e1c2bc` | 2026-11-28T14:11:55Z | Bannerism1 | style(rust): satisfy checkpoint import and trailing-line rustfmt |
| `14817eee20e30571ab6c91e32c6ffd256d832a22` | 2026-11-28T14:11:09Z | Bannerism1 | style(rust): restore rustfmt ordering for checkpoint exports |
| `cd8a703060c36b8578108954025fa346e8a71d44` | 2026-11-28T14:11:00Z | Bannerism1 | style(rust): finish checkpoint field formatting |
| `abb0893575f753b6d916b89256c455ef3b2e79b2` | 2026-11-28T14:10:53Z | Bannerism1 | style(rust): manually apply exact rustfmt corrections to checkpoint codec |
| `301913e4223be0f41ba92edb5244d7dfb26049be` | 2026-11-28T14:10:32Z | Bannerism1 | fix(rust): restore checkpoint exports after malformed formatting patch |
| `19dcf9a7a64303b38e33ec1d6f3ffac7cccd167f` | 2026-11-28T14:10:29Z | Bannerism1 | fix(rust): restore checkpoint codec after malformed formatting patch |
| `1d7895e38464b7547bf664d4db063883dd31984c` | 2026-11-28T14:09:40Z | Bannerism1 | docs: record cross-platform candidate CI trigger |
| `69e87f1391b9a62deaf532f4ce1ba1331b7e185d` | 2026-11-28T14:09:33Z | Bannerism1 | ci: run cross-platform matrix on controlled B4/B5 candidate |
| `eee0cb4b6b07acccc19f6b187ae12360ea1af0d3` | 2026-11-28T14:09:10Z | Bannerism1 | docs: record B4 CI trigger and host test corrections |
| `2362d1cea2bb283122fa6f2832ab4848b91088a5` | 2026-11-28T14:08:51Z | Bannerism1 | style(rust): apply CI rustfmt output to SQAC checkpoint contract |
| `896ef64a255db3613281ce8c59432823586fdcb8` | 2026-11-28T14:08:48Z | Bannerism1 | style(rust): apply CI rustfmt output to SQAC checkpoint contract |
| `a504aa4966caefad1a6df80f99d30e54a4ee70d4` | 2026-11-28T14:07:46Z | Bannerism1 | test(android): nest fake native bridge to prevent JUnit discovery failure |
| `928936a8897a57b1e4c43dd214e24cf28ae343bd` | 2026-11-28T14:07:31Z | Bannerism1 | test(android): keep native bridge fixture nested in host test |
| `57298277891632749edf00d843b255969d62eba8` | 2026-11-28T14:07:10Z | Bannerism1 | ci: run Android vault contracts on controlled B4/B5 candidate pushes |
| `a9004c80a1300f87357c126cdb4a7cd25fda2043` | 2026-11-28T14:07:04Z | Bannerism1 | ci: run Rust contracts on controlled B4/B5 candidate pushes |
| `3b7c873e2e03e873aa879528912ce5d3406b56b2` | 2026-11-28T14:02:43Z | Bannerism1 | docs: record exact-head B4 verification checkpoint |
| `5806f784325e4e7fda7b7ec566ca6ae1ad04190e` | 2026-11-28T13:49:31Z | Bannerism1 | Record expired-auth pre-signing regression test |
| `d5e424f7666547d9e4997a164d9a910f003f89f6` | 2026-11-28T13:49:25Z | Bannerism1 | Test expired SQJ auth is rejected before signing or persistence |
| `6f9d4965638d9b6de57ac103cbd241b2f0a3f75b` | 2026-11-28T13:48:58Z | Bannerism1 | Record canonical SQAC minimum byte-length correction |
| `7205cfb9217442afd32dc05f15b4b6d3bc855871` | 2026-11-28T13:48:51Z | Bannerism1 | Tighten SQAC minimum framing length to three non-empty bounded fields |
| `9d72c848b726b22a3ef48924566235ce7fdbf87a` | 2026-11-28T13:48:36Z | Bannerism1 | Document SQAC directory fsync and oversized checkpoint test |
| `3b9e46e4249dc78524397159025ed805b8eb1134` | 2026-11-28T13:48:30Z | Bannerism1 | Test fail-closed bounded handling for oversized SQAC checkpoint |
| `061bd245c6a163c437a0f4a425fe23acc06b7256` | 2026-11-28T13:48:22Z | Bannerism1 | Sync checkpoint directory creation and detect concurrent file-size changes |
| `89f3850bf468b510407bdbbfb84c84d79d4427dd` | 2026-11-28T13:47:51Z | Bannerism1 | Document bounded SQAC reads and malformed-checkpoint fail-closed handling |
| `e5e00b094f450bf92a51aea56d0f6f9b0887e372` | 2026-11-28T13:47:44Z | Bannerism1 | Use bounded FileChannel reads for checkpoint verification and retry comparison |
| `b4562cf17efe39a2c1b94b40f69cdad869d0ddef` | 2026-11-28T13:47:35Z | Bannerism1 | Bound checkpoint reads and reject oversized conflicting immutable files |
| `e6893d8d1fe4ba5bb33b1727c657054d2741eb85` | 2026-11-28T13:47:02Z | Bannerism1 | Record SQJ checkpoint auth-context validation and test clock injection |
| `0a0531e45d15e3aa4b5dccd7d6a43f3cf64b9d88` | 2026-11-28T13:46:53Z | Bannerism1 | Make SQAC coordinator host test clock deterministic |
| `cf7434c893cc981e03dec8ad600d1aca374e54a8` | 2026-11-28T13:46:48Z | Bannerism1 | Inject monotonic clock for deterministic auth-context validation tests |
| `719268de2e32c8eebb1fbf8d758fa15d8390b89f` | 2026-11-28T13:46:41Z | Bannerism1 | Use non-expired test auth context for checkpoint coordinator |
| `f485a0b081887822df2023855890560659d8c8bc` | 2026-11-28T13:46:36Z | Bannerism1 | Enforce unexpired Vault auth context before SQJ signing transaction |
| `9896397bd7a45ee6d40c6e9073036382bcd6a625` | 2026-11-28T13:46:08Z | Bannerism1 | Record SQAC coordinator, cryptographic read-back and remaining auth integration |
| `dd02ce6706c061740c178d57aafd507e9f90f1c6` | 2026-11-28T13:45:58Z | Bannerism1 | Exercise authenticated checkpoint coordinator in crypto-backed host test |
| `7bc41332ce2e4c81b2bea8ed5037127ed4a595e6` | 2026-11-28T13:45:41Z | Bannerism1 | Add authenticated SQJ checkpoint orchestration with post-write verification |
| `2faa49bc3568da1e44205d5b60bdb722da80bcf6` | 2026-11-28T13:45:31Z | Bannerism1 | Never delete a colliding pre-existing checkpoint temp path |
| `01d158896c1e605ce9e8bf74453ee60e6735a18b` | 2026-11-28T13:45:25Z | Bannerism1 | Use exclusive checkpoint temp creation and checked durable writes |
| `7ff388da6357f997ba635e6be641d595e153feea` | 2026-11-28T13:45:06Z | Bannerism1 | Remove unused SQAC verification test fixture |
| `b896b8c2ba9da316d808fafbc5277249252c75e8` | 2026-11-28T13:44:58Z | Bannerism1 | Exercise Android SQAC signature verification and stale-head rejection |
| `3bcdf3922e02ac2f267b0b2d6e7fb46f939c90ef` | 2026-11-28T13:44:44Z | Bannerism1 | Verify persisted SQAC signature and exact journal-head binding |
| `d13d43ac1f38c6d6ef094b27aa9e5914febbf571` | 2026-11-28T13:44:03Z | Bannerism1 | Document Android SQAC checkpoint persistence and integration boundary |
| `682a65a30fe27406cb79fe8bcf2b9c78dda0fca1` | 2026-11-28T13:43:53Z | Bannerism1 | Test SQAC durable exact-head binding and immutable retry semantics |
| `0acac81c523a9e437f5d7dc0a11cf130185927f1` | 2026-11-28T13:43:42Z | Bannerism1 | Make checkpoint publication atomic and strictly no-clobber |
| `e13a66291171df873878a9d77b52c54fcce92652` | 2026-11-28T13:43:34Z | Bannerism1 | Add durable immutable SQAC checkpoint persistence bound to journal head |
| `bfe593dab34b4b2f8e7554a1c37d250308a17d12` | 2026-11-28T12:00:50Z | Bannerism1 | Document SQJ append and recovery scanner hardening |
| `0a7806884c0384cf791365dc722763e82bdbb382` | 2026-11-28T12:00:40Z | Bannerism1 | Fail closed on SQJ sequence overflow and stalled reads |
| `1c959588f47501605f9f73af26d396b015431e0b` | 2026-11-28T11:12:42Z | Bannerism1 | Record exact SQJ checkpoint binding regression coverage |
| `f427057e871eb7e279b02af7584c4aae773f0ba8` | 2026-11-28T11:12:36Z | Bannerism1 | Test checkpoint signature binding to exact verified SQJ head |
| `f9133167752faa6f032c36219d2ae81a043190a7` | 2026-11-28T11:11:56Z | Bannerism1 | Record SQJ checkpoint codec implementation and open verification gates |
| `76fa8894f9e24bf891f8ae8b118f683f0ed32003` | 2026-11-28T11:11:45Z | Bannerism1 | Expose SQJ checkpoint codec and journal binding API |
| `0ae0e8cae04cea274795d764a55feec467aa8b9a` | 2026-11-28T11:11:39Z | Bannerism1 | Correct SQJ checkpoint length field offsets |
| `8072345f434bbc1457a53bf61685b983a3a76edc` | 2026-11-28T11:11:33Z | Bannerism1 | Add canonical signed SQJ checkpoint codec and journal binding |
| `982f235155a735171ee786ad946604224907c5f9` | 2026-11-28T10:58:49Z | Bannerism1 | Document empty-journal crash-cut handling |
| `8ac7e160b04cfaeb12704ef639c995f49d768a5f` | 2026-11-28T10:58:43Z | Bannerism1 | Test empty SQJ recovery state is rejected as incomplete |
| `fd383e4e7b63ecf89b79945a2adc899e87f4937b` | 2026-11-28T10:58:37Z | Bannerism1 | Treat empty SQJ files as incomplete durable session evidence |
| `c94b96e3fc4bac35627562f4b1d6c81cf228ea1a` | 2026-11-28T10:58:11Z | Bannerism1 | Document SQJ lifecycle scanner hardening and remaining recovery gates |
| `765e27918701d61b50ff9b2551e88701cc1a5d54` | 2026-11-28T10:58:03Z | Bannerism1 | Test SQJ rejects premature and post-finalization terminal events |
| `53b040d370debc9ac1832930b41a55aac5e03300` | 2026-11-28T10:57:55Z | Bannerism1 | Test complete SQJ capture-to-finalized lifecycle sequence |
| `fb0824a89ab9417d437224d81d88c3b7f2d2dc20` | 2026-11-28T10:57:48Z | Bannerism1 | Enforce capture lifecycle transitions during SQJ recovery scan |
| `aa16847d51e5c1a028cc1fce4111358ec985ecbf` | 2026-11-28T10:56:52Z | Bannerism1 | Record SQJ ordering and orphan recovery audit fixes |
| `adf90909c88c0b989c29576e56731c1598d1a3cd` | 2026-11-28T10:56:43Z | Bannerism1 | Test SQJ timestamp regression is rejected without partial append |
| `a500b84040c6f66c3ed0df1f6a905924de8d5e67` | 2026-11-28T10:56:27Z | Bannerism1 | Test overflow-safe PCM sink bounds |
| `b338609dc6f63dce991f11ffa7930dcb969255df` | 2026-11-28T10:56:18Z | Bannerism1 | Harden encrypted sink bounds and zeroize header MAC temporaries |
| `1d2d86b70f006fcbda05b369c3d5e05a1e2ea6d3` | 2026-11-28T10:56:09Z | Bannerism1 | Fix SQJ append timestamp ordering and expose all unfinished recovery states |
| `321c068e53c62e8da7d760314bdaded9422139df` | 2026-11-28T10:26:46Z | Bannerism1 | Record WAV metadata verifier hardening and exact-head CI status |
| `85f14fab1bfce40297bb70b5b3386bd94148fca1` | 2026-11-28T10:26:33Z | Bannerism1 | Assert exact canonical RIFF header in encrypted sink test |
| `16241e828fa1529ad124a0b10b3269e5c434de0f` | 2026-11-28T10:26:27Z | Bannerism1 | Validate complete canonical WAV header before SQVE promotion |
| `27f7f9653ccac822c3288212842e7dc804095853` | 2026-11-28T09:07:26Z | Bannerism1 | docs(validation): record no-clobber capture promotion hardening |
| `3ca7fe3b823098c6f35ca90943709634271b8532` | 2026-11-28T09:07:19Z | Bannerism1 | chore(android): remove obsolete move import |
| `bbbdde6cba02d7111d8245de03eddfb7e7b2837d` | 2026-11-28T09:07:14Z | Bannerism1 | fix(android): publish verified captures without clobber |
| `a16b2a3dbd20d0ba974ba50bcf7fe7627989d493` | 2026-11-28T09:06:35Z | Bannerism1 | docs(security): record missing exact-head CI evidence |
| `2e0dbb56ba87b93639688e25780555c66f73bc87` | 2026-11-28T09:06:32Z | Bannerism1 | docs(validation): record exact-head CI restart request |
| `6d49f940927d0658318b5223b292a82c3c576ea4` | 2026-11-28T08:20:21Z | Bannerism1 | fix(journal): reject unknown record types during startup scan |
| `57282b4031c0d95e88b4c81632e9832a80676f1d` | 2026-11-28T08:20:15Z | Bannerism1 | fix(journal): serialize stable stop-reason codes instead of enum ordinals |
| `9ab6fa0e79557ea2d251abaf6f1ceb84080a7616` | 2026-11-28T08:20:02Z | Bannerism1 | docs(b5): record durable SQJ capture lifecycle and startup scan |
| `5b75221eed45e98cc8734a7c434d7a7da14551de` | 2026-11-28T08:19:35Z | Bannerism1 | fix(android-test): move RSA suite test into valid JUnit test class |
| `2a8539c2c017d8ea03ef4629f01b63e2efad9332` | 2026-11-28T08:18:47Z | Bannerism1 | test(journal): cover durable SQJ chain and read-only corruption scan |
| `dac254834874578de191c34424c202e03dad3577` | 2026-11-28T08:18:39Z | Bannerism1 | feat(recovery): inspect SQJ and orphaned encrypted captures on startup |
| `dc8370ab4b3c1a3c04f019920ec98e411f4edbed` | 2026-11-28T08:18:25Z | Bannerism1 | feat(journal): add read-only SQJ chain scanner for startup recovery |
| `1711126a91e57296c677f7a5580de3abee1a954e` | 2026-11-28T08:18:02Z | Bannerism1 | feat(capture): bind SQJ durable lifecycle and integrity records to encrypted take |
| `ad60aeb5aeb8f655dbd759dee7b8a8ade05725e5` | 2026-11-28T08:17:46Z | Bannerism1 | feat(capture): persist native integrity events through SQJ callback |
| `dce042e12cabcd1832dbfdbe563e3ffe4c788f46` | 2026-11-28T08:17:38Z | Bannerism1 | feat(journal): add Android durable SQJ v1 append adapter |
| `1eb70765f853027019ce5af29d895eff6c33a9da` | 2026-11-28T08:16:43Z | Bannerism1 | style(vault): format streaming boundary tests |
| `f17c497549b9af3db8a758f5cf248b9ad741c27e` | 2026-11-28T08:16:03Z | Bannerism1 | test(vault): cover SQVE streaming footer tamper and chunk boundary |
| `22f1b58625ffd7454ad0e676bd15bbeebd0ecc56` | 2026-11-28T08:15:19Z | Bannerism1 | fix(android-test): xor tampered footer byte as integer |
| `80089787811e52db86f0bba581ecb14b3bfd4200` | 2026-11-28T08:14:31Z | Bannerism1 | test(android-vault): reject tampered SQVE streaming footer before promotion |
| `1ce6a5793422b65d1bbc6ed30be7fad65454e371` | 2026-11-28T08:13:48Z | Bannerism1 | docs(b5): record encrypted-envelope verification promotion gate |
| `902be902d1ce87912ebd7d3b9d9f23d2e60e6f5a` | 2026-11-28T08:13:01Z | Bannerism1 | fix(capture): verify SQVE envelope and atomically promote finalized take |
| `c8be509dd8693a801f53056d3f6e11f14d9db0de` | 2026-11-28T08:12:59Z | Bannerism1 | test(android-vault): verify encrypted capture before final close |
| `63ff7c638c437d81bdf756c4fcd0064c8e937c13` | 2026-11-28T08:12:50Z | Bannerism1 | feat(android-vault): authenticate staged SQVE v2 envelope before promotion |
| `8514eeff168b8c425d6e86fc1a8a62b62712e9f5` | 2026-11-28T08:11:05Z | Bannerism1 | fix(android-vault-test): import equality assertion for RSA header suite |
| `a2d7e7fcb034f8114db1a017ade40b8fdb5454c5` | 2026-11-28T08:08:03Z | Bannerism1 | fix(android-test): remove cross-module Base64 and Kotlin-test references |
| `026582cb390f0af82fb01474763c7d89cf4e093d` | 2026-11-28T08:06:48Z | Bannerism1 | ci(android): configure emulator auth for Keystore provider tests |
| `832220f6212da3378dd7aa12947e8fe5815bc56f` | 2026-11-28T08:06:32Z | Bannerism1 | style(vault): format explicit RSA3072 suite test |
| `fb4d5584299bff9e2bb29350778ab0c0d2ff883d` | 2026-11-28T08:05:55Z | Bannerism1 | docs(b4): reconcile V2 crypto and encrypted capture implementation evidence |
| `39f381919b07381d9303517defca9afdfdba14ef` | 2026-11-28T08:05:39Z | Bannerism1 | docs(adr): bind explicit API23 SQVE v2 recipient suite |
| `b9171e03c81c9ec139796d30ad3c05ec8691e5cf` | 2026-11-28T08:05:16Z | Bannerism1 | ci(android): add API23 RSA V2 provider emulator gate |
| `1ec1ef7ebf4c018a80fb47ad677269f29d0c7780` | 2026-11-28T08:05:01Z | Bannerism1 | test(android-vault): verify V2 recipient wrapping on API23 and API31+ |
| `8a1e727eddfbce5350ba2409c2cf7e76b5594d17` | 2026-11-28T08:04:22Z | Bannerism1 | test(android-vault): cover explicit API23 RSA header suite framing |
| `8148404d1ac0a67a16dae8311f5b6ae7270c1dd2` | 2026-11-28T08:04:06Z | Bannerism1 | test(vault): enforce explicit API23 RSA3072 suite framing |
| `13fee8ac54f15a14857565852bf1c19f1f735ffb` | 2026-11-28T08:03:58Z | Bannerism1 | fix(android-vault): enforce exact RSA3072 wrapped-DEK length |
| `6223ce356712f4c659b104947ddd47b96a735287` | 2026-11-28T08:03:50Z | Bannerism1 | test(domain): validate explicit API23 RSA V2 recipient suite |
| `ad9f8fd75a03730feb04eb4e83e57504f72f7f4b` | 2026-11-28T08:03:38Z | Bannerism1 | fix(android-ui): retain encrypted capture support down to min SDK23 |
| `ce0795c991dc3df92ebd3b247846a41f9339cd45` | 2026-11-28T08:03:25Z | Bannerism1 | feat(android-vault): implement exact API23 RSA3072 MGF1-SHA1 key wrap and unwrap |
| `8b8cbe8ca5b54c1eec1d1fcb7aa5aea66258a9a1` | 2026-11-28T08:03:04Z | Bannerism1 | feat(android-vault): select explicit API23 RSA suite without V1 fallback |
| `446765e9894b3f92a9c7dd5b1b7c91982415b329` | 2026-11-28T08:02:38Z | Bannerism1 | feat(android-vault): serialize API23 RSA3072 suite ID in V2 headers |
| `7a286864ae4a8aaf9df43ccf1b208c856aa243ce` | 2026-11-28T08:02:32Z | Bannerism1 | feat(vault): validate explicit V2 RSA3072 MGF1-SHA1 wrap suite |
| `6cd6885cfff3b71dfc572a6e2eb50553aa6a5c5d` | 2026-11-28T08:02:19Z | Bannerism1 | spec(vault): define explicit Android API23 RSA3072 wrap suite |
| `2201d3301ce89a593544c08eaf4e9c719d9b6ae7` | 2026-11-28T08:02:10Z | Bannerism1 | feat(domain): lock explicit API23 RSA3072 V2 wrap suite |
| `495be24e9f22ad89cd3f6098e8f2a3d8b6e1feb2` | 2026-11-28T08:01:32Z | Bannerism1 | fix(android-ui): report SQVE v2 output and fail closed below API 31 |
| `7d5d31a9ac43c5cff86acae5d4a64cd2bb06acc8` | 2026-11-28T08:00:37Z | Bannerism1 | fix(android-test): use JUnit and JVM Base64 in encrypted sink test |
| `b73075c666cf61c3c038957210d31165304d85fc` | 2026-11-28T07:55:11Z | Bannerism1 | refactor(vault): use canonical Base64 codec in V2 provider and tests |
| `3be4167bce9bc0fc2278316be80be0b0e025dc5c` | 2026-11-28T07:55:09Z | Bannerism1 | refactor(vault): use canonical Base64 codec in V2 provider and tests |
| `9b9d74658f045a1f08df5290fbf4ab7076c8f587` | 2026-11-28T07:55:07Z | Bannerism1 | refactor(vault): use canonical Base64 codec in V2 provider and tests |
| `3fe5d66c23534f50340fffb64e5310e7a4cd2dee` | 2026-11-28T07:55:05Z | Bannerism1 | refactor(vault): use canonical Base64 codec in V2 provider and tests |
| `30ac4c9b9b3d777e732cd881b2332b2428c3eac3` | 2026-11-28T07:54:55Z | Bannerism1 | feat(android-vault): add canonical API23-compatible Base64 codec |
| `21b45b1b4a552d860b41fffa7ee6ec5d8a01a6af` | 2026-11-28T07:52:59Z | Bannerism1 | fix(test): decode RIFF data-size field in little-endian |
| `9f2b600f734df429876a8fddf410cc1aa3b66487` | 2026-11-28T07:51:50Z | Bannerism1 | fix(android-capture): stop before RIFF size overflow |
| `e34e515720940dc4ff2994ffeee2b80aeee8af72` | 2026-11-28T07:51:04Z | Bannerism1 | test(android-capture): cover reserved chunk and multi-chunk index ordering |
| `542d385b5d535edffd8bf8a99a522f409e018f6b` | 2026-11-28T07:50:53Z | Bannerism1 | fix(android-capture): preserve streaming chunk index after reserved chunk zero |
| `f4a7ee224481a5b893a39a1189fbe6ef7d461f4e` | 2026-11-28T07:50:31Z | Bannerism1 | fix(android-capture): preserve encrypted tail while patching reserved WAV chunk zero |
| `82da7b8f0f252c706e245e12de2a7cb59ad487ae` | 2026-11-28T07:50:15Z | Bannerism1 | fix(test): import temp-file API for encrypted capture sink |
| `ebefc1540c6e23507df37f86daa9b5108f1edd4b` | 2026-11-28T07:50:07Z | Bannerism1 | test(android-capture): verify encrypted WAV sink chunk ordering and footer |
| `758f6e968a0c9bc419c7fec6a720575878395cb6` | 2026-11-28T07:49:01Z | Bannerism1 | fix(test): correct Kotlin header vector assertion argument separator |
| `b25c2af255c5b4b19b14caec4a5e96819f7b8447` | 2026-11-28T07:48:50Z | Bannerism1 | test(android-vault): correct independent V2 header golden digest |
| `cca83124eb9ec40a88bbf922f994e0255b6730b7` | 2026-11-28T07:48:20Z | Bannerism1 | security(android-capture): scrub AudioRecord direct buffer during teardown |
| `254a48d57e293aadf6e640cd3c527fb5c0ee3673` | 2026-11-28T07:48:14Z | Bannerism1 | fix(android-capture): scrub producer PCM on both success and queue failure |
| `90276cd8c47a9a7b69ad41f239ba442903d93b5e` | 2026-11-28T07:48:06Z | Bannerism1 | fix(android-capture): restore valid PCM buffer cleanup syntax |
| `6247ab59cbd90c7349f99d7bedb35784ddb7f285` | 2026-11-28T07:47:56Z | Bannerism1 | security(android-capture): scrub producer and consumer PCM buffers |
| `b93ecba3a71f71619e096865744bec54fcebfed5` | 2026-11-28T07:47:40Z | Bannerism1 | feat(android-capture): replace plaintext WAV staging with SQVE v2 stream |
| `e131e2d60dcb6ea56a0b326de780e977fa2934e3` | 2026-11-28T07:47:24Z | Bannerism1 | feat(android-capture): route bounded PCM consumer into SQVE v2 sink |
| `550c319d9680486a06e6ec3db470c1c47f43a3a9` | 2026-11-28T07:47:01Z | Bannerism1 | security(android-capture): zeroize PCM copy passed to native encryptor |
| `c158fdcdd04bcf56c0ac3a14619d3cf6412fc0ed` | 2026-11-28T07:46:35Z | Bannerism1 | feat(android-capture): add bounded-memory SQVE v2 encrypted WAV sink |
| `3c3419447447dfc20e225ba7fca039a482cad6ae` | 2026-11-28T07:45:35Z | Bannerism1 | test(android-vault): add independent SQVE v2 header golden vector |
| `6db71ae3b5b293a75f3a05db4b6877ce27edae8a` | 2026-11-28T07:45:25Z | Bannerism1 | fix(android-vault): scope V2 header codec framing constants |
| `197171a0849bd8e7fb5fc385b6d2160d70b5854e` | 2026-11-28T07:45:04Z | Bannerism1 | feat(android-vault): serialize canonical authenticated SQVE v2 streaming header |
| `1e9a0c055d9934dd11cc8e06f5d83b95c73f1f1a` | 2026-11-28T07:43:25Z | Bannerism1 | style(vault): format streaming chunk validation branch |
| `56c69dab033d6757448344d598549a4430a114f3` | 2026-11-28T07:42:47Z | Bannerism1 | fix(vault): validate streaming chunk lengths against footer mode |
| `7aeb491bc88e7b7031f3fd3264ead0e47e80b6e6` | 2026-11-28T07:41:56Z | Bannerism1 | fix(vault): correct sink ownership and finalize digest for stream mode |
| `405afa6dc7d85deb062a1749cf701b84c87b8a3c` | 2026-11-28T07:41:03Z | Bannerism1 | style(vault): format zeroizing SQVE v2 stream writer |
| `6f0491ed36635d0b5e0201fced27f677230e9307` | 2026-11-28T07:40:27Z | Bannerism1 | fix(vault): finalize streaming digest without moving from Drop type |
| `b9b483c28cd5eeab65f3b1353e689f0f09215768` | 2026-11-28T07:40:20Z | Bannerism1 | fix(vault): use optional sink safely in streaming writer |
| `8204e6e2acda19828cc88614cc0b978e5f91fd93` | 2026-11-28T07:40:05Z | Bannerism1 | fix(security): zeroize streaming plaintext buffer with explicit Drop |
| `fafe57a0f4546fab8dfb12e8890ba184f960181a` | 2026-11-28T07:39:06Z | Bannerism1 | security(vault): zeroize buffered plaintext on streaming-writer drop |
| `ba440adcde24646a889a1d67f5e05441c1580ab4` | 2026-11-28T07:38:39Z | Bannerism1 | fix(android-vault): use package-local errors and stable V2 wrap fields |
| `731b57166e1c981f2dd860ab7502c76634df616e` | 2026-11-28T07:37:56Z | Bannerism1 | style(vault): format SQVE v2 streaming golden test |
| `aee4c0932862da74fac836a01448091f88ae05a9` | 2026-11-28T07:37:24Z | Bannerism1 | test(vault): add independent SQVE v2 streaming envelope vector |
| `9c7e4faeaf3d02e2a9ecdc1578980900cc5cbd66` | 2026-11-28T07:36:49Z | Bannerism1 | style(vault): format SQVE v2 streaming writer and verifier |
| `9542a017a9a37f7d8d7936a73b09bc4da885c7f1` | 2026-11-28T07:36:00Z | Bannerism1 | test(vault): verify SQVE v2 streaming and empty capture modes |
| `e7f8f869c0c3eadc04e4052691cbdd9997492414` | 2026-11-28T07:35:52Z | Bannerism1 | feat(vault): verify SQVE v2 live streams through authenticated footer |
| `bb886f5d0175087343762a2a832dc16f875d98f0` | 2026-11-28T07:35:39Z | Bannerism1 | feat(vault): add bounded-memory SQVE v2 live-stream writer |
| `841022efd078601fbb231d07f8f194dbbbb50fb5` | 2026-11-28T07:35:18Z | Bannerism1 | spec(vault): define unambiguous SQVE v2 streaming chunk framing |
| `26273471d408e39dcf5fc624e3eb9e1182be76c5` | 2026-11-28T07:35:12Z | Bannerism1 | fix(vault): initialize fixed-mode V2 test header |
| `0c1bcf13b801659564685a98776b82312e232312` | 2026-11-28T07:35:03Z | Bannerism1 | feat(vault): add authenticated streaming mode to SQVE v2 header |
| `861eb0552386c10ec4a90408d19b316ed3bef82d` | 2026-11-28T07:34:44Z | Bannerism1 | docs(adr): lock SQVE v2 authenticated streaming capture mode |
| `9a9f36121ca0ed0da7da315ebc4f410dc3a50802` | 2026-11-28T07:34:38Z | Bannerism1 | spec(vault): define authenticated SQVE v2 streaming-length mode |
| `779f407d649d510e22e7887984a8eee1c03db540` | 2026-11-28T07:31:41Z | Bannerism1 | fix(domain): declare canonical SQVE v2 recipient-order validation error |
| `b94a89db380bc8a51ae2c9c4c3a2fe2ccaeec013` | 2026-11-28T07:29:59Z | Bannerism1 | fix(vault): derive equality and debug for SQVE v2 header |
| `10af6eeb17f15330dcccd6fe3c815f51ba554455` | 2026-11-28T07:29:12Z | Bannerism1 | style(vault): apply rustfmt after canonical ECDH payload validation |
| `54eea2f6f321ac3f8c9ecb4572ef405864f2ecb7` | 2026-11-28T07:28:37Z | Bannerism1 | test(vault): update golden vector for canonical ECDH wrap bytes |
| `0bd187fd0733d79adac5c8548395fb544560b53e` | 2026-11-28T07:28:18Z | Bannerism1 | security(vault): validate ECDH wrapped-DEK framing before header acceptance |
| `9beb33ee9e25c67160f4c60d192ef3a46739b919` | 2026-11-28T07:27:40Z | Bannerism1 | fix(vault): remove duplicate derive on ECDH wrap payload |
| `eab3949d9c2e0032c0a0346045f6ab98400f804a` | 2026-11-28T07:27:01Z | Bannerism1 | style(vault): format SQVE v2 ECDH wire helpers and tests |
| `8d85472e625e67dc828c37b357b4b6a54f894e98` | 2026-11-28T07:26:24Z | Bannerism1 | fix(android-vault): keep ECDH secret non-null through derivation |
| `034dc52d0d535865ba49baa4d73309337f7d1761` | 2026-11-28T07:26:17Z | Bannerism1 | security(android-vault): scope ECDH shared-secret zeroization |
| `ab1fb7682bc01c1dd3afc5b10fd1d57fb45dc7b4` | 2026-11-28T07:26:00Z | Bannerism1 | feat(android-vault): parse exact canonical SQVE v2 ECDH payload |
| `5b593f28c6f4504b4caafb7a6acd469a2cc817be` | 2026-11-28T07:25:53Z | Bannerism1 | fix(android-vault): validate and unpack canonical ECDH wrap payload |
| `4082393f5151e8720fc3b967dc2112b35f510733` | 2026-11-28T07:25:46Z | Bannerism1 | fix(android-vault): serialize canonical ECDH wrapped-DEK payload |
| `c18359f014ebc5805a8a8e91216fd495c4e03bff` | 2026-11-28T07:25:28Z | Bannerism1 | test(domain): reflect canonical ECDH wrapped payload size |
| `d71d9f65b60d0cf38526d2d9948095ce147e57f5` | 2026-11-28T07:25:23Z | Bannerism1 | fix(domain): model ECDH wrap bytes as canonical SQVE v2 payload |
| `2cd143402662025390debddecafbac1ede7fd165` | 2026-11-28T07:25:11Z | Bannerism1 | test(vault): cover canonical SQVE v2 ECDH wrapped-DEK framing |
| `5b11da1e53b6ea538e0bb900bb26afdfeedc600c` | 2026-11-28T07:25:04Z | Bannerism1 | feat(vault): encode and parse canonical SQVE v2 ECDH wrap records |
| `ccc286080b03f6321cd07fddd1e5bc17c5d1cf2f` | 2026-11-28T07:24:51Z | Bannerism1 | feat(android-vault): implement SQVE v2 ECDH recipient wrapping |
| `8221dc9e667c0873fb8806f74061a42d14ea440f` | 2026-11-28T07:23:59Z | Bannerism1 | feat(domain): define strict SQVE v2 key custody interface |
| `14e20a0b35f8550a2749f7dabadf02ede1ef958a` | 2026-11-28T07:22:54Z | Bannerism1 | fix(vault): place SQVE v2 crypto helpers before test module |
| `b239d2deb7b91f0fe774efc2a3832167147cbc53` | 2026-11-28T07:21:59Z | Bannerism1 | test(domain): cover SQVE v2 recipient canonical ordering |
| `1d68ac8c86d3b634133e8f99b6f5ea61af801761` | 2026-11-28T07:21:54Z | Bannerism1 | fix(domain): enforce SQVE v2 canonical recipient ordering and IDs |
| `babccc8128882e63aa38726b8c7145a4b54b59a9` | 2026-11-28T07:21:07Z | Bannerism1 | test(vault): correct RFC 4231 HMAC-SHA256 case 1 expected vector |
| `3714618a7f995661963447675e637d52a862357a` | 2026-11-28T07:20:12Z | Bannerism1 | security(vault): zeroize HKDF PRK and SQVE v2 header key |
| `9a64d3bd69a72d845ef26c1474439cd467fb9afa` | 2026-11-28T07:20:07Z | Bannerism1 | fix(vault): bounds-check SQVE v2 salt slice before conversion |
| `8bbfad71714a80aa91cdb56cd349c4241ffa1821` | 2026-11-28T07:19:21Z | Bannerism1 | style(vault): format SQVE v2 independent golden vector |
| `da1bac27028ee7ce8e9269208c33ea32415a55a9` | 2026-11-28T07:18:35Z | Bannerism1 | style(vault): apply rustfmt to SQVE v2 constructor and input handling |
| `e209abf3b2c859b88d141ab4c1b0e506bddcb45f` | 2026-11-28T07:18:22Z | Bannerism1 | test(vault): add independently generated SQVE v2 envelope golden vector |
| `1707db44e2898985f6e7cfed9281cd60fc294694` | 2026-11-28T07:17:45Z | Bannerism1 | security(vault): zeroize SQVE v2 plaintext on all input errors |
| `c95e48b2406489d5a78769b764deb50f198689ef` | 2026-11-28T07:17:07Z | Bannerism1 | fix(vault): correct SQVE v2 random-source error declaration |
| `d0440a7391a8064ee5372efe9529fde6341499d6` | 2026-11-28T07:16:59Z | Bannerism1 | feat(vault): generate fresh SQVE v2 file identity and scrub failed reads |
| `4f33df6c6ebe9fad1cb2f3e0338a3b7f500754e9` | 2026-11-28T07:16:39Z | Bannerism1 | style(vault): apply exact rustfmt diff from CI |
| `2bebfc0563436cb7408c396ec8184c20721e0aae` | 2026-11-28T07:15:14Z | Bannerism1 | fix(vault): repair SQVE v2 source newline before stream API |
| `b98c495b7adbe02c7f9f41d56c59a11e599f69fa` | 2026-11-28T07:14:42Z | Bannerism1 | fix(vault): correct SQVE v2 module declaration |
| `b48b0c41b2fd6fe3ca1c030c0f10e86e4ba52a0e` | 2026-11-28T07:13:56Z | Bannerism1 | fix(vault): enforce canonical per-index SQVE v2 chunk lengths |
| `f7131dceb09d91ff1bd3ba117cabffa4a01c1ef6` | 2026-11-28T07:13:39Z | Bannerism1 | security(vault): zeroize derived SQVE v2 header keys |
| `203359d88c2098bf6a694db81b662b3ce6ea3a0d` | 2026-11-28T07:13:29Z | Bannerism1 | test(vault): add SQVE v2 HMAC and authenticated stream vectors |
| `3bcc3c2341e7375ee30ff18877dd46a5c7a2948e` | 2026-11-28T07:13:11Z | Bannerism1 | test(vault): add SQVE v2 HMAC and stream conformance vectors |
| `cea5d186327db36d1bcc2aaa5f662ba4c4c98d1f` | 2026-11-28T07:13:03Z | Bannerism1 | feat(vault): authenticate SQVE v2 chunks and stream structure |
| `9d966ad39fa27d39f3bb7be9ae1ffae7aed7fe38` | 2026-11-28T07:12:47Z | Bannerism1 | fix(vault): validate SQVE v2 header reserved bytes correctly |
| `feac1a5b3fd3068a14b052247b9f01e721606d41` | 2026-11-28T07:12:37Z | Bannerism1 | fix(vault): correct SQVE v2 canonical header offsets |
| `2eee805eae5d32ff6ea60b3fe8a618b3de3f6ef5` | 2026-11-28T07:12:27Z | Bannerism1 | feat(vault): implement SQVE v2 canonical header and streaming writer |
| `bcb9ab5635bdd6b52b41b19ed5b1b07c05bbce38` | 2026-11-28T07:12:00Z | Bannerism1 | feat(vault): add SQVE v2 header key derivation and MAC |
| `f37f4dc4a3b098ee3f944c52de88276cb2cca30b` | 2026-11-28T07:10:21Z | Bannerism1 | docs(adr): bind SQVE v2 canonical profile to locked decision |
| `d4ca6714917328cc47004aed58c90b92f85cfde6` | 2026-11-28T07:10:15Z | Bannerism1 | fix(spec): keep full SHA-256 in SQVE v2 footer |
| `f9c9ecbc7f79a50af5d9d0ca9fd892ac284bfaf5` | 2026-11-28T07:10:09Z | Bannerism1 | spec(vault): freeze canonical SQVE v2 wire profile |
| `59601c09ec1862d066401e552b9362c30d80d0d1` | 2026-11-28T06:20:53Z | Bannerism1 | docs: declare SQVE v2 current locked write target |
| `3247c10fd85da1e1cdcc67d3114f90140c94e86c` | 2026-11-28T06:20:13Z | Bannerism1 | docs(b4): clarify SQVE v2 locked target |
| `2bb6ccd09d3193b83a081f56cc7e1cc37690940c` | 2026-11-28T06:20:10Z | Bannerism1 | docs(security): lock SQVE v2 as current write format |
| `cdb05aa9ead9cc92f2fcd862039b55249dded8b4` | 2026-11-28T06:03:04Z | Bannerism1 | fix(journal): satisfy workspace rustfmt |
| `6c7e1f33c9cd36b60118a1009f63254ef7721814` | 2026-11-28T06:02:28Z | Bannerism1 | feat(journal): expose verified durable file sink |
| `d12b6921c4634a772fcf88a0ba4e533c7f3a8800` | 2026-11-28T06:02:25Z | Bannerism1 | feat(journal): add durable append-only file sink |
| `0bcb3abe4b02a7b809b42d0066082614c4fc1a74` | 2026-11-28T06:01:42Z | Bannerism1 | fix(android): unblock capture on storage and sink failure |
| `64735628abe57de17b1fd9ab241348eb07a1a7cb` | 2026-11-28T06:01:40Z | Bannerism1 | fix(android): unblock capture on sink consumer failure |
| `30baea0c44e68a1d967fd77f87940f11e47669f1` | 2026-11-28T05:52:51Z | Bannerism1 | fix(android): unblock blocking AudioRecord on stop request |
| `a27c02b8e650a38060d5c72679d3183a21cca2ee` | 2026-11-28T05:43:12Z | Bannerism1 | merge(b4-b5): create controlled combined validation candidate |
| `c96a135f5253ff2370049ad1fdcb446d6c07541e` | 2026-11-28T05:36:02Z | Bannerism1 | docs(b5): reconcile exact-head CI and capture integration status |
| `1841a0b9411b0a0e1530cc4f8ab64672c886e38a` | 2026-11-28T04:28:08Z | Bannerism1 | docs(b5): reconcile exact-head CI run evidence |
| `01a3501b9ddacb4a73ee5b37ad3baee2574c89c0` | 2026-11-27T15:18:42Z | Bannerism1 | docs(b5): refresh exact-head green CI evidence |
| `8d81411310990262ffef723a57f0c144faf01793` | 2026-11-27T14:42:46Z | Bannerism1 | docs(b5): close exact-head native capture integration CI evidence |
| `77b0a6d452487105472c0f01df5b6124d430fe59` | 2026-11-27T14:36:12Z | Bannerism1 | fix(android): use unique truncated WAV staging files |
| `569e7ebd7050cbf1f639284c9a0b00bcf1d04ef4` | 2026-11-27T14:33:02Z | Bannerism1 | fix(android): declare bounded capture pump in service scope |
| `32b60bbd8b31a7898b6c3e1f959dc12dc360c487` | 2026-11-27T14:32:30Z | Bannerism1 | docs(b5): record AudioRecord native queue integration evidence |
| `8049e6fb234fc16fcc16da19cbd72cbf33320633` | 2026-11-27T14:30:51Z | Bannerism1 | perf(android): park native PCM consumer between blocks |
| `593fb88095e4be7eaf1a8fd3e2aa482ad78d7a8e` | 2026-11-27T14:30:24Z | Bannerism1 | feat(android): route AudioRecord through bounded JNI PCM queue |
| `133dd1cb3468380af1328dff85e03fde9aad2ac9` | 2026-11-27T14:30:02Z | Bannerism1 | fix(android): separate PCM producer and consumer sequence state |
| `c653ae966127acfac8a84e8f0586f764afaadea1` | 2026-11-27T14:29:52Z | Bannerism1 | feat(android): add bounded native PCM queue sink pump |
| `1ffa277ea47ce59d9ef0d53d400a73be2af45679` | 2026-11-27T14:26:49Z | Bannerism1 | style(native-abi): apply rustfmt to JNI event validation |
| `342814a0f53aec10170720669e85f3f9700a02bf` | 2026-11-27T14:25:59Z | Bannerism1 | docs(b5): record exact-head CI and JNI validation fix |
| `3424bbe58e3a0fde9de9db764d02fbbc7f1eff73` | 2026-11-27T14:25:36Z | Bannerism1 | test(native-abi): cover signed JNI capture-event validation |
| `95028ef2711d1825601c4df5a6f72283aa2f946b` | 2026-11-27T14:25:21Z | Bannerism1 | fix(native-abi): validate signed JNI event fields before ABI conversion |
| `f0b221888acef807ec2f4196b747a302582ff980` | 2026-11-27T14:10:00Z | Bannerism1 | docs(b5): reconcile JNI progress and current integration blockers |
| `316b1d2ebf713f3951eeae784ba24317ca414171` | 2026-11-27T14:07:37Z | Bannerism1 | fix(native-abi): satisfy rustfmt for feature negotiation test |
| `e880a0e9452cfc46412c53be087cdd05d0022533` | 2026-11-27T14:06:34Z | Bannerism1 | test(native-abi): assert negotiated capture feature flags |
| `b8212bf1424b7db3b08b2da5f4a5a78aef54329a` | 2026-11-27T14:06:25Z | Bannerism1 | docs(native-abi): define implemented v1 capability bits |
| `fe392794174c0de339a34cf0f3c9cd7e5092e232` | 2026-11-27T14:06:22Z | Bannerism1 | fix(native-abi): advertise implemented v1 capture feature bits |
| `578d777361baebe250314a07918d623f1a332294` | 2026-11-27T14:04:20Z | Bannerism1 | ci(rust): restore strict formatting gate after durable test fix |
| `d982c218bde898d25e38212b1eeb44cc01509a09` | 2026-11-27T14:04:17Z | Bannerism1 | fix(durable-store): apply rustfmt to parallel test directory helper |
| `3089cb6196990e2b606979561d497a2adee6bfa0` | 2026-11-27T14:03:19Z | Bannerism1 | ci(rust): format and export parallel-safe durable test helper |
| `115d6c867b785a04cb3514bb47b00d4805aecc37` | 2026-11-27T14:02:41Z | Bannerism1 | test(durable-store): make parallel temp directories collision-proof |
| `93deb2d19371eb467ad904d2cc58f8b534e4e97d` | 2026-11-27T14:00:43Z | Bannerism1 | docs(b5): record JNI bridge scope and current verification |
| `935a3bbea544b5eef55f15b9889dd36e71b90a8f` | 2026-11-27T13:58:10Z | Bannerism1 | fix(android): defer JNI library load until native queue construction |
| `d2f3ae9d6fc3c34cc03537b3df338149e4889891` | 2026-11-27T13:56:33Z | Bannerism1 | ci(rust): restore strict committed-source rustfmt check |
| `d9d5540b5c42be97ba6459931fbdfdd15c6eddb9` | 2026-11-27T13:56:26Z | Bannerism1 | fix(native-abi): apply rustfmt to current capture JNI and event sources |
| `3dd5a0e86498a16f193a23311ec21d8964fc0a08` | 2026-11-27T13:56:22Z | Bannerism1 | fix(native-abi): apply rustfmt to current capture JNI and event sources |
| `8f4a5537c037a6b8370be218d32b3edfb3d638ab` | 2026-11-27T13:56:17Z | Bannerism1 | fix(native-abi): apply rustfmt to current capture JNI and event sources |
| `7400e221f1ef0d8c4b2f6e86c00e21a88cd42d1b` | 2026-11-27T13:55:21Z | Bannerism1 | ci(rust): export rustfmt output for JNI capture bridge |
| `9862e8e7b11596acd0bb8f5578926a5433e2a683` | 2026-11-27T13:54:42Z | Bannerism1 | fix(android): validate capture event JNI metadata |
| `2d39b5ede82f6d045e1a4a1bde1f18a6645ff3a4` | 2026-11-27T13:54:27Z | Bannerism1 | test(android): verify native capture metadata decoding |
| `238ac42ebe8eec41ab53683b62fe8c3f7c671f13` | 2026-11-27T13:54:18Z | Bannerism1 | fix(native-abi): remove unused JNI status helper |
| `8ce35139a9449d719006ad04c531e4bc2825f3b6` | 2026-11-27T13:54:15Z | Bannerism1 | feat(android): decode stable native PCM and event metadata |
| `b528f66e6a8dec486cdb38c7030db66aa8f34542` | 2026-11-27T13:53:53Z | Bannerism1 | docs(native-abi): define stable bounded capture event codes |
| `970cd261f75560365a18ebf5bc560d68a3e68126` | 2026-11-27T13:53:50Z | Bannerism1 | fix(native-abi): enforce negotiated sample rate and event types |
| `a1637170fba70824aca7e380da1026d6b32038a1` | 2026-11-27T13:52:55Z | Bannerism1 | feat(android): add Kotlin JNI capture queue adapter |
| `b763ccab3ebee74624f50bf0e1d12e6b1ab5eb26` | 2026-11-27T13:52:36Z | Bannerism1 | feat(native-abi): register JNI capture bridge |
| `76c97164d20b670742ca895d33d31b33ffc03fb1` | 2026-11-27T13:52:33Z | Bannerism1 | fix(android): pass negotiated PCM rate and JNI env ABI |
| `86237013b8fbbe77558ffdbde0ad9e3ded117c7f` | 2026-11-27T13:52:16Z | Bannerism1 | feat(android): add direct-buffer JNI capture queue bridge |
| `22cf0de0549adfedcd198fdd32ec1b8c3b65672e` | 2026-11-27T13:49:16Z | Bannerism1 | ci(rust): restore committed formatting verification after event ABI |
| `e1b63734654c6719f4e40d0e3f5423e400b0a0a0` | 2026-11-27T13:49:09Z | Bannerism1 | fix(native-abi): export capture event metadata type |
| `203b8a90825d4063af202abe4f2351deed8045e0` | 2026-11-27T13:49:05Z | Bannerism1 | fix(native-abi): apply rustfmt to bounded event ring |
| `0ab180e0c8950d14ade4d8c0822b180cc6ea6c85` | 2026-11-27T13:49:01Z | Bannerism1 | fix(native-abi): apply rustfmt to event C ABI implementation |
| `d2497636d9f2ee03d8bf4333428e03470904dcd0` | 2026-11-27T13:48:01Z | Bannerism1 | ci(rust): emit rustfmt output for bounded capture event API |
| `3a4b364d67c02ad23090b1933ab1ad31d0eb3a02` | 2026-11-27T13:47:27Z | Bannerism1 | docs(b5): describe bounded event ring and pending exact-head checks |
| `2eea345cdd2ea25e0f18cb7a7833adc52f3a4161` | 2026-11-27T13:46:57Z | Bannerism1 | test(native-abi): verify event push read and drained finish |
| `847a48963583535a8fcb88aa49128e4c2ee71a4a` | 2026-11-27T13:46:42Z | Bannerism1 | feat(native-abi): declare capture event dequeue ABI |
| `b64711846d93a80f91cc84c9d9bd5fd761120881` | 2026-11-27T13:46:33Z | Bannerism1 | feat(native-abi): implement bounded capture event push and read |
| `b30d58861c2c2737869e620a505748c0715e647c` | 2026-11-27T13:45:59Z | Bannerism1 | feat(native-abi): add bounded capture event ring |
| `e9eedba16b56a771f261465b66e3676d7060c49d` | 2026-11-27T13:44:42Z | Bannerism1 | ci(native-abi): compile and run C/C++ header contract tests |
| `a8d9bb1e4bb99b759102adf4a5b5c0d33376b8d0` | 2026-11-27T13:44:38Z | Bannerism1 | test(native-abi): align C contract assertion with ABI minor v1.1 |
| `e4c77b0db93384e731abb9758edfaab49d7ef854` | 2026-11-27T13:44:35Z | Bannerism1 | test(native-abi): align C contract assertion with ABI minor v1.1 |
| `3d4cca48d4ed7d00b595a329312f1821cd796bfa` | 2026-11-27T13:43:56Z | Bannerism1 | ci: include native ABI header and B5 branches in contract filters |
| `cbb3627307cc72dde3510702fb3d64ef99a19a46` | 2026-11-27T13:43:52Z | Bannerism1 | ci: include native ABI header and B5 branches in contract filters |
| `79b549318542b5b455a483e89a24907c75e94a4e` | 2026-11-27T13:43:49Z | Bannerism1 | ci: include native ABI header and B5 branches in contract filters |
| `275945eddc98e49abd706eadb7502d1712f16d77` | 2026-11-27T13:43:29Z | Bannerism1 | ci: validate native ABI headers and B5 cross-platform PRs |
| `e84636584c2cfb3359d829c6d03d2d219c969a2e` | 2026-11-27T13:43:26Z | Bannerism1 | ci: validate native ABI headers and B5 cross-platform PRs |
| `5c557245f6cabb0bb9245869f54f3a8364f1eb46` | 2026-11-27T13:43:22Z | Bannerism1 | ci: validate native ABI headers and B5 cross-platform PRs |
| `b336da59d8161c81114e2ca839194d7e3cc04100` | 2026-11-27T13:42:29Z | Bannerism1 | docs(b5): refresh exact-head Rust and Android CI evidence |
| `a32c46dc69964582b81e7db9aa936f3ec7979a91` | 2026-11-27T13:41:15Z | Bannerism1 | docs(b5): mark cancelled Android run and require fresh exact-head CI |
| `a4b33d2e78b72c949ce6259abc9e7f67822df423` | 2026-11-27T13:40:14Z | Bannerism1 | docs(b5): record C ABI implementation and exact-head Rust CI |
| `9b5507ebf5da893741ad1207365cbfeea602b4a0` | 2026-11-27T13:38:44Z | Bannerism1 | ci(rust): restore exact committed rustfmt check |
| `2fcf66d776b478c10121783fd9673c6148d965ab` | 2026-11-27T13:38:35Z | Bannerism1 | fix(native-abi): apply rustfmt to nonblocking PCM queue |
| `13dd5e3b01f5bcb7314392d799e27f0a59a4aee2` | 2026-11-27T13:38:32Z | Bannerism1 | fix(native-abi): apply rustfmt to final capture ABI implementation |
| `ff0e74ede63204d42dd45bff28899eb09ce4ac2d` | 2026-11-27T13:37:40Z | Bannerism1 | fix(native-abi): map producer contention to resource failure |
| `9848f0bcec9dd08790ef23fd981e31e43cc20bf3` | 2026-11-27T13:37:38Z | Bannerism1 | fix(native-abi): keep producer contention in failed state |
| `cb0ecd50e92657a23a14a51ce611a5d29af5b584` | 2026-11-27T13:36:52Z | Bannerism1 | ci(rust): export formatter output for B5 queue safety tests |
| `f95fbe67747995f27afa487d708bc1a70c57813a` | 2026-11-27T13:36:32Z | Bannerism1 | test(native-abi): verify nonblocking producer fault and PCM wipe |
| `01410e2a4fd9dcc648aad3ead05c51b8f7af4701` | 2026-11-27T13:35:57Z | Bannerism1 | fix(native-abi): normalize atomic import after contention hardening |
| `33895cbae354ee27d976992329f7750ac455ce03` | 2026-11-27T13:35:46Z | Bannerism1 | safety(native-abi): fail closed on producer lock contention |
| `4bd7533da236b59cbc214d207d8bd499204997af` | 2026-11-27T13:35:15Z | Bannerism1 | ci(rust): restore committed-source formatting gate |
| `4fcc32c27ac3862ebf92daec5030d354950c5166` | 2026-11-27T13:35:12Z | Bannerism1 | security(native-abi): document unsafe FFI caller contracts |
| `21664f0b0f76b129b6ce5e9cfb81b28e5d26ed7d` | 2026-11-27T13:35:00Z | Bannerism1 | fix(native-abi): apply rustfmt to bounded queue and zeroization |
| `1dd5d39351504b015bda9010a1306295f51c5258` | 2026-11-27T13:34:57Z | Bannerism1 | fix(native-abi): apply rustfmt and document FFI safety contracts |
| `0a13a5768233ddd89ad9c8265fcd32ba11437a7e` | 2026-11-27T13:33:18Z | Bannerism1 | ci(rust): temporary rustfmt correction export for B5 FFI |
| `6970bc683f18ec119ae1e160bec8f0f27b8f7792` | 2026-11-27T13:32:42Z | Bannerism1 | fix(native-abi): repair escaped line breaks in PCM zeroization |
| `55e257ae6d2c1f9ca50b898b1136307ece79456f` | 2026-11-27T13:32:34Z | Bannerism1 | fix(native-abi): correct PCM zeroization source formatting |
| `fe53aa06c4775f7543f052420a03bde3b63a4267` | 2026-11-27T13:31:18Z | Bannerism1 | security(native-abi): zeroize queued PCM on drain and drop |
| `7c9481374c98ff7185582ba812a0b65d39a388c8` | 2026-11-27T13:30:45Z | Bannerism1 | test(native-abi): cover capture C ABI lifecycle and PCM round trip |
| `b53117a523db4eaea47043caeab19e1439198de2` | 2026-11-27T13:30:32Z | Bannerism1 | feat(native-abi): declare capture dequeue and finish APIs |
| `f383c264f9589df16b5f19befbf0f7bf8efda9d8` | 2026-11-27T13:30:24Z | Bannerism1 | feat(native-abi): add PCM dequeue and drained finish ABI |
| `8f4487f39ad0f84e91a23afbd188d0035d3afff9` | 2026-11-27T13:30:11Z | Bannerism1 | feat(native-abi): export capture FFI implementation |
| `9b65333205075321b5bd75d12952df6411bf6d91` | 2026-11-27T13:30:05Z | Bannerism1 | feat(native-abi): implement bounded capture C ABI |
| `dc17decec7390e82512384193edf9c6f3fa22baf` | 2026-11-27T13:00:29Z | Bannerism1 | ci(android): trigger PR validation for native ABI changes |
| `5a14ab1711ccdd11895b4b97be78ff2f4acb1cfd` | 2026-11-27T13:00:05Z | Bannerism1 | docs(b5): record exact-head Rust and Android CI passes |
| `9200621807e4eb22c0106a8058cfa073e93cc591` | 2026-11-27T12:10:57Z | Bannerism1 | docs(b5): record memory cap and exact Rust CI evidence |
| `cb208c89c3c6386a5ca1be19d140dff85378e7c5` | 2026-11-27T12:09:05Z | Bannerism1 | test(b5): assert bounded queue allocation rejection |
| `cfc02bb3bf6f631152ccb49e3d16856235e26c3e` | 2026-11-27T12:08:57Z | Bannerism1 | fix(b5): format and cap PCM queue memory |
| `6cb726c04c52e1c948d6225b4d68978636e3171d` | 2026-11-27T12:08:12Z | Bannerism1 | ci: run Rust contracts on B4 and B5 PR branches |
| `d526323ece9541e20f97389ffd0ef0bfc24104d1` | 2026-11-27T12:08:06Z | Bannerism1 | ci: trigger Android contract on native ABI changes |
| `37ff7fc1366e0a9475d35ef80f716429ac14d4c3` | 2026-11-27T12:07:44Z | Bannerism1 | feat(b5): register bounded capture module |
| `d467adc7abda09901fb24b18624f138433039346` | 2026-11-27T12:06:36Z | Bannerism1 | docs(b5): define bounded capture implementation evidence |
| `9d5fcd1e920d0a09782f11ac527fe8581d02e23a` | 2026-11-27T12:06:18Z | Bannerism1 | feat(b5): expose bounded capture core module |
| `79710a9be5b629b2f1a4ceb87f5a849e14d459fb` | 2026-11-27T12:06:12Z | Bannerism1 | feat(b5): add fixed-capacity PCM ingress queue |
| `3af9acbf2e51a9b1f7eb223a78c863c46330ee85` | 2026-11-27T11:54:59Z | Bannerism1 | docs(b5): refresh exact-head CI and source audit evidence |
| `c06347e713e47463fd2dc390be67080f34cc1979` | 2026-11-27T11:33:37Z | Bannerism1 | ci(android): preserve exact-head validation runs |
| `cd8f35af5952ff38963a08d2cbb8b74181d56705` | 2026-11-27T11:33:16Z | Bannerism1 | docs(android): update B5 lifecycle integration checkpoint |
| `162289f75e76bd4a3364256c63569c099dc9bb00` | 2026-11-27T11:32:53Z | Bannerism1 | feat(android): connect capture to shared session lifecycle |
| `13bb3e6dec85e4315c31f706000091d43d793bee` | 2026-11-27T11:31:07Z | Bannerism1 | docs(android): add B5 capture evidence and open gates |
| `f6f34eb048a28215bd05d0632a617b95d31714f5` | 2026-11-27T11:31:05Z | Bannerism1 | docs(android): record B5 capture implementation status |
| `97bd745be105bb85850912daa5ff7a3c5398e0f4` | 2026-11-27T11:30:51Z | Bannerism1 | ci(android): run WAV header unit tests in B5 app |
| `9ca36038f01807ab421bccbf0e932cbb16d6dc1e` | 2026-11-27T11:30:47Z | Bannerism1 | test(android): add local app unit test dependency |
| `f23158884c503ca84c35786acf80039a414481d2` | 2026-11-27T11:30:34Z | Bannerism1 | fix(android): explicit microphone FGS and rate fallback |
| `727daae2b69087095080ba09cdfe68e8c3bbcadf` | 2026-11-27T11:30:15Z | Bannerism1 | test(android): verify canonical PCM WAV headers |
| `c106e594096f8731e12b62af4727abd117839654` | 2026-11-27T11:30:13Z | Bannerism1 | test(android): verify canonical PCM WAV headers |
| `a9374e7bec129ef6bb44470bc23aa0a25bca7226` | 2026-11-27T11:29:52Z | Bannerism1 | ci(android): trigger app build for recorder changes |
| `4b0221d31553760a4924143b69fd7cf45c6aeb66` | 2026-11-27T11:29:43Z | Bannerism1 | ci(android): build installable recorder app in Android gate |
| `681033fffabe6fe0902370a11a26271e062310e1` | 2026-11-27T11:29:35Z | Bannerism1 | feat(android): implement foreground PCM WAV capture |
| `638e0f94c7f4d1db252eb9ad8220678ce0697597` | 2026-11-27T11:29:18Z | Bannerism1 | feat(android): scaffold native B5 recorder shell |
| `3613b6de55f796a62f27221dc6c33016163bedef` | 2026-11-27T11:29:16Z | Bannerism1 | feat(android): scaffold native B5 recorder shell |
| `cec5a0e35e3777c93c2ca654160be31160308da6` | 2026-11-27T11:29:13Z | Bannerism1 | feat(android): scaffold native B5 recorder shell |
| `a2f15f2f89526da46bc57c2fe4f5972a3869c612` | 2026-11-27T11:28:39Z | Bannerism1 | build(android): include B5 recorder application |
| `71f24a975cd94eb8af3e9f9bdd62ec2861880bc4` | 2026-11-27T11:28:36Z | Bannerism1 | build(android): register Android application plugin |


## Ledger snapshot commit (previous snapshot)
| `b412ae8878ac94e4565af51adbaa543388bf9d47` | 2026-11-29T00:36:03Z | Bannerism1 | docs(ledger): refresh complete main and PR commit history |


## Governance/order/review continuation
| `1f064be6b2b224bbed31148a0ca5a72c92b94837` | 2026-11-29T00:36:29Z | Bannerism1 | docs(ledger): record previous complete-history snapshot commit |
| `3a2a6a9a916a2c0b8cef1ca9935f1c7fa65f6b18` | 2026-11-29T00:36:41Z | Bannerism1 | docs(orders): record ORD-G-004 execution and current exact-head gates |
| `8d108eb1b32cbf99a4d4544cddcbdb960b9ecb0a` | 2026-11-29T00:36:43Z | Bannerism1 | docs(review): record ORD-G-004 evidence review and blockers |


## Final main-history continuation
| `69cda6b64d70f101d9d45df7845f5e5d9998eeab` | 2026-11-29T00:36:51Z | Bannerism1 | docs(ledger): record ORD-G-004 order and review commit metadata |
| `1ad3d49a0d1259d69093d3bbaa3748a861b59ed9` | 2026-11-29T00:37:12Z | Bannerism1 | docs(state): finalize ORD-G-004 complete commit ledger and current CI status |
| `1c8494821ca31036ff5be80a59dc70813d84f0e0` | 2026-11-29T00:38:03Z | Bannerism1 | docs(audit): refresh ORD-G-003 with current Rust matrix and Android pending |


## ORD-G-006 candidate branch commit ledger — exact candidate history continuation

Candidate branch: b4-b5-controlled-validation-candidate. PR #7 remains draft/open/unmerged. The following GitHub-returned commit SHAs were created during ORD-G-006:

| Commit SHA | Scope / change |
|---|---|
| e0d7f7551f9437788bd55b9ebcddb63f2efc7a3b | Add exact planner-supplied API23 gate shell script |
| 746c477384104451262b34910c60b1e0e1b4b674 | API23 step dispatch via bash; script path filters in push + PR |
| 1da276b3b0740dd2293bc5b0d121e782280937c7 | Rust durable-store ENOSPC and publish-before-journal fault tests |
| 60de362488cfb339ca02e057351d4befa621ba1d | SQMOTION v1 normative semantic contract |
| 6468c5c7f4ff357248c6cd8d526a813ba8c23c87 | Splash Video V1 JSON manifest schema |
| 2682a3b3628321cc3791240e01e506945f35d58c | Fault injection matrix and recovery classification |
| d0a89d3095b3572c5d480b5df305f205702a8a51 | Crypto self-audit checklist (initial) |
| d339b3287b0825fe96454fec17045f8e1134af9c | Correct self-audit source blob identifier |
| 33ceeae501024123d6ce21ffe64a4e12934db278 | Idempotent same-process SQVE sink finalize |
| 5e22c3c19b4ea5d11d08edc6e05a9e50720454b5 | Repeat-finalize + truncated terminal ciphertext tests |
| 512f35acfd7535a90aa47ff2bc0e9f76d03c8e83 | Fix JSON Schema regex escapes; JSON parse verified |
| 3be8b01636b6071fe0f1599a7d1865fbfc5c0b10 | Reconcile ORD-G-006 execution record |
| 8173830cccd661ff8eba40442bc692548d5147d2 | Repeatable non-destructive crash reconciliation test |
| 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a | Rustfmt correction for fault tests; final candidate SHA at overlay time |

### ORD-G-006 exact-head workflow ledger

| Workflow | Run ID | Tested SHA | Conclusion at ledger snapshot |
|---|---:|---|---|
| Rust contract validation | 46209992518 | 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a | SUCCESS |
| Cross-platform Rust/KMP matrix | 46209992496 | same | IN_PROGRESS |
| Android Vault/API36/API23 | 46209992508 | same | PENDING |

Earlier exact SHA 897cde0a5e5df261a379a1b4e9c229ed42e1c363 Android run 46207110610 failed in API23 shell dispatch before provider tests; it is diagnostic evidence, not acceptance. Two consecutive API23 greens at one final SHA remain unverified.

Commit granularity note: GitHub Contents API commits in this execution were applied as individual branch commits, not a single atomic G6 push. The final source commit triggers the exact-head workflow set. Do not infer that the earlier commits share the final SHA.

P0 acceptance remains OPEN: service-to-durable-store finalization integration, authenticated SQAC anchor bound to final artifact/journal, non-destructive authenticated startup recovery, migration-preservation proof, and complete fault/device matrix.


## ORD-G-006 final candidate CI status amendment

Exact candidate SHA: 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a.
- Rust run 46209992518 — SUCCESS; cargo fmt, native C/C++ ABI layout, workspace tests, Clippy.
- Cross-platform run 46209992496 — SUCCESS; all 6 KMP/Rust platform jobs completed green.
- Android run 46209992508 — PENDING/QUEUED at query. No API23 test conclusion.
The earlier Rust failure run 46209944637 at SHA 8173830 was only a rustfmt diff in the new fault tests; corrected in commit 8c176f3e and rerun green at the final SHA.


## ORD-G-006 final candidate SHA continuation

| Commit SHA | Scope |
|---|---|
| 1de67f700f75a52fe9041c9ed1d0aafb9728ad91 | Git tree mode correction: .github/scripts/api23-vault-gate.sh = 100755 (verified from commit tree) |
| bb6f0bf8e724bf7415365bd67287052453a84043 | Final source test commit; triggered all three required workflow families at exact SHA |

Final-SHA run ledger (bb6f0bf8e724bf7415365bd67287052453a84043): Rust 46210234248 IN_PROGRESS; cross-platform 46210234183 QUEUED; Android 46210234217 PENDING. The previous SHA 8c176f3e157c21d66cd2026d3c76c5f58cc52c9a passed Rust 46209992518 and cross-platform 46209992496 (all 6 jobs), but is not the final-head acceptance SHA. API23 consecutive green requirement remains open.


## ORD-G-006 main governance/evidence commits

| Commit SHA | Main-branch artifact |
|---|---|
| 56fb618a12b366335e50130c493913eaf9480ee4 | ORD-G-006 order registered in docs/ORDERS.md |
| 98beae35ca82d523d757f172a4735ae4933822b0 | Initial G6 disclosure overlay |
| 5d420e758d877533257a32f9e8fa308f4529365b | Matrix run conclusion overlay |
| 5fbbf16cc00d34a5b2be0eeb609fdd156b926a6e | Final candidate SHA disclosure refresh |
| 69df5d8354a4f5c99d466510c0d0b890001a3ee7 | Candidate commit ledger continuation |
| 557bfb09b0dea9bbe7119325f50605573eab7bb4 | Exact-head matrix amendment |
| 30becc80543b1047c61e85ad21a72cbb0c709594 | Final candidate SHA/run-ID ledger amendment |
| 31880891a90ca75a9da646107eb88db882136ec3 | Project-state G6 checkpoint |
| 17336856a2c0039376224e0284c93fc5f7258d13 | Project-state matrix pass update |
| b40ab419d3efb7ae9631d4f8b93d3eb64256936f | Project-state final SHA/run-ID update |

Ledger is append-only evidence; the commit produced by this update is the next ledger snapshot and is recorded by the following snapshot entry.


## ORD-G-007 candidate commits and exact failure evidence

| Commit SHA | Scope |
|---|---|
| 5ebd0c3a98eaa3412333299a4585a1ca79af5570 | Fix Android SQVE sink compile error; restore repeat-finalize idempotence in correct method |
| 20b47104b0197eba250a1443ff1b05d1d7cc78a5 | Common domain VaultAnchorState + seal presentation contract |
| fd121cbc6207f1fb352e99526fda1fe0460e785b | Domain tests: pending badge and independent integrity classification |
| 218ba5925bf4f62d74688c7a8be031863b2f99ed | R6 anchor-deferral threat model |

Failure evidence: run 46210234217, job 141182891076, failed step "Assemble Android recorder application and run unit tests"; compileDebugKotlin errors: unresolved pcmBytes at sink source lines 54/55, return type mismatch Unit vs Long at line 56. Tests never executed; report artifact absent as expected after compile failure. Fix SHA 5ebd0c3a98eaa3412333299a4585a1ca79af5570, Android run 46211125233 still IN_PROGRESS at last poll.

G7-2..G7-4 remain unclosed: no SQVE+SQJ publish commitment implementation, no end-to-end coordinator wiring/auth-open issuance, no migration fixture E2E, no commitment-authenticated recovery. Do not claim acceptance.


## ORD-G-007 latest evidence amendment

Additional ORD-G-007 candidate commit: 28d1c27c07465fddab06535f46fa05cf43bbb752 — append R1-R6 deferred-anchor self-audit and exact G7-1 evidence; marked implementation gaps explicitly.
