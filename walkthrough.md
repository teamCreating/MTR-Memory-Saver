# Walkthrough

## 2026-11-11T11:45:24.254135+08:00 (UTC+08:00)

Extracted this module into an independent Git repository, preserving 66 memory-subtree commits from parent revision 2c005600e0273fa5f880cf07fd3a30769b1ad6c6. The extracted history tip is 609199f75991dafb021f6df28a955fbe1fe2c37d before this layout commit. Build-tool history remains available in the parent repository; the standalone builder and its tests are now owned here. No remote is configured.

Consolidated 51 Java files under src/main, src/platform, src/experiments and src/compatibility. Moved all 29 existing JARs and their original manifests into dist/releases, dist/compatibility, dist/experiments and dist/archive. JARs and new dist/local builds are ignored, while delivery manifests and the generated artifact index remain tracked. Kept historical guides and evidence in their existing report directories. repository-origin.json records all 109 file moves and their original hashes so recording-time paths remain interpretable without rewriting evidence.

Removed the builder's game_test_instance import and implicit parent paths. The standalone build requires an explicit external prepared instance, installs its launcher dependency through requirements.txt, resolves sources relative to its own repository and places intermediate classes in ignored build/. Existing release hashes, variant selection and loader checks remain intact. The parent's small compatibility entry point preserves fixture imports and its legacy default instance. Added BUILDING.md and updated delivery links and historical command paths. Byte-preserving Git attributes retain fingerprinted source/evidence bytes; some previously normalized text blobs now record the exact existing working-file line endings.

Validation: all 974 original non-Markdown files retain their SHA-256; all 29 JARs match their original manifests; all module Markdown links resolve. Four active-client classpath tests and four parent performance analyzer tests pass. Installed dependencies in an isolated virtual environment and rebuilt with Python isolated mode from an unrelated working directory: Fabric baseline, NeoForge baseline, official NeoForge 21.1.248 v0.3.0 and its Performance-v6 v0.3.1-v6 variant. All 17/17/42/42 JAR member payloads respectively match the original deliveries; only container timestamps differ. See repository-verification.json. No game was launched and no delivered mod or external instance was modified.

Automatic approval rejected verified-empty-directory cleanup with only "blocked by policy" and no more specific reason. The now-empty old source directories remain locally; Git does not track empty directories. Source and artifact files are fully relocated.

## 2026-11-11T17:19:01.7138833+08:00 (UTC+08:00)

Renamed the main Java package from dev.abenli.mtrmemory to site.benli06 and the Mixin package to site.benli06.mixin. Relocated all 51 Java files across 18 common, platform, feature, compatibility and archived source trees. Updated imports and generated Mixin metadata; the mod ID, versions, release fingerprints, algorithms and dependency declarations remain unchanged. The Java package is declared once for build metadata. Historical JARs and their recorded evidence remain intact; BUILDING.md identifies the earlier source revision for reproducing them.

Added src/main/resources/pack.mcmeta with resource pack format 34 for Minecraft 1.21.1. Its description uses a translation key with en_us and zh_cn language files instead of a fixed display string. The builder copies the complete resource tree to each JAR and records resource SHA-256 values and the current Java package in its build manifest. Fabric icon and NeoForge logoFile both refer to pack.png.

Created an original 512 x 512 RGBA pack icon using a train, memory-chip pins and railway tracks in navy, teal, ivory and amber, without lettering. The editable procedural source is tools/render_pack_icon.py; optional requirements-artwork.txt supplies Pillow for regeneration, while ordinary mod builds use the committed PNG. Visually inspected the full image and a 128-pixel preview.

Validation: all 51 Java source files equal their pre-change versions after only package/import replacement. Four isolated real builds pass: Fabric baseline, NeoForge baseline, official NeoForge 21.1.248 v0.3.0 and Performance-v6 v0.3.1-v6. The reusable namespace verifier compares every actual class file after normalizing only constant-pool package references: all 9, 9, 34 and 34 classes respectively match the historical baselines. It also verifies every registered Mixin class, unchanged loader identity/dependencies, resource bytes and manifest hashes, pack format, translated description keys and PNG dimensions. Four active-client classpath regression tests pass. See evidence/namespace-branding-20261111.json; the new JARs are in ignored dist/local/site-benli06/. No game was launched or mod installed, so historical gameplay evidence retains its original scope. The parent repository was not changed.

## 2026-11-13T21:33:43.1533607+08:00 (UTC+08:00)

Renamed the current display name to MTR Memory Saver. The builder uses one shared MOD_NAME value for Fabric name and NeoForge displayName; README and BUILDING titles and both localized pack descriptions now use the requested branding. The existing translation key and mod identity remain compatible with historical artifacts. Updated the namespace verifier to require the current display name while continuing to compare every other loader identity and dependency field against the historical baseline.

Rebuilt the Fabric baseline and official NeoForge 21.1.248 bounded-cache v0.3.0 into dist/local/memory-saver/. Both artifact checks pass, covering 9 and 34 classes respectively, declared Mixins, localized descriptions, icon, pack metadata, source/resource hashes and loader identity/dependencies. These are build/package checks; no client was launched or mod installed. Only this independent repository was changed. Whitespace checks pass.

## 2026-11-13T21:55:35.7887215+08:00 (UTC+08:00)

Added TECHNICAL.md as an English implementation and evidence report against source revision fdaa0033961393229621230740e94e7d19a88aab. It describes source selection, shared Blockbench futures and independent facades, property-selected displays, reader-local JSON state, exact packed vertices, segmented resource reads/unpacking, UTF-8 digests, bounded LRU admission and the Performance-v6 integer-color/GPU lifecycle adaptation. The version history preserves rejected experiments, heap failures and corrected observer scope instead of presenting every attempt as a useful optimization.

Separated exact historical gameplay-tested binaries from current site.benli06/Memory Saver builds and the newer 669-entry catalogue. Recorded the MC1.21.1/Java21 targets, actual NF21.1.265 and NF21.1.248 trials, exact MTR/companion hashes, build-time hash guards versus runtime dependency checks, and lower-bound loader declarations versus tested compatibility. Runtime tables retain sampled-memory coverage gaps, GC/frame limitations, scheduler settings and the boundaries of representative DC01 caches/images. README and BUILDING link the report; README now describes admitted cache weight and potential rereading without implying measured physical I/O or timing costs.

Validation: re-compared the recorded 3 GiB v0.2.9 failure and v0.3.0 acceptance context; targets, loader, JVM arguments, all pack hashes/order and non-companion mod fingerprints match. Rehashed all four historical v0.3.x delivery JARs against manifests. All 3 v0.2.9 and 30 v0.3.0 referenced evidence files match. The v6 index resolves 80 current matching entries including raw JFR files; NF248 resolves 63. Six moved/edited source/guide entries match their original hashes at revisions 37f3bb7, 71a7a93 and 609199f. Every local link in TECHNICAL, README and BUILDING resolves, Markdown fences balance and whitespace checks pass. No Java/build-tool/resource changes, new game trial, installation or parent-repository change was made.

## 2026-11-14T00:00:14.3328753+08:00 (UTC+08:00)

Engineered version 0.4.0 with Gradle 8.14.3/Java 21 dependency bootstrap and four explicit official/v6, NF248/NF265 targets. Stable source directories replace feature-flag source substitution. Legacy experiments and the instance-dependent builder remain separate for historical reproduction. Default builds download and verify the official MTR dependency; custom/offline builds require an explicit audited JAR. Added exact runtime MTR fingerprint checking, closed loader declarations, deterministic artifacts and verified build manifests, release bundles, MIT license, support/install documents and hosted CI configuration. Archived long historical entry documents without rewriting runtime evidence. ENGINEERING_REVIEW.md records the failed-parse pending-future defect and prioritizes bounded in-flight work, failure cleanup and repeatable acceptance.

Validation: all four targets build, test and verifyRelease; each preserves all 34 historical baseline classes after namespace normalization. Three fingerprint tests and four Python classpath tests pass. Two clean default releaseBundle builds yield identical JAR SHA-256 2da554aaa25daf4438cd994d916f858cd8becb1f8432bd73b63867bc1050eb2f. evidence/engineering-build-040.json records all target identities. The runtime compatibility guard has compiled but has not yet been applied by a running game. Hosted CI/public release and GPU acceptance are not claimed. Parent repository unchanged.

## 2026-11-14T00:16:31.3113897+08:00 (UTC+08:00)

Replaced pack.png with the user's supplied Minecraft Transit Railway RAM Upgrade artwork. Preserved the original 1254 x 1254 RGB PNG byte-for-byte under artwork/pack-icon-source.png (SHA-256 627300a098c12f4deee3c803e91ce4a10eeaacfe58f550572f84ca9a56492f0b). Updated tools/render_pack_icon.py to import that saved artwork and generate the existing 512 x 512 RGBA resource icon using Lanczos resizing without cropping. Added source provenance and regeneration notes under artwork/README.md. Existing pack and loader references continue to resolve pack.png.

Validated source byte equality, PNG structure/dimensions and byte-identical regeneration. Visually inspected the full output and generated a 128-pixel preview. The current output SHA-256 is 9b9f413f5e6d0350be08e2460b1b9cbe84e317143976b4b1b13208d09ffac8a7. No mod build or runtime acceptance was run during the concurrently active main-thread engineering changes. Icon/source/importer changes and this log append remain unstaged for that work's integration; existing staged engineering changes were not modified.

## 2026-11-14T00:23:14.4184488+08:00 (UTC+08:00)

Implemented version 0.4.1 runtime engineering. The Java-only GenerationWorkCache queues resource descriptors under bounded admission, performs provider/path fast lookup before read/hash, shares content aliases without blocking another worker, retires generations atomically and resolves failure/timeout/cancellation terminally. Module work contributes native parsing tickets and runs the original native Runnable inline only inside an owned thread-local scope; failed native parses without publication now fail their shared futures. Running canceled work retains tickets/read permits until its actual exit. Official/v6 facades record failures and preserve v6 close ownership. BoundedTextCache evicts before LRU insertion, bypasses oversized raw entries before compression, bounds ineffective compression output, shares concurrent reads and isolates retired generations. Segmented reads guard size growth; vehicle JSON uses retired epoch objects and guarded parsing; digest interruption is explicit. Added runtime contract/configuration and separate client acceptance criteria without declaring a new gameplay pass.

Validation: 17 new lifecycle/key/text tests and three fingerprint tests pass on each of the four targets; four Python classpath tests pass. Adversarial tests cover 1,000 text and model-cache generations, read/parse/hook failure, retry, queued/running cancellation, admission interruption, queue backpressure, timeout with ignored interruption, stale results and late registration completion. All four build/test/releaseBundle results and candidate identities are recorded in evidence/engineering-runtime-041.json. No game or ordinary client was modified; native Mixin application, rendering/GPU lifecycle and end-to-end load/frame performance remain explicitly unobserved for these candidate JARs.

## 2026-11-14T01:13:55.4739992+08:00 (UTC+08:00)

Completed version 0.4.2 acceptance engineering. Migrated native packed-mesh, display-retention, JSON-reader, real-model and segmented-reader audits plus the streaming JFR exporter/analyzer into this repository, replacing parent/launcher imports with explicit inputs. Added native-reference JUnit checks and independent UTF-8 digest boundaries. Implemented an alternating paired real-input source-lookup benchmark with fixed heap/inputs/query controls, artifact/archive/entry/source hashes, live-thread allocations, sampled heap, raw GC/JFR and explicit observation limits. Separate common/v6 probe JARs now exercise actual client Mixin publication and GPU ownership and are excluded from product releases. Added automated isolated client smoke entry points and documented full-pack/reload/long-session acceptance gates. Release bundles now contain their own concise target README, preserved docs hierarchy, configuration and working installation/support links.

Actual runtime validation exposed and corrected an engineering error: initial 0.4.0/0.4.1 v6 presets declared the official MTR metadata version, so their exact range rejected the custom binary. The v6 target now declares 4.1.0-beta.2-mc1.21.1-performance-v6 and every build verifies actual binary metadata as well as SHA-256. Those earlier v6 candidates are explicitly invalidated in SUPPORT.md; the original mismatch log/crash is retained. NeoForge's JUnit launch target is fixed to the server side, so client Mixin verification uses a real isolated client instead of changing the launcher's internals. Windows flat JUnit loading also failed with the supplied Chinese-named v6 artifact; verified bytes now enter a content-addressed canonical dependency cache before compile/test. Supplied source files are unchanged.

Validation: all four targets pass build/test/verifyRelease/releaseBundle/probeJar with 24 Java tests each; eight Python tests pass. Native reference audits compare 1,400,028 vertices in 27 cases, ten part-cache cases and independent native JSON readers. Three actual official-MTR model parses pass packed emission, bounds and both merge directions. Official/v6 NF248 development clients pass actual factory/accessor/executor Mixin publication, path hit, injected read failure/retry and native ticket/permit cleanup. The v6 probe passes 100 synthetic ownership cycles in the real GL render-thread context at the title screen. Base-v6 loading reports 2,631 requests, 2,524 path hits, 107 parses, zero pending/outstanding work and peak two read scopes. These runs use current development classes and base MTR resources; packaged full-pack/world and long-session acceptance are not claimed.

Three paired four-file microbenchmarks at the same 3 GiB heap over two generations/three queries keep result hashes equal: 24 to eight digest calls, median allocated traffic 1,589,029,200 to 457,858,728 bytes. Baseline elapsed range 17.36-44.23 seconds versus candidate 4.16-5.42 seconds; the slow first baseline remains in the raw data. The digest stands in for native parsed geometry, so these are source-work results rather than whole-game GC/frame results. The measured candidate SHA-256 equals the final official-nf248 0.4.2 JAR. Four delivery manifests, raw recordings/logs, client/GPU results and check reports are tracked under evidence/engineering-042/. ZIP navigation checks and whitespace checks pass. Historical full-pack Full-GC pauses, 20 consecutive full-pack reloads, two-hour route behavior, packaged release certification and NF265 client/GPU checks remain separate gates. Only this repository and its isolated build directories were changed.

Final evidence bookkeeping includes every archived raw file in the SHA-256 map and excludes the map itself. A narrowly scoped Git whitespace attribute preserves the original crash-report bytes instead of trimming recorded output; its original SHA-256 remains unchanged.

## 2026-11-14T22:19:13.828276+08:00 (UTC+08:00)

Implemented a scientific optimization/comparison workflow in the independent repository. Source experiments now separate plan, run and analysis: freeze a configurable primary endpoint/regression budgets, hashes for artifacts/JDK/input archives/tool sources, seeded counterbalanced A/B and identical-baseline A/A trials, matched plain/profile instrumentation, real-input warm-up and independent Python answer oracles. Preserve nonzero exits, timeouts and interrupted checkpoints; reject reuse, changed evidence, changed heap/workload, missing/duplicate/reordered trials and shared incorrect answers. Exact sign-test median intervals retain insufficient precision as inconclusive and require A/A equivalence rather than interpreting lack of significance as equality. Added workflow documentation, policy configuration and Python-tool CI. The mod runtime and version remain 0.4.2.

Completed all 48 preregistered JVM trials comparing existing official-nf248 0.4.0 and 0.4.2 artifacts with four real inputs (including 65,255,687 bytes), one warm-up epoch and one measured epoch, two queries, exact 3 GiB heap. Every result/warm-up oracle and effective heap matches; all trials exit normally. Plain paired allocation median changes by -62.3803 percent and elapsed time by -71.3122 percent. Allocation primary and time guardrail pass, but A/A timing intervals [-35.8728, +48.1922] percent plain and [-8.1040, +22.5473] percent profile do not establish equivalence inside the predeclared +/-15 percent band. Overall performance acceptance is therefore inconclusive, with no discarded observations or relaxed budgets. Retained raw JSON/logs, all 24 JFR recordings, exact plan/execution, independent byte-identical reanalysis and evidence fingerprints under evidence/source-protocol-20261114/. These are reconstructed source-work results, not native full-loader, GPU, full-pack or gameplay acceptance; desktop power/background/thermal limits are documented.

Corrected JFR phase attribution to exclude and count GC/tick spans crossing observation boundaries, reject invalid/naive windows and invalid frame intervals, and reject empty duration syntax. Replayed the first scheduled baseline/profile recording through the real exporter/analyzer using separate warm-up/measured windows. All 27 Python tests and 24 official-nf248 Java tests pass; changed Markdown links and whitespace checks pass. Production instances/worlds/packs, delivered JARs and the parent repository are unchanged. Commit uses A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-15T03:17:24.3015764+08:00 (UTC+08:00)

Repaired the admission-generation race in the official MTR Memory Saver candidate 0.4.3. Model requests capture their generation before descriptor admission and reject retirement before insertion. Text and vehicle-JSON requests capture their generation before read admission; read waiters observe retirement without waiting for an uninterruptible owner to exit. Text hits/followers recheck retirement after restoring data. Running owners retain their real permit/ticket until exit. Also reject malformed, nonpositive and out-of-range configured integer limits explicitly, and apply digest interruption consistently to short and large inputs. Native geometry/model algorithms and resource packs are unchanged by these code fixes.

Expanded the Java suite from 24 to 41 tests per official target, covering waiting-caller retirement, JSON concurrency/reload, pending content-alias failure/retry, alias cancellation preserving siblings, owner cancellation, interrupted/recursive admission, strict configuration boundaries and stream ownership on failure. The independent admission audit compiles historical 5282a7f sources and repaired sources separately: both historical model/text waiters read stale inputs, while both repaired waiters are rejected with zero stale reads and balanced cleanup. Raw source snapshots, compiler/process logs and fingerprints are retained under evidence/engineering-043/admission-regression/.

Validation: official-nf248 and official-nf265 releaseBundle/probeJar builds pass with 41 tests each and zero failures; 27 Python tests pass. Exact new build identities and JUnit reports are retained under evidence/engineering-043/. The verification plan keeps packaged-client, full-pack, runtime fault recovery, twenty reloads, two-hour route and controlled full-client comparisons outstanding. New v6 verification is paused as requested; no v6 candidate was built or tested. This commit records the core repair stage and does not claim the full goal or gameplay acceptance is complete.

## 2026-11-15T03:31:52.6773533+08:00 (UTC+08:00)

Added an independent prepare/launch workflow for actual packaged official companion JARs in fresh ordinary NeoForge clients. The optional public minecraft-launcher-lib API is separated from mod/build dependencies. Preparation verifies embedded/build/matrix identities, copies a stopped SDK client, freezes ordered archive/settings/world/mod hashes and preserves the SDK profile. Launch rejects changed prepared inputs and records the actual JVM command and PID. A same-version fingerprint negative-control option changes only the copied MTR ZIP comment. Six tool regression tests cover inconsistent/changed/wrong-target identities; all 33 Python tests pass.

The actual official-nf248 0.4.3 packaged JAR (ddd52ad4da670808c044f9f492b321a638e8bed3b5a0c1e8fb606750a97b1f11) passes base-resource startup, factory/accessor/native-executor publication, path hit, injected read failure/retry and ticket/permit/key cleanup in an ordinary client. The log resolves classes from that packaged companion, not development class directories. This is base-resource acceptance only; the client exits normally after its probe. Exact launch/control/result/raw-log evidence is retained under evidence/engineering-043/packaged-smoke-nf248/.

Expanded the separate loader probe to retain partial checks and test missing, truncated and wrong-root inputs with same-path correction/retry. The real 0.4.3 client passes missing-input recovery but fails truncated_terminal_failure. Audited official Utilities.parseJson bytecode catches the syntax exception and returns an empty JSON object; the shared loader consequently treats a truncated model as successful empty geometry. Preserved this actual failed run under packaged-faults-before-fix-nf248/. The next repair will retain the native Gson parser but stop promoting this malformed model fallback to a successful shared source. Full-pack/reload/long-session/performance gates remain active; v6 verification remains paused.

## 2026-11-15T03:43:32.6647136+08:00 (UTC+08:00)

Repaired malformed Blockbench handling in official candidate 0.4.4. Shared input construction now calls the same native Gson parser directly and propagates malformed/non-object input instead of inheriting Utilities.parseJson's empty-object fallback. Native Blockbench schema, baking, bounds, vertex storage and vehicle configuration readers remain the original algorithms. New regressions reject empty/truncated/non-object model inputs and compare valid model schema serialization against the native utility path.

Expanded the separate acceptance probe with oversized input and a native-parser pause gate. Its optional Mixin pauses SharedBlockbenchCache.submitNative after the real MTR parseStarted ticket is raised, then resumes the original Runnable unchanged. This tests cancellation while both native and module ownership remain live, replacement publication while the old parser is blocked, late publication rejection and cleanup. The gate and its metadata are absent from the product JAR. Cleanup checks wait for both ticket and outstanding-work settlement, including the short interval between native ticket exit and descriptor release.

Validation: official-nf248 and official-nf265 build/releaseBundle/probeJar pass with 43 Java tests each, zero failures; the latest Python suite has 33 passing tests. The actual ordinary official-nf248 client using the packaged 0.4.4 JAR passes all 24 loader/fault checks, including missing/truncated/wrong-root correction and same-path retry, oversized rejection, native-parser retirement and all ticket/permit cleanup. It exits normally. The actual failed 0.4.3 truncated-input run remains unchanged as the negative control. New exact build manifests, JUnit results, packaged run controls and raw logs are archived in evidence/engineering-044/.

Updated the support table to distinguish current 0.4.4 official evidence from historical 0.4.2 v6 evidence and record the requested v6 validation pause. Packaged wrong-binary rejection, latest full sixteen-pack/native-catalogue world checks, twenty reloads, the two-hour route, full-client comparisons and official-nf265 runtime checks remain active in the verification plan. This stage does not complete the overall goal.

## 2026-11-15T03:48:30.138492+08:00 (UTC+08:00)

Audited remaining Memory Saver 0.4.4 coverage only for official MTR 4.1.0-beta.2; new v6 verification stays paused. Added docs/COVERAGE_OFFICIAL.md and synchronized the acceptance/support statements and verification plan, removing already-passed packaged NF248 fault checks from the remaining list. The full sixteen-pack/669-entry isolated client preparation completed; it has not launched and therefore supplies no new full-pack runtime pass.

Inspected the actual packaged wrong-binary run. All 12462 MTR ZIP entries retain identical bytes and only the ZIP comment differs, with the original matching the audited official SHA-256. BinaryFingerprint.require detects the mismatch, but Mixin catches CompatibilityPlugin.onLoad, warns that configuration selection failed and continues loading 423 base vehicles. The independent probe fails factory_mixin_applied and exits; this is not an incompatible-binary startup failure. Preserved exact plans, launch, raw logs, probe result, assessment and file hashes under evidence/engineering-044/packaged-mismatch-nf248/. No crash report was produced.

Remaining gates include this observed startup rejection failure, full-pack behavior, twenty reloads, two-hour unpaused route, controlled full-client comparison, NF265 packaged runtime, actual registration callback ordering and final artifact delivery. Callback ordering remains an unverified risk rather than a proven race. No production code, resource pack or ordinary instance was changed. Validation checks original/modified JAR entry equality and log/probe assertions; documentation links and whitespace are checked before commit.

## 2026-11-15T04:24:37.868858+08:00 (UTC+08:00)

Implemented official candidate 0.4.5 mandatory fingerprint rejection using MixinInitialisationError, the framework standard fatal initialization type used by its own required-version/feature checks. Preserved the original fingerprint cause and removed unused plugin imports. The actual NF248 same-version ZIP-comment mismatch now exits with Java code 1 before MTR resource/vehicle registration, with no probe installed. Correct packaged candidates on NF248 and NF265 each pass all 24 loader/fault checks and exit normally. Both official targets have fresh 43-test JUnit runs; all 64 standalone Python tests pass. New v6 validation remains paused.

Added explicit launcher exit observation and frozen optional NativeMemoryTracking. Added an independent low-frequency client observation probe for actual pause/world/game-time/heap/native/module ownership and true CustomResourceLoader HEAD/RETURN thread/nesting records. All observation hooks remain excluded from product JARs. The independent Windows observer validates the actual process handle/start time/command, freezes source bytes, preserves raw samples/logs, distinguishes unique-ID and declaration counts and requires confirmed external F3+T plus full ResourceManager/native epoch/settled-state evidence for twenty reloads. No UI input is performed by it. Missing state, native decode/parse failures and incomplete evidence cannot pass.

Static official native-call-chain evidence shows registration finish is a synchronous reload RETURN injection, not a late native future callback. The first actual full-pack reload is paired on the render thread with nesting one; twenty real full reloads remain necessary. Verified the current 16 archives and 669 native entries: actual declarations and mode/ID pairs total 1092, distinct ID strings 1091. Current vehicle-referenced largest Blockbench input is 13141932 bytes, while the historical 65255687-byte BB asset is currently unreferenced. Native Java21 text measurements identify the actual largest current OBJ as 102035449 ASCII/Latin1 UTF-16 code units, exceeding the 3 GiB default limit by 1372153 units. The complete actual 0.4.5 full-pack client reaches registration and zero module/native ownership, but logs this valid OBJ decode rejection, so full-pack acceptance fails. Broader native OBJ queue/MTL ownership is an existing foreign-native boundary, not an invented whole-process RAM promise.

Preserved exact failed full-run logs, GC log, native observer, preliminary raw OS/NMT/GPU samples and recovered JFR chunks. Two screenshot captures timed out and no visual interaction result is claimed. During export, a Python read accidentally used Windows default GBK decoding; it failed before JFR/NMT export, while subsequent PowerShell stop commands still terminated the isolated failed client and preliminary observer. This sequencing mistake is recorded explicitly. Recovered two surviving disk chunks: the first closed chunk is valid and covers 171 seconds; the final open chunk and concatenated recording are incomplete. This is defect evidence, not controlled performance acceptance or a spontaneous game crash. Future dependent native-shell actions require explicit exit-status checks.

Evidence, bytecode references, full catalogue/text measurements, build identities and fresh JUnit XML are archived under evidence/engineering-045/. Updated support, runtime/acceptance guides and coverage plan. Required full-pack repair/reload/two-hour/performance and changed-artifact delivery work remain active. Only this repository, its ignored isolated instances and associated temporary test recordings were changed; no ordinary world/resource pack was modified.

Final verification resolves all changed documentation links and both release ZIP navigation trees, verifies every archived reference hash and confirms probe classes are absent from product JARs. A narrowly scoped Git whitespace attribute preserves the exact captured javap transcripts and their indexed line-ending/terminal bytes, as existing attributes already do for raw logs. Edited production code, tools and documentation pass the whitespace audit.

## 2026-11-15T04:28:25.479219+08:00 (UTC+08:00)

Completed the tracked-evidence inventory audit. The repository-wide class-file ignore rule omitted the three archived native text-measurement class files while their hashes were already indexed. Explicitly included only those evidence binaries so a clean checkout contains every indexed file; no product or runtime behavior changed. Rechecked the tracked inventory and exact Git blob hashes against the 0.4.5 evidence index.


## 2026-11-15T06:21:31.898993+08:00 (UTC+08:00)

Implemented Memory Saver 0.4.6 only for official MTR 4.1.0-beta.2 on the two explicit NeoForge targets; new v6 verification stays paused. Default decoded-text admission now derives its limit from heap/16 and uses a shared weighted workspace (heap/4, at least four times an explicit text limit). At 3 GiB these defaults are 201326592 UTF-16 code units and 805306368 workspace bytes. Readers exceeding their fair share preserve original UTF-16 units in owned temporary snapshots, release their partial share, then claim the complete restoration budget. Equal-weight waiters retain distinct identities; cancellation, exceptions and normal exit release ownership and delete snapshots. Compression claims are nonblocking and busy workspaces retain exact raw cache entries. Caller/native-retained strings, object overhead, fixed buffers, pending GC and GPU models remain outside this temporary-payload accounting.

Official native resource reads propagate actual open/read/close and decoded-size errors through StrictResourceText, replacing only the identified readResource invocation. IOException causes survive; guard and cancellation failures remain terminal. Native UTF-8 replacement, successful empty files and Optional.empty cache semantics are preserved. A corrected missing resource still needs native cache retirement/reload. Actual-Resource stream fixtures and their Mixin are confined to the separate acceptance probe and excluded from product JARs.

Validation: each official target passes 61 Java tests. The final standalone Python suite passes 100 tests, including 61 observer cases, with unchanged source bytes during execution; intermediate 91-test output and matching observer/test snapshots remain preserved. Both real packaged official clients pass 24 lifecycle plus 18 actual resource checks and exit normally. Their full-history JFR configuration freezes maxsize=0, omits maxage and preserves readable recordings. The actual 102035449-unit authored OBJ passes exact NF248 source/reencoded-byte equality at 3 GiB with CompactStrings enabled and disabled, including eight forced-spill native charset/replacement controls per mode. Workspace peak is 408141796 bytes, with all ownership/files settled. Initial standalone compilation failed during shaded annotation-processor discovery; original failure remains, and the successful second attempt uses the project's explicit -proc:none policy.

The exact NF248 full sixteen-pack client reaches 1092 declarations/1091 unique IDs and settled native/module/workspace counters without the old large-OBJ decode rejection. Its first official native HEAD/RETURN pair is synchronous on the render thread with nesting one. This establishes registration/settlement, not geometry or boarding. Startup observation fails because only two of four GPU samples are available; a later 13-sample settlement window succeeds without replacing that gap. Window screenshot capture previously timed out twice. A real F2 export now shows platform/world/player and confirms single-key input delivery, but no train is visible; no vehicle visual/interaction pass follows. Three API F3+T attempts produce no new native epoch or full ResourceManager log. Successful actual reloads remain zero; a manual qualification is pending.

Preserved two failed route attempts. Attempt 01 has 287 samples over 1432.8089 seconds, 19 unchanged-snapshot failures and one unavailable GPU query out of 23. Attempt 02 has 56 samples over 349.2593 seconds, with all six GPU/NMT requests available but a 20.8425925-second gap beyond the frozen 20-second limit. Both are interrupted, not two-hour passes. Exported and verified partial JFR/NMT before interrupting each observer; the game remains alive. First JFR export supplied an absolute diagnostic filename containing a space: jcmd returned zero with an argument error, but jfr summary failed and prevented any stop. That failure and successful relative-filename export remain. Partial recordings end before final observer samples and are not complete route/performance evidence.

Repaired observation by skipping missed deadlines, querying GPU wildcard instances for the actual PID while preserving counter names/raw errors, and moving bounded auxiliary queries to one owned background worker. Request/start/completion events, actual timestamps/results and the full registry persist separately. Main sampling is nonblocking; 45-second shutdown does not extend the frozen window. Missing/failed/pending observations or unconfirmed worker exit prevent acceptance. Interrupted submission/accounting reconciles by request identity. A real thread-start-then-KeyboardInterrupt regression preserves the worker reference and queued/running ownership until actual exit; no unobserved stop is fabricated. Independent read-only core and observer reviews found no new critical issue. A fresh two-hour run has not started while manual reload qualification is pending.

Both exact 0.4.6 wrong-binary clients have real exit code 1, fatal MixinInitialisationError with the original fingerprint cause and no Loaded vehicles registration. All 12462 MTR entries preserve their bytes; only copied ZIP comments change. NF248's first launcher lacked minecraft_launcher_lib and both 30-second launcher exit windows timed out; those records remain indeterminate, while the fresh retry retained a Windows process handle and measured actual Java exit 1. No source SDK marker/options/MTR or ordinary world/pack was modified.

Rebuilt both release bundles sequentially with -x test because already-tested product sources are unchanged. JAR hashes remain dd47f6ae4daa4139b9ada9196d757db634a79ebdd7fa5f06083719d764285997 (NF248) and fbcb608fd5b2452f650c656bc930934ac4e4880addae4d24846faa5df5d9f63e (NF265). Each bundle's seven files, five navigation links and 44 manifest inputs match current bytes, with probes excluded. Removed a source-only coverage link from bundled navigation. Final evidence SHA indexing and staged Git-blob verification accompany this commit, including negative observations. Remaining gates are actual vehicle geometry/displays/doors/floors/boarding, twenty real complete reloads and their ordering, a qualified two-hour route, NF265 full-pack/world interaction, and controlled full-client comparisons. The 0.3.0 baseline is only a candidate: strict legacy identity, neutral native/frame observation, equal runtime/config/world controls and full A/B/A/A/instrumentation execution still need engineering. Historical source trials remain inconclusive and do not establish whole-client gains. This stage does not complete the active goal. Commit author/committer is A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-15T06:57:04.6140205+08:00 (UTC+08:00)

Continued the complete repair/verification goal only for official MTR 4.1.0-beta.2; v6 remains paused. Revalidated the current clean tree and live isolated NF248 JVM (34668). The previous turn was a coverage audit that exposed concrete diagnostic/snapshot-I/O and comparison-tool gaps; this stage executes the next available verification work.

Added five test-only forwarding-filesystem cases that fault actual snapshot output write/close, restoration read and deletion through java.nio Files. Failed output cannot publish an empty successful cache entry; a corrected same-path retry succeeds. Original I/O causes and suppressed cleanup failures survive. Used read scopes, workspace reservations and waiters settle; deletion failure explicitly retains the file. Both full official Java suites pass 66 tests each, with exact JUnit XML/logs and SHA evidence under engineering-047/snapshot-io. Product sources and the two tested 0.4.6 JAR bytes are unchanged.

Built an independent actual-Windows file-lock audit against each unchanged packaged reader. A separate PowerShell FileStream permits read/write but excludes delete sharing. The real filesystem deletion fails, the reader reports failure and memory ownership settles, and the real helper handle exits normally before explicit fixture cleanup. Both audits pass, preserving source/class/JAR hashes, commands, raw errors and result JSON. Test-owned cleanup does not establish automatic stale-file recovery, actual disk-full or abrupt JVM-exit handling. Headless injection and actual Windows locking have separate evidence scopes.

Applied the computer-use skill to the current returned Minecraft window. Accessibility selection succeeds; two screenshot captures, including one freshly selected/activated recovery, fail with the exact window-capture timeout. No keyboard/mouse input or visual/reload acceptance is invented; stopped that UI path as required. Preserved its assessment. Genuine F3+T acceptance remains 0/20.

Started route attempt 03 only after current live unpaused/world/native settlement was revalidated. A fresh unlimited-history route03 JFR and repaired bounded background observer retain the original 7200-second/three-window/20-second policy. The observer process (50196) is confirmed live; start samples/auxiliary requests/process identity and source/policy bytes are checkpointed under engineering-047/route-attempt-03-start. No reload input is sent during this window. It is running, not a completed route or independent performance pass. Mutable live outputs remain outside this evidence commit. Separate agents are implementing strict baseline/control identity, the independent native observer and full-client comparison engineering; those uncommitted sources are excluded here.

Updated the official coverage audit and new progress record without replacing any historical exact-artifact report. Remaining scene/reload/long-session/NF265/native-diagnostic/full-client-calibration gates keep the overall goal active. Commit author and committer: A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-15T07:04:41.697979+08:00 (UTC+08:00)

Implemented explicit immutable 0.3.0 identity adaptation only for the two audited official MTR 4.1.0-beta.2 loader targets. The path-free legacy catalogue pins original JAR and original adjacent build-manifest hashes. The adapter additionally interprets actual NeoForge TOML mod/dependency identities and Mixin Java compatibility, rejects modern embedded identity in legacy mode, and requires explicit --legacy-baseline selection. Legacy product probes, smoke/fault acceptance and binary-negative controls are prohibited. Historical artifacts retain unsupported modern module telemetry capability; current artifacts are unassessed rather than claiming actual measurements.

Added opt-in schema-2 performance preparation with a separate declared controls JSON. It freezes actual JDK release/bin/lib/conf files, modules and native JVM; complete copied assets/libraries/versions/config/defaultconfigs inventories including directory presence and added/removed files; settings, ordered packs, original native catalogue bytes, the complete selected world snapshot, profile/resolution and launcher implementation/generated command. Initial/maximum heap and virtual-thread scheduler settings are explicit, absent scheduler settings retain the JDK default, and extra JVM options remain list entries. JVM option injection variables and CLASSPATH must be unset or empty and are rechecked. Control/launcher overrides, flags files, response files and external boot/module classpath injection are rejected. Preparation source hashes, copied identity manifests and declared scene/machine/warm-up JSON bytes remain verifiable; declarations do not establish executed workload qualification.

Exposed verify_prepared_inputs, verify_performance_controls, comparison_controls and controls_sha256 for the separate full-client protocol. Comparable controls exclude absolute instance/JDK roots and the selected companion treatment filename/version/hash, while retaining runtime/config/world/options/pack order and the same neutral observer JAR identity. Exactly one strict independent native/frame observer is required for performance mode; unavailable module/read-permit/workspace measurements are not represented as zero. Ordinary historical modern-plan launch compatibility and default 512 MiB initial heap remain supported. launch returns its actual Popen child; a failure after spawning preserves ownership, requests bounded terminate/wait then kill/wait as necessary, records the actual PID/exit or unconfirmed cleanup and rethrows the original failure.

Validation: 39 launcher/legacy/control tests pass. Tiny filesystem fixtures exercise real public launcher command generation and changed/added/removed inputs, runtime libraries/modules/native JVM/config, settings/world/packs, declared JSON, environment and generated-command mutation; only harmless Python child exit/timeout/failed-publication cleanup tests create actual processes. The original two 0.3.0 JARs and manifests have identical before/after SHA-256 values. All five captured launcher/test/catalogue/matrix sources remain byte-identical during the final run. Preserved the preceding 37-test run and matching source snapshots as intermediate evidence, plus final raw logs, source snapshots and byte inventory under evidence/engineering-047/launcher/. No client was started by this work, no existing instance/SDK/world was changed, and no v6 verification was performed. Exact full-client qualification and controlled A/B/A/A/instrumentation execution remain pending; neutral observer final binary hashes are owned by its separate timestamp/reproducibility audit. Author and committer are A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-15T07:11:11.7529810+08:00 (UTC+08:00)

Added independent native-only observer 1.0.0 for official MTR 4.1.0-beta.2 on the exact NeoForge 21.1.248/21.1.265 targets. Its separate source set uses native dependencies without product or old-probe output. Required native ABI metadata/fingerprint guards, capability declarations and its own artifact version allow the same original JAR bytes to observe legacy 0.3.0 and current 0.4.6 companions on one loader. Unsupported module/read-permit/text-workspace measurements are omitted, not reported as zero.

Observations include actual ProcessHandle identity, world/pause/game time, distinct and declaration registration counts, atomic native parse pending state, paired native HEAD/RETURN events and existing active-vehicle cache entries. Reads do not await parsing, request a native client instance, create caches, compute positions or bake models. Exceptional reload exits stay unpaired; caught inner failures cannot steal an outer RETURN. Actual frame intervals and server-tick event spans use the agreed independent JFR schemas without starting a recording. Snapshot completion time follows all reads and preserves the capture start, preventing a pending-to-settled transition during capture from being attributed to the earlier start time. Native epoch timestamps retain their hook entry time.

Both official targets pass 14 independent JUnit/ABI/JFR checks and archive verification. Each final JAR contains 20 independent classes and all 21 build-manifest inputs match reviewed bytes. Independent PowerShell audit checks exact native metadata/capabilities, class references and retained reports. Standalone JFRs each contain one manually emitted frame and tick event and export normally; they establish schema readability only. Forced task reruns under the quoted product modVersion=0.3.0 property reproduce the 0.4.6-property artifact bytes exactly: NF248 SHA-256 9c63841b48853eda714b31db6ac8367f5f204708a2006d69c0768ced351deaea; NF265 SHA-256 28eb3e453cfa463cb5b8c8addf990bdb2bfc4551f492771fc759192efe05421a.

Preserved the initial intermediate build, the 13-test pre-completion-timestamp stage with original source snapshot, and the first unquoted-property rerun that failed existing version validation before any build. Successful retries use explicit PowerShell string arguments. Raw commands, logs, manifests, JARs, JUnit, JFR/JSON and hashes are retained under evidence/engineering-047/neutral-observer/. Actual Mixin/client application, current-pack baseline qualification, real reload/frame coverage, full comparisons and observer-off calibration remain separate gates. Plain/profile runs sharing the observer only measure additional JFR/GC instrumentation, not the observer's own cost. This stage did not launch or change a game, alter product Java/old probes or verify v6. The existing route observation remains separate. Commit identity is A-BenLi06 <ben_li06@outlook.com>.

Preserved literal trailing spaces produced by the JDK JSON exporter using a local Git whitespace attribute scoped only to raw frame-events.json captures. Source/configuration/documentation checks remain enabled; raw indexed evidence bytes are not rewritten.

## 2026-11-15T07:18:43.0319557+08:00 (UTC+08:00)

Implemented the official MTR 4.1.0-beta.2 whole-client experiment qualification, plan, run and independent analysis tools with a frozen policy and separate protocol documentation. The default design is six counterbalanced A/A and A/B pairs in each plain/profile stratum, totaling 48 fresh independent JVM trials. Four prerequisite qualification groups bind the exact companion artifact, complete launcher comparison controls, same neutral observer bytes, target, policy and role/mode; no historical baseline qualification, substitute artifact or source microbenchmark can satisfy a missing group. Every attempt is preserved before validation, and templates are copied into separate never-reused instances.

Native loading uses the first externally captured settled snapshot following actual native RETURN, with actual process creation, native snapshot time, polling interval and capture delay preserved. World/camera/route readiness remains separate. Warm-up and steady observation require fresh advancing independent native/heap/OS samples; actual JVM survival through the declared measurement endpoint is checked before cleanup. Logs require this instance's ModLauncher startup header and append-only prefix byte/SHA witnesses verified against the final raw log. Native MTR errors, Invalid model, decode/parse/OOM/Mixin startup failures and FATAL require attribution and block qualification; other ERROR messages remain visible for contextual review.

Profile success, failure and interruption all verify exported full or partial JFR before process termination. Failed export preserves the exact owned live process/handle/PID and stops further trials. Separate export attempts retain raw recordings and helper receipts; a zero helper exit without readable data cannot pass. Independent analysis recomputes raw metrics, checks complete JFR/frame coverage and GC identities/boundaries, preserves the complete scheduled failure denominator, and requires predeclared A/A and added JFR/GC instrumentation equivalence. Plain profile-only metrics remain unavailable. Neutral observer allocation and registry/cache traversal overhead still needs probe-off calibration: even passing instrumented comparisons remain overall inconclusive with uninstrumented performance_accepted=false.

Validation: final 42 synthetic policy/evidence/orchestration/export-helper/log-prefix/measurement-end tests pass, with all seven source fingerprints identical before and after execution. The previous 41-test stage remains archived. A real read-only planning retry exits 2 and preserves its strict rejection of historical ordinary schema-1 client plans. Its first attempt failed on Windows powercfg text decoded by the Python locale; the original failure remains, and the repair reads the ASCII GUID from raw bytes and uses an explicit UTF-8 transport for PowerShell JSON. Read-only classification of the archived official log retains one unreviewed native transparent.png Invalid model and one separate authlib ERROR; no harmlessness is inferred.

Evidence/readiness and SHA index are under evidence/engineering-047/client-experiment/. The original 0.3.0 baseline bytes and both final neutral observer JAR hashes are verified, while all four current pack/world/JVM qualification groups and all 48 actual trials remain missing. Protocol links resolve. This task launches no JVM/game, changes no existing game instance and performs no v6 verification. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T13:39:28.9269803+08:00 (UTC+08:00)

Resumed the complete official-beta.2 Memory Saver repair/verification goal with v6 still paused. Added a diagnostic-only process owner for fresh prepared clients: retain the actual Popen child and real exit code, persist distinct native snapshots through shared-delete reads, and accept explicit live JFR export requests with independently executed summary checks. It never terminates a game or promotes this collection to performance/gameplay acceptance. Existing launch verification continues to bind runtime and package fingerprints. Python compilation and CLI help pass. The prior uncommitted integration and route evidence are being independently reviewed and remain separate. Author and committer: A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T13:47:37.0359188+08:00 (UTC+08:00)

Finished the interrupted official-beta.2 whole-client experiment integration: raw start/finish receipts bind the exact capture/instance directory, scheduled role/mode, original process creation, launch, measurement and cleanup. Qualified JVM identities are frozen separately and cannot become performance replicates through copied evidence or timezone reformatting. Sealed JFR input/output fingerprints now accompany helper receipts; independent audit reparses the actual unchanged binary. Missing GC durations or full-GC matching pauses remain unavailable and fail qualification rather than becoming zeros.

Reproduced a further analysis defect before repairing it: forty-eight distinct JVM identities with overlapping wall-clock windows could still receive instrumented_performance_accepted=true. Independent analysis now requires non-overlapping actual windows in scheduled order, bounded by their raw trial and experiment receipts. Exact raw inventory comparison also rejects omitted, added or duplicated captures and failed export attempts. Qualification freezes source identities before collection and rechecks source, prepared inputs and host after collection, preserving raw observations but refusing a qualification if capture-time code changes. Experiment native JSON reads now use the Windows snapshot helper, which is included in frozen source identity; the compatible native publisher correction is owned and verified separately by route recovery.

Final validation passes 55 synthetic policy, orchestration, lifecycle, raw-replay, GC/JFR, chronology, inventory and source-change controls. Actual JDK21 parsing independently matches the original exported frame event from both existing official standalone observer-schema recordings, and rejects both truncated binary copies. Original recordings and all nine final captured tool/config/document/runner sources are byte-stable across the run. Preserved intermediate and final commands, stdout/stderr, source snapshots, assessments and SHA indexes under evidence/engineering-048/experiment. Those existing tiny JFRs are not gameplay or current-observer runtime acceptance. No Minecraft client or performance trial was launched by this review. Four current qualification groups, 48 actual trials and observer-off calibration remain required; no whole-client performance claim is made, and v6 remains paused. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T13:53:51.814998+08:00 (UTC+08:00)

Added an opt-in independent native-model diagnostic with exact official MTR/Minecraft/Java/NeoForge fatal guards. It observes the one native invalid-model Logger.error callsite and unchanged fallback return, preserving raw arguments, actual Java stack, process identity and observation failures without cancelling or replacing native behavior. In the isolated NF248/0.4.6/sixteen-pack client, the captured single transparent.png Invalid model occurrence is traced to empty model/texture parameters from RailResource construction in CustomResourceLoader.reload, followed by the original BlockbenchModelLoader return. The captured prefix binds exact launch/plan/JAR/log/native-process identities; it is not completed client or performance acceptance.

Preserved both diagnostic artifacts: the originally launched RETURN build and the final TAIL refinement. Reconstructed the original source and independently recompiled all four classes against actual runtime dependencies; each class is byte-identical to the launched JAR. Three ABI/guard/read-only JUnit checks and six fail-closed trace-analysis controls pass. All twelve saved fixture rails remain hash-identical to preparation, use TRAIN/default, and the captured configuration selects default 3D rendering; direction-suffixed default styles are absent in these files. Active rendering and native fallback overhead remain separate. Prior untraced logs are not retroactively attributed.

Evidence, source variants, build/JUnit/test logs, raw startup prefix, analysis and saved-rail audit are under evidence/engineering-048/native-invalid-model. Static inventory feasibility review counts 1,560 distinct raw references (974 OBJ, 586 Blockbench); full corpus geometry/display/interaction comparison is still pending. No product, neutral-observer binary, original resource pack, server or world was modified by this diagnostic work. Commit author/committer is A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T13:57:16.645865+08:00 (UTC+08:00)

Recovered the failed official NF248 route attempt 03 without changing its original instance. Windows Application Error event 66377 and WER identify the exact Java PID 34668, executable and process creation FILETIME; exception 0x675 equals the observer's actual exit code 1653. The faulting module is textinputframework.dll. This confirms the native crash location, not its trigger or whether a Memory Saver defect contributed. Replayed the unchanged frozen RouteWindows algorithm against all raw samples: 542 process-alive observations, 537 eligible, 43/43 GPU and NMT results, first 2400-second window passed, later windows failed. The full two-hour route remains failed.

Preserved all thirteen residual JFR chunks byte-for-byte. Twelve complete chunks are independently readable and assemble through 2026-11-15T07:20:11.811716+08:00, about 32 minutes 36 seconds inside this route. The final chunk remains in locked-stream state; no header or payload was repaired. The last seven minutes of the otherwise passing first sampled window lack a readable JFR. Archived original route execution/observations, first-window review, raw runtime logs, Windows events/WER, source inputs, JDK summaries, commands, assessment and SHA inventory under engineering-048/route-recovery.

Corrected a real observation-tool publication defect. The preexisting shared-delete Python reader alone failed its actual Windows overwrite test twice. Native controls show MoveFileExW(REPLACE_EXISTING) rejects an open target even with FILE_SHARE_DELETE, while ReplaceFileW succeeds and the held reader returns the original complete payload. Both optional probes now share a probe-only AtomicSnapshot publisher using the existing JNA dependency: ReplaceFileW for existing Windows destinations, atomic rename for first publication and other operating systems, and unsuppressed native failures. The native observer is 1.0.1. The Python reader explicitly grants delete sharing and its exact source is now archived beside each observer execution. No companion product source or JAR was changed.

Validation: four real Windows sharing tests, 61 observer tests and eighteen Java/ABI/JFR tests per official target pass, including four actual publisher tests for exact text, an open shared-delete reader, denied publication and same-path retry, and missing destinations. Both new native-observer JARs/manifests and acceptance-probe JARs are preserved. The first NF248 command named a nonexistent manifest task and failed before building; its failure and corrected verifyNeutralProbe/probeJar runs remain separate. Fresh game application and complete reload/route/performance qualification of these new probe bytes remain pending. v6 stays paused. Author and committer use A-BenLi06 <ben_li06@outlook.com>.

Automatic approval review rejected removal of the two copied JUnit binary runtime directories, stating only "blocked by policy". They remain untracked and excluded from the evidence index and commit; no further removal was attempted.

## 2026-11-16T14:06:17.4945003+08:00 (UTC+08:00)

Sealed the first actual official NF248 native-observer runtime against unchanged Memory Saver 0.4.6. The fresh sixteen-pack 3072 MiB client emitted 603 distinct captured snapshots (601 unpaused/settled in-world), 1092 declarations and 1091 distinct IDs, DC01 native caches of 5/6 floors and ten doorways each, and no observer capture errors. Its complete readable 826-second JFR contains 33446 frame and 12607 server-tick events. Native Alt+F4 saved all dimensions and the owned child exited zero. The exact loaded observer 1.0.0 and early independent model-trace JAR retain their own identities; later observer repairs require new runtime evidence.

Both Windows state screenshots timed out. Native F2 exports succeeded, but both show the platform without a train. Slash/T/Escape input receipts were not followed by a visible/native screen change. No real reload, visual geometry, boarding, full two-hour route or performance result is inferred; the manual reload request remains unanswered. Actual diagnostic tracing accounts for this run's single Invalid model as the official empty default-rail constructor. Background engineering and a loading thread dump exclude benchmark interpretation.

The archive script's first assessment failed on an incorrectly contiguous expected log phrase; the original source and exact failure remain. Corrected the assertion to extract the released Loaded N vehicles count and independently match the native declaration count, then verified copied evidence, all source/installed pack hashes, process identity, JFR event schemas and normal-save log. Captured original reader/launcher bytes remain hash-exact despite later observer-source changes. Finalized prior uncommitted 047 delivery, integration and static-native evidence without rewriting their original bytes, and updated scope documents to replace stale route-running claims with the confirmed failed Windows-crash result. The controlled crash-snapshot residue finding is being investigated separately; no product change or v6 verification occurred. Author/committer: A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T14:08:27.245333+08:00 (UTC+08:00)

Extended the independent official native observer to1.0.2 with per-run unsupported-model diagnostics shared by both experiment treatments. Exact native Logger.error and final-return hooks record unchanged arguments/results, actual stack descriptors/BCIs, process/thread identity, active reload epoch and paired call IDs. A dedicated tracker retains failed/unmatched invocations, never assigns an outside-reload call to the last epoch, and exposes started/completed/in-flight/error totals in snapshots. Installation beside the standalone trace is rejected to prevent conflicting providers. Native logging, model/cache/parser state and product sources remain unchanged.

Added real Minecraft window_active and mouse_grabbed observations using javap-verified public query methods; these observe focus only. Retained1.0.1 atomic snapshot publication. Both exact official loader targets pass24 checks each (20 native-observer and4 shared publisher tests). All28 classes have no modern/historical product namespace or lazy-factory references; all25 build inputs per target match archived bytes. Forced rebuilds under product modVersion0.3.0 reproduce final1.0.2 JAR bytes exactly and repeat all24 checks. Final NF248 SHA1f5a3f9721bd7199cd952f4926afa8cf40996cf76fdc9484a9372f45d1664167; NF265 SHA6cc023b0024ad3884cae73d7fa7381328758a88a17ba3624d7c8e5abbd3917d6.

Preserved the preceding focus-free intermediate build, final artifacts/manifests/source snapshots/JUnit/raw logs, version-independence results and readable manual frame/tick JFR schema samples under evidence/engineering-048/neutral-diagnostics. The independent verifier initially expected only20 neutral tests, then corrected its total to include4 shared tests; no test was removed. Experimental consumer qualification, live1.0.2 application, full functional/reload/endurance and controlled performance acceptance remain separate; this source/build commit does not claim them complete. No v6 verification or product/world modification was performed. Commit author/committer is A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T14:09:51.8382670+08:00 (UTC+08:00)

Added explicit live native diagnostic attribution to official whole-client qualification. The frozen review identifies only the exact official generated default-rail path and pins the existing native bytecode, resource-consumer, saved-rail and actual traced-prefix proof files. It cannot classify future messages alone. New qualification requires the identical neutral observer's live diagnostic capability in both arms; review bytes/hash join each qualification identity and are copied into raw trial evidence. General launcher validation retains older observer compatibility but validates the new embedded schema/path and declared capability when present.

The consumer checks complete installation/event sequence, actual JVM identity, UTC and monotonic boundaries within paired native epochs, render thread, native invocation depth, raw empty model/texture arguments, native method descriptors, matching caller bytecode locations and actual fallback return. Final native counters must match completed calls with no pending work or observation errors. Exactly one reviewed default call per completed epoch must account for every corresponding raw native log line. Missing, extra, transplanted, malformed or unfinished trace entries fail closed. Classified native lines remain visible with call/epoch IDs, every other native error remains unreviewed, and missing final snapshots retain the original raw errors instead of clearing them. This attributes known upstream behavior; it does not claim visual harmlessness or zero performance cost.

Final project-venv validation passes 104 tests: seven multi-case native diagnostic controls, 57 experiment controls and 40 launcher controls. Both actual final neutral1.0.2 JAR/manifest/capability identities and the pinned review proofs validate; all thirteen final source/config/document/runner inputs are byte-stable. Preserved commands, logs, source snapshots and SHA indexes under evidence/engineering-048/diagnostic-consumer. The earlier system-Python invocation lacked minecraft_launcher_lib; the existing project virtual environment passes without installation or skipped tests. A preliminary ad-hoc validator incorrectly expected redundant diagnostic fields in the build manifest; corrected it to the actual embedded-metadata and declared-capability contract. No Minecraft client or performance trial is launched by these tests. Actual1.0.2 application/trace validation is a separate short diagnostic run, and current-candidate qualifications, full comparisons and observer-off calibration remain outstanding. V6 remains paused. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T14:11:39.016520+08:00 (UTC+08:00)

Characterized abrupt JVM termination against the exact unchanged official0.4.6 NF248/NF265 packaged readers. Each target runs five independent owned JVMs in a dedicated java.io.tmpdir: three normal reads/restarts and two Runtime.halt(74) exits. Before every halt the parent independently verifies the child PID, exact reader/admission JAR code sources and a real24576-byte UTF-16 snapshot. Halt bypasses caller finally and shutdown hook; four retained snapshots across the two targets have the same pre/post byte hashes. Normal reads release admission/workspace ownership, remove their own snapshot, and leave previous crash residues plus an other-owner sentinel unchanged. All ten packaged-child trials and original0.4.6 JARs are preserved. Audit observations pass; product crash-cleanup acceptance remains false.

A separate JDK-only feasibility control holds one CREATE_NEW/READ/WRITE/DELETE_ON_CLOSE FileChannel through70000-byte write, rewind and exact restoration. The parent independently verifies UTF-16 bytes with delete sharing; Runtime.halt(75) then bypasses shutdown hooks and Windows removes the snapshot on handle teardown. The initial control's ordinary Python read was denied delete sharing; that failure and actual owned-child cleanup remain separate from the successful fresh control. No product source was changed. A focused owned-channel product repair is proposed and approved for a subsequent candidate, with no broad temporary-file scavenging or claim to recover prior0.4.6 residues.

Read-only disk-full capability inspection finds VHD tooling installed but this process not elevated. No volume, partition, quota, system setting or shared temp directory was modified. Actual filesystem-full behavior remains untested; a future bounded disposable-volume test requires its own verified setup. Added reusable packaged abrupt-exit audit, exact source/class/command/exit/file receipts, feasibility sources/results, proposed channel lifetime and required test adaptations, assessment and SHA index under engineering-048/snapshot-abrupt. Product version/JARs remain0.4.6 here; v6 remains paused. Commit identity is A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T14:26:20+08:00（UTC+08:00）— 工程048：neutral observer 1.0.2 实时原生归因前缀

- 对已运行 PID 41800 的 official-nf248-neutral-048b 只读取证，独立 Win32_Process 前后身份收据核对实际启动时间 2026-11-16T06:10:21.0898600Z、JVM、命令行与 launch plan；不启动、关闭或操作运行世界。冻结完整 startup 日志前缀、3 条原生诊断事件、1 组完整资源 epoch，以及 06:22:09–11Z 的三次推进快照与全部重复读取。
- 已提交严格 consumer 对该前缀归因通过：唯一 Invalid model! 精确匹配官方空 model/texture 的默认 RailResource 构造，并返回原生 BlockbenchModelLoader。保留账户属性获取错误和原始错误全文；结果仅表示该已知原生日志归因，不表示全玩法或性能验收。
- 三个实际安装 mod 与 plan 一致；16 个资源包的源文件、安装文件与 plan SHA-256 一致；neutral observer 1.0.2 的28个类指纹、25个构建输入全部匹配。封存 consumer/构建来源、metadata、原始日志/快照、独立重放脚本、116个证据载荷 SHA-256。冻结 consumer 重放与原始结果完全一致，完整 startup-header/prefix witness 验证通过。
- 核对精确安装 patched-client JAR 字节码：F2 在早期截图分支返回；tick→handleKeybinds 受 screen/overlay 门控，但 ESC→pauseGame 不查 overlay。采样 window_active=true、mouse_grabbed=true、screen=null 只证明当时状态，不证明特定外部键事件送达，也不证明 overlay 是否存在。已将结论交主任务继续 UI 调查。
- 保留 capture-01 原始失败与脚本：采样脚本误要求每次读取都为新快照，末次正常重复1秒发布快照被误报；capture-02 按发布逻辑保留重复读，要求时间不回退及15秒内至少3个推进快照。未用重试或过滤掩盖实际观测错误。
- 证据：evidence/engineering-048/neutral-runtime-02-review/。MTR v6 继续暂停；最终退出封存和后续重载/玩法验证由主任务继续。


## 2026-11-16T14:37:50.285256+08:00 (UTC+08:00) — 工程 048：0.4.7 快照句柄所有权修复

修复 0.4.6 在 JVM 突然终止后留下 UTF-16 spill 文件的问题。Snapshot 现在以 CREATE_NEW/READ/WRITE/DELETE_ON_CLOSE 原子创建并持有单一 SeekableByteChannel，贯穿写入、完整工作区预算等待、回卷和恢复，最后只关闭一次所有者句柄。Windows 在进程句柄释放时删除文件；保持 8 KiB 固定缓冲、短读写/零进展循环中的退休检查、调用者流所有权、解码长度限制和释放顺序。支持时保留 POSIX 0600 创建权限；文件名碰撞仅重试，不触碰其他所有者；不支持删除所有权选项则保留真实失败，没有降级路径或旧临时文件清扫。

实际 channel 故障测试覆盖创建、读写、回卷、关闭、主/附加异常、7 字节奇数短传输、短暂零进展、持续零进展后的 generation retirement、实际奇数截断和碰撞保留。两个官方目标各 73 项测试全部通过。独立源码审查无阻断项。初次 full 日志缺少结构化 argv/起止/退出码，不事后重构；随后保存两套真实 --rerun-tasks 构建收据（显式 -PmodVersion=0.4.7），两次均 exit 0、73 tests、无失败/错误/跳过，JAR 与 manifest 精确复现。初次 targeted 日志早于持续零进展测试，明确保留为中间记录。

两个精确 0.4.7 JAR 各执行 5 个独立小 JVM（3 个正常/重启控制及写入中、完整预算等待中各 1 次 Runtime.halt(74)）。父进程在 halt 前独立核对实际 PID、reader/admission JAR 来源和真实 UTF-16 字节：写入中为 65,536/90,008 字节且 9,007 源字节未读；等待中为完整 90,008 字节，只有竞争工作区 share 持有 120,000 字节且 1 个请求等待。四次 halt 均跳过 caller finally 和 shutdown hook，OS 删除全部本次快照，其他所有者 sentinel 不变。同一新 harness 对精确 0.4.6 NF248 的两个阶段均复现残留，保留原始残留及哈希；该负控制的 audit pass 不表示产品清理通过。

四个真实 3 GiB 大文本 JVM（两个目标 × 默认/-XX:-CompactStrings）全部通过同一 102,035,449 字节 OBJ 的独立原文、字符数、结果哈希校验，另各 8 个 Unicode/畸形输入 forced-spill 控制等价于 native IOUtils；结束后 admission/workspace 与快照库存清零。实际 class-load 日志绑定精确候选 JAR。两目标对旧包均仅改变 SegmentedResourceText 与其 Snapshot 两类及 3 个只改变版本的 metadata；其余 56 个类字节相同。

证据封存在 evidence/engineering-048/snapshot-owned-channel/：原始/复现构建日志、JUnit XML、两个候选及 manifest、实际 abrupt/旧版控制/大文本源与 class、66 个最终源/构建输入冻结、机械复核 assessment 和 256 个载荷 SHA 索引。NF248 SHA-256 e8b5b40230d0f44c541c12b32c8a30d4c2ea056b8a972335ae10166496837a99；NF265 12162be2d0e75962e58d33dec6951e0a82b1455ef1466f9b94c3dce1c4d36a02。默认版本提升和发布文件由主任务后续处理。

本批不声称断电、真实磁盘满、游戏生命周期/重载、视觉正确性、两小时路线或整机性能通过；新候选仍需相应游戏验收。未启动或停止 Minecraft 客户端；MTR v6 继续暂停。作者与提交者均为 A-BenLi06 <ben_li06@outlook.com>。

## 2026-11-16T14:40:05.9823854+08:00 (UTC+08:00)

Independently audited both official Memory Saver 0.4.7 candidate JARs against the exact engineering-046 0.4.6 references. Each has 67 file members and 58 Java 21 classes; only SegmentedResourceText and its Snapshot class changed. The other 56 classes, including native guards, mixin hooks, cache/parse algorithms and workspace admission, are byte-identical. All 58 candidate class payloads also match across NeoForge 21.1.248 and 21.1.265. Three metadata members differ only by the version replacement. All 44 declared build inputs per target match their current files; the sole changed Java source is the owned-channel reader repair.

Pinned both reference and candidate hashes, captured all inspected JARs/manifests/source inputs, and verified 61 original files remain byte-stable before and after review. Fourteen in-memory negative controls reject added/missing members, class changes outside the reviewed scope, unrelated metadata edits and missing expected changes. An independent sealed-evidence verifier recomputed all 64 sealed files and both complete 67-member inventories. Final evidence includes 73 indexed payloads under evidence/engineering-048/candidate-artifact-review.

Bound the newly recorded build-replay commands with explicit -PmodVersion=0.4.7, actual process/time/exit receipts and exact reproduced candidate hashes. The captured gradle.properties still defaults to 0.4.6; the build obtains the effective version through the explicit project property. Recorded the actual manifest coverage boundary rather than claiming it includes every build-environment file. Initial logs lack complete invocation receipts and retain that limitation. No source/product/Gradle/client mutation was performed by this audit. Whole-client reload, gameplay, endurance and performance acceptance remain separate; v6 remains paused. Commit author and committer are A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T14:42:02.991919+08:00 (UTC+08:00) — 0.4.7 默认版本与验收边界

将 gradle.properties 默认版本提升到已完成源码修复和独立产物核对的 0.4.7；更新 README、运行契约、支持与覆盖说明，明确单一 CREATE_NEW/READ/WRITE/DELETE_ON_CLOSE 通道覆盖写入、预算等待及回卷恢复。记录两目标各 73 tests、四次实际 abrupt 清理与四组 3 GiB 源输入校验，保留 0.4.6 packaged 和历史性能证据的原版本身份。0.4.7 新 packaged fault、全包、玩法、20重载、两小时线路和性能对照继续执行，v6 暂停。

旧诊断客户端 PID41800 的 neutral1.0.2 在实际 F3+t 后完成 epoch2，JFR导出与summary成功，06:37:59Z正常保存退出0。输入前快照早于调用约17秒，不能计入15秒门槛下的20连次。输入法切英解决按键问题，关闭前恢复单次Shift切换；复制世界内检查站台/停车线后恢复角色原始位置。三张画面均未见列车，不扩展渲染/交互结论。此前人工F3+T请求已不需要。最终原始运行记录由独立归档任务封存。旧0.4.6产物不覆盖。文档与版本修改用 git diff --check 核对；产品源码和73项测试结果已在8bb8582封存，本批未改变实现。


## 2026-11-16T14:43:35+08:00（UTC+08:00）— 工程048：连续原生重载前置证据记录器

- 新增 tools/reload_before_recorder.py，只读取已启动真实 Windows JVM；绑定实际 PID/创建时间/命令行/进程句柄、frozen plan/launch 与 neutral1.0.2 metadata，冻结消费者源码。持续保留原始快照、回调事件、完整日志前缀/偏移/SHA，使用不可变内容哈希 blob 避免重复副本。
- 保持15秒原门槛。满足实际在世界、screen=null、未暂停、原生工作settled、事件流稳定和严格原生诊断归因时才发布 canonical before。独立 capture_started/completed 与 payload-close/receipt-close 时间均在真实读取或写入flush/fsync/close完成后采样，SHA链记录发布过程。工具不发按键、不启动或停止游戏。
- confirm先保留实际外部输入receipt，再唯一选择输入前最近完整发布，复用既有 confirm_reload_input API。stale/failed尝试不会删去；完整消费者必须用 input_events 交叉核对每个attempt，缺失/中断/锁冲突显式失败。真实读/写/身份错误记录后停止，正常重载中或菜单状态留为ineligible。
- 26个新增合成/失败路径测试通过；4个既有 Windows ReplaceFileW/共享句柄实测通过。真实 PID41800 在06:37:59Z已正常退出，本记录器06:39Z启动读前返回OpenProcess WinError87，原始失败与journal完整保留，没有发布before，也未声称实跑成功。
- 证据：evidence/engineering-048/reload-before-recorder/。此提交是录制器；neutral连续20次最终原生适配器与fresh0.4.7客户端完整验证继续进行，不将module-only旧校验器当作已支持neutral全链。


## 2026-11-16T19:13:49.375148+08:00 (UTC+08:00) — packaged 0.4.7 evidence log decoding

Started the existing official-nf248 owned-channel packaged fault client as PID 51108. The actual JVM completed all 24 lifecycle and 18 resource checks, balanced workspace ownership and exited normally with code zero. The post-exit evidence runner then failed by decoding native launch.stdout.log as UTF-8; its original failed receipt and verbatim logs remain unchanged. The runner now matches required ASCII binary-rejection markers directly against raw log bytes, without choosing a locale, losing bytes or rewriting console evidence. Preserved the original prepared runner and a separate fixed source snapshot. Product classes and launcher/observer sources are unchanged. Their six recorded source fingerprints match the current files. Final independent assessment and JFR checks remain pending; later target runs use the repaired evidence consumer.

## 2026-11-16T19:16:15.3387519+08:00 (UTC+08:00) — Completed prior neutral observer diagnostic archive

Sealed the stopped PID 41800 official NeoForge 21.1.248 / Memory Saver 0.4.6 / neutral observer 1.0.2 run without modifying any original input. Bound actual process creation, frozen launch plan, full logs, native epoch/diagnostic streams, all sixteen source/installed pack hashes and all three installed mods. Retained 1,199 distinct advancing native snapshots (1,148 unpaused settled in-world), registrations 1,092 declarations / 1,091 distinct IDs, DC01 5/6 floors and 10 doorways each, normal world save and actual exit code 0. Both JFRs retain exact hashes and pass JDK summary; the final recording contains 67,062 frame and 24,106 tick events. Each native Invalid model line is paired with its exact official empty default-rail call and fallback return; the account-property error remains preserved for contextual review.

The initial prepared archive script incorrectly treated the schema-1 prefix SHA index as a flat map. Preserved its failed sealed-01 output and exact source, then corrected only the archive helper to require files[path] SHA and byte count. The fresh sealed-02 succeeds. Independent read-only verification recomputes all 116 sealed and 54 prefix payloads, replays the frozen strict diagnostic consumer exactly, and recomputes snapshot/JFR counts and exit/input boundaries. All originals hashed during sealing remain byte-identical afterward.

Both F3+T attempts remain preserved. The IME-active input has no new native epoch; the later input completes epoch 2 but its before snapshot is 17.005899 seconds old against the unchanged 15-second gate. Strict accepted reloads remain 0/20. Independently reinspected all three F2 images: platform/empty-track views cannot establish train rendering, doors, displays, floors or boarding. This earlier 0.4.6 diagnostic run supplies no 0.4.7 runtime, controlled performance or two-hour route acceptance. Product code, game/world state, source packs/mods and v6 status are unchanged. Evidence and reproduction guide are under evidence/engineering-048/neutral-runtime-02-final. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T19:21:08.958951+08:00 (UTC+08:00) — Official 0.4.7 packaged matrix

Ran four fresh ordinary packaged JVMs sequentially at 3072 MiB with the exact owned-channel candidates and no user world/authored packs: NF248 faults PID51108 and NF265 faults PID27604 each passed 24 lifecycle and 18 actual-resource checks and exited normally with code0; same-version ZIP-comment mismatch controls PID57720/PID53920 both failed through the fatal fingerprint guard with code1 before vehicle registration and without a probe. Both normally closed JFRs pass actual jfr summary (one readable47/39-second chunk each). Independent final installed mod/source fingerprints match every plan, and byte comparison limits each mismatch to its ZIP comment.

Preserved the first NF248 runner post-exit UnicodeDecodeError and original failed receipt, then independently recovered only the completed native checks/ownership/JFR result using raw bytes. A separate read-only assessor binds all four actual process owners, creation times, launch/exit fingerprints, source/probe/artifact identities, fault outcomes and settled workspace; twelve copied-actual-receipt controls reject altered ownership, hashes, timelines, workspace, JFR and negative-control evidence. Original receipts/logs are never rewritten. Sealed artifact/probe/source/runtime files and SHA inventories under engineering-048/packaged-owned-channel. Updated official coverage, acceptance and support with exact0.4.7 packaged passes while retaining full-pack, twenty reloads, two-hour route and performance pending; v6 remains paused. No product classes or user game data changed. Root task will separately execute the full-pack client and final delivery audit.


## 2026-11-16T19:23:26.798097+08:00 (UTC+08:00) — Engineering 049: complete neutral reload consumer

Adapted the existing read-only packaged client consumer to the hash-pinned installed official native observer 1.0.2. Output paths come from its actual JAR metadata; independent native snapshots retain unavailable module fields as unavailable, while exact PID/creation identity, native counts, settlement, heap and observed train progress remain checked. Startup and route modes use the same strict live default-rail diagnostic attribution. No product classes, game input or world changes are performed.

Full reload mode now requires --reload-recorder and verifies the complete immutable input-attempt ledger, original submissions, published before payloads and raw log-prefix hashes. It requires each confirmed external F3+T to match a distinct ResourceManager section and immediately following native epoch, its own post-RETURN snapshot capture in an unpaused game before the next input, and complete native diagnostic call/return evidence. Failed/rejected/interrupted attempts stay visible and reject the complete chain. Existing module-only completion checks remain in their original observer path; no companion work log is invented for the neutral baseline. All consumed helper sources and native streams are preserved and fingerprinted.

Engineering validation passes the five native contract/negative-control and startup integration tests plus the new coordinated ledger/result tamper control. The first complete 93-test run retains one failure in the pre-existing real-time blocked-auxiliary sampling test while the fresh game was loading; that unchanged test independently passes its targeted repeat with 30 real sample slots. The earlier isolated 87-test adapter regression also passed. First-run failure and repeat evidence remain separate under evidence/engineering-049/neutral-reload-consumer*; generated twenty-epoch controls are explicitly synthetic and award no actual reload/gameplay acceptance. The current fresh 0.4.7 client continues under the root task; v6 remains paused.


## 2026-11-16T19:30:26.613338+08:00 (UTC+08:00) — Self-contained official0.4.7 delivery

Repaired candidate delivery documentation: the small install ZIP no longer copies the repository support document whose engineering links require files outside the bundle. A reusable support template derives target, effective version, dependencies and hashes from configured/current inputs and links only installed documents. Runtime assertions use a version/target/JAR-and-assessment-hash-bound record; counts and scope come from the actual accepted packaged cases. Unknown future versions explicitly emit unavailable rather than inheriting0.4.7 evidence. Added a scoped VALIDATION.json retaining exact cases and the original NF248 post-exit evidence-runner limitation.

After root confirmed native full-pack settlement, sequentially ran both official releaseBundle builds with -x test. Both actual Gradle commands exit0 and verifyRelease passes; JARs remain byte-identical to the previously tested73-check and packaged candidates. Current manifests validate44 declared inputs each. Each ZIP has eight exact-source members, valid CRCs and eight working local links, with no probe and a development-candidate label. Both old0.4.6 ZIPs exactly match the later engineering-047 sealed deliveries; an initial ad-hoc check used engineering-046 pre-repackage container hashes and was rejected without changing files. Copied current binaries/manifests/templates/build inputs/raw commands/logs and independent audits under engineering-049/release. No game client launch, product class change, external publication or expanded gameplay/endurance/performance claim occurs in this delivery work.

## 2026-11-16T23:31:52.3714354+08:00 (UTC+08:00) — Official NF248 performance preparation

Preserved the four completed, never-launched schema-2 performance templates and their actual preparation commands, logs, original plans/controls, source snapshots and exact baseline0.3.0/candidate0.4.7/neutral1.0.3 artifacts. Independent read-only audit recomputes all four templates' complete pack/library/config/world/control identities through the existing strict descriptor verifier, reproduces their saved descriptors exactly and verifies that the original source world, settings, local profile and marker remain unchanged. The preparation policy retains six pairs per A/A or A/B and plain/profile stratum:48 scheduled fresh JVMs after four separate current qualifications. Exact same neutral observer SHA1a4e69a81e8baaeaf30e76b7647a371a39411ab7687934da83742c0fdce8487d appears in all four groups; the separate probe rebuild reproduces it.

Re-read actual hardware, Windows and active power identity; these match the original context. Original background-process counts remain timestamped historical observations and cannot certify current or identical future load. Kept the initial CIM power-friendly-name failure and separate powercfg recovery. Added executable qualification/plan/run/analyze instructions derived from frozen descriptors, explicit scenario route/movement requirements and an independent small-file seal verifying scenario/policy/builder, all three artifact manifests and native diagnostic proofs. Sealed74 payloads under evidence/engineering-049/performance-preparation; original preparation and new audit/seal complete without launching any game or mutating a template/world.

This establishes preparation integrity only. Actual four qualifications, frozen48-trial execution/analysis, observer-off calibration and separate full-pack/reload/gameplay/endurance acceptance remain pending; NF265 requires its own experiment and v6 stays paused. No product source or JAR changed. Author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T23:33:29.1972912+08:00 (UTC+08:00) — Reviewed neutral consumer contract

Replaced the Python consumer/recorder's fixed observer-version check with a reviewed configuration permitting diagnostic observers 1.0.2 and 1.0.3. Actual installed metadata and required native diagnostic capabilities remain checked; unknown versions, changed schemas and missing/non-boolean capabilities fail. Both consumers freeze the configuration with their source evidence. The recorder rejects changed review inputs before reading a snapshot. Native Windows reads keep sharing and preserve genuine failures without retries. No companion product source, game input, time criterion or original game data was changed.

Preserved focused engineering runs under evidence/engineering-049/consumer-contract. First run: 100 tests, 97 pass, three failures in existing real-time auxiliary fixtures during concurrent build/stress. Targeted unchanged repeat: two pass, shutdown test still fails. Their original temporary summaries were removed by existing unittest cleanup; exact failure attribution remains unavailable. A single diagnostic execution of the same shutdown test copies the completed output after observation returns and passes: 16 valid samples over 0.3026212 seconds, all three route windows covered, exactly one auxiliary completion at 0.3361170 seconds marked post-window, and normal worker exit. The snapshot version/capability controls and recorder configuration-change rejection pass. No test assertion, fixture timing threshold or production scheduling was relaxed, and no single all-green full-suite execution is claimed. Sealed all 46 evidence payloads and verified original logs, commands/exits and unchanged source hashes. These engineering checks award no actual client/reload/gameplay/endurance/performance pass. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T23:34:00.840362+08:00 (UTC+08:00) — Neutral observer 1.0.3 snapshot publication

Completed the probe-only repair for the actual Windows snapshot race. ReplaceFileW preserved held readers but allowed missing-path/sharing failures for concurrent new opens. AtomicSnapshot now holds a DELETE source handle and performs one FileRenameInfoEx replacement with POSIX semantics. Actual source/destination sharing and close failures remain visible, with prior exceptions preserved; no retry or fallback hides observation failures. The helper remains excluded from Memory Saver product JARs. Observer metadata advances independently to 1.0.3; the Python consumer review is a separate commit.

Fresh actual --rerun-tasks neutralProbeJar/verifyNeutralProbe builds for official NF248 and NF265 exit zero with 27 tests each, no failures/errors/skips, actual argv/PID/JDK/time/exit/log receipts, JUnit XML and readable JFRs. Seven file-publication cases include restrictive handles, retained old readers, Unicode and missing parents. Each 1,000-publication native Java stress run has four concurrent readers: NF248 records 768,317 complete reads and NF265 1,293,774, both without errors. A separate fresh Win32/Python run records 1,500 publications and 79,954 complete reads without errors. Earlier ReplaceFileW failures, original sources and the first incorrect restrictive-reader test assumption are preserved. The final test requires the real sharing failure and later independent success after handle close; implementation semantics were not relaxed. Long stress duration is not a performance measurement; NF265 thread evidence shows the writer in native file truncation, not a Java deadlock.

Both 1.0.3 artifacts retain 25 of 28 class payloads unchanged from their exact 1.0.2 references. AtomicSnapshot and WindowsApi implement the API repair; Windows changes only two source-line bytes, with identical member/instruction disassembly. Three metadata members change only the observer version. An initial assessor incorrectly expected only two changed class files and stops; its source/failed receipt remains separate from the corrected complete comparison. Both targets' 25 declared build inputs match frozen sources; six original captured sources and 113 recorded product inputs/JARs remain byte-identical. NF248 JAR SHA-256 is 1a4e69a81e8baaeaf30e76b7647a371a39411ab7687934da83742c0fdce8487d; NF265 is e06ce6c06c99aa135d69e4e448ac73878420e99f2bd4ac7b14e8b686031a8599. All 422 evidence payloads independently recompute against the explicit SHA/size index under evidence/engineering-049/publisher-race.

This batch starts no Minecraft client and supplies engineering acceptance only. Fresh installed-observer/reload/gameplay/endurance/performance qualification remains with the root task. Product 0.4.7 binaries and v6 status are unchanged. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T23:36:02.7060349+08:00 (UTC+08:00) — Complete historical official 0.4.7 startup seal

Completed the existing untracked engineering-049/full-load-startup checkpoint's missing verification result and SHA inventory. Ran its independent sealed-only verifier twice with actual command/time/raw-stream/exit-zero receipts under full-load-startup-seal/run-01. The first run verifies the frozen native prefix, process identity, 60-sample/60.727157-second startup window, exact 44 companion/25 observer build inputs, artifact bindings, strict diagnostic replay and selected image. Indexed all 252 payloads including that first result, then independently checked the complete index with the second verifier output kept outside the indexed tree to avoid self-reference. All 251 pre-existing payloads remain byte-identical; fourteen separate execution/receipt/source/document payloads also have a SHA inventory. Explicitly preserve six historical JAR copies despite the repository's generic JAR ignore rule.

Scope remains historical PID58468, official NeoForge21.1.248, Memory Saver0.4.7 and neutral observer1.0.2 initial startup minute and photographed selected DC01 side view. Original failed assessments, current-source binding rejection, actual later reader sharing error and whole-collector-not-error-free result remain visible. No current instance input is read, no game is launched or controlled and no final-exit/reload/gameplay/endurance/performance acceptance is added. This closes the documentary seal only. Author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T23:41:55.3027235+08:00 (UTC+08:00) — Retrospective unfinished 049b run

Preserved the original unfinished official NF248 / Memory Saver 0.4.7 / neutral observer 1.0.3 diagnostic run as a separate retrospective observation. Copied the complete collector directory, all 2,596 retained native snapshot records, logs/streams, original plan/launch/marker/settings/profile context, GC log and zero-byte JFR without changing originals. The collector receipt remains status=observing with no terminal time or exit code; its empty capture_errors list is not treated as completed-run certification. The last native snapshot is 2026-11-16T22:23:17.566868600+08:00, captured at 22:23:18.168570+08:00, paused with one completed startup epoch. The actual new read-only CIM query at 23:40:14.1980365+08:00 records PID 63044 and its corresponding Python collector absent, retaining exact command/helper PID/times/exit/raw logs.

Bound installed companion and observer JAR bytes to their original plan and pinned manifests. All 44 companion and 25 observer build inputs plus three recorded collector sources resolve to exact preserved bytes. Every source is checked before/after its copy. Sealed-only independent verification recomputes all 104 archive payloads, all native endpoint/identity records, plan/launch/CIM bindings, empty JFR hash and all 69 build inputs; it passes. The outer SHA index covers 109 payloads including documentation, the sealed index and verification receipt under evidence/engineering-049/unfinished-owned-049b.

Exit code/time remain null, termination cause unknown, normal_exit_verified=false and interruption_action_observed=false. No stopping action, normal shutdown, readable JFR, full gameplay/reload/endurance/performance acceptance is inferred. Source world, packs, official MTR, JDK/runtime and library bytes were not freshly rehashed; their original plan declarations retain that limitation. The separate running 049c is not accessed. No game/process/world/product source is changed. Author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-16T23:53:06.8578389+08:00 (UTC+08:00) — Preserve incomplete official 049c observer attempts

Read-only sealed the three terminal first attempts for PID18796 under engineering-050/observation-attempts, excluding fresh attempt02 directories. Startup retains all 201 complete raw sample lines and exact consumer/helper/configuration bytes, without a summary or completed startup claim. Parent-reported session3751 Ctrl-C/final tool exit1 history is explicitly separate from original on-disk evidence; no independently observed exit cause/time is invented. The recorder journal ends in initialization_failed and the reload observer preserves preflight_failed/passed=false with an empty sample file. Both record the configured20-second CIM timeout; the recorder's actual initialization-to-failure journal span is120.875254 seconds.

Bound actual frozen plan/launch and installed companion0.4.7/neutral observer1.0.3 copies; all three installed mod hashes matched the plan at capture. The official MTR binary was fingerprinted without another copy, so the later sealed-only review checks its recorded fingerprint agreement rather than independently rereading that runtime binary. Preserved the runtime collector's503-record prefix/status=observing and a later native checkpoint with zero observation errors, without an end/exit inference or transfer of acceptance. All38 reads retain exact hashes/byte frontiers; terminal source files remain unchanged. No game input, client/process stop, source/configuration change or attempt02 read occurs.

An independent subagent verifier reads only the sealed payloads: all43 payload hashes/inventory,38 read receipts, copied artifact metadata, canonical recorder journal chain and failed/incomplete boundaries pass, with actual verifier exit0 and raw command/time/stdout/stderr retained outside the indexed seal. Its eight source/execution/document payloads also have a SHA inventory. This completes failed-attempt preservation only; no startup/reload/gameplay/endurance/performance/process-exit pass is awarded. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-16T23:59:32.979205+08:00 (UTC+08:00) — Explicit background observer stop protocol

Added output/stop-request control to observe_packaged_client.py after root confirmed the old incomplete collectors remain unaccepted. File presence stops observation, preserves exact request bytes, independent UTC/monotonic capture times and SHA-bound exclusive payload/receipt files, and returns status=stopped/passed=false/exit1 through normal finally cleanup. Existing process/auxiliary cleanup, actual sampling end, source freeze and native/route/reload failure gates remain. Control polling uses the original absolute deadline and adds no observations; real stat/read/write errors fail instead of masquerading as absence or successful stop. A final control read precedes startup success and follows expensive reload evaluation outside its tolerated-evidence-error catch. Existing completed startup evidence is not rewritten, and game/recorder/configuration/product binaries are untouched.

Final ten deterministic controls pass, including before-first-sample stop, a long wait interrupted without extra samples, stop preceding startup/reload success, preserved native/source-change evidence, read/stat failures, raw/bin preservation after actual receipt-write failure, cleanup and evidence collision. The first intermediate full regression retains 97 passing of 103 with six existing short real-time auxiliary failures. One frozen-HEAD six-test control and one final-source six-test pair both pass at their original windows; these do not precisely attribute the earlier failures, which remain sealed. No repeat-to-green loop or threshold relaxation occurs. Independent read-only review confirms the final boundaries. Actual commands, PIDs, UTC boundaries, exit codes, logs and source snapshots plus 61 SHA/size-indexed payloads are preserved in evidence/engineering-049/observer-stop-control. Final observer source SHA-256 is 2da073a006bbfcf7f15ccb3d9d2686d8db3430bf495b962c7667125de456810e. This is tool engineering only; root continues actual client qualification. Commit author/committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-17T00:17:49.5123775+08:00 (UTC+08:00) — Official 0.4.7 startup with repaired neutral1.0.3

Sealed the actual completed owned-049c-startup-attempt02 result without changing or rerunning its fourteen original files. Its recorded 23:41:59–23:42:59 on2026-11-16 UTC+08:00 observation is settled/passed with13/13 valid samples at5-second cadence. Root reports the observer tool's actual exit0; no original terminal receipt exists in the directory, and no game-process exit is inferred. The run's exact frozen f96d1fc4 consumer/helper/configuration sources are preserved rather than substituting the later stop-request implementation. Bound plan/launch and retained CIM PID/executable/start/complete actual Windows argv identity; copied actual0.4.7 companion and neutral1.0.3 JARs/manifests plus44/25 exact archived build inputs. Fingerprinted all16 plan-listed source/installed catalogue archive pairs once per file and actual installed official MTR bytes, retaining hashes/read boundaries without duplicating those large binaries. All94 read receipts and99 sealed payloads verify; all14 original outputs remain byte-identical.

A separate sealed-only verifier exits0 on its first invocation, recomputing all thirteen raw sample/capture/native UTC ages and monotonic ordering, policy/settlement/counters/heap/cache checks and complete native HEAD/RETURN evidence. Observer elapsed is60.0146004s and sampled monotonic span60.000258s; native UTC span is59.7471383s and native monotonic span59.7472558s, explicitly not a full native60-second interval. Maximum native age is1.0831475s and maximum sample gap5.0522572s. Native counts remain1092 declarations/1091 IDs with zero observation errors; DC01 existing regions retain5/6 floors and10 doorways per car. Frozen diagnostic source plus all five pinned proofs replay exactly equal to the original summary, preserving the known official default-rail diagnostic and account-property network error. Actual verifier command/time/exit/raw logs and source snapshots live outside the seal with their own SHA inventory.

Per-sample state_sha256 refers to original native JSON formatting bytes not separately retained; parsed raw_state cannot recreate those hashes. The complete original samples-file SHA is verified instead. Runtime archive/MTR identities remain the capture's read receipts, without a second live rehash by the sealed-only verifier. Scope is this historical settled native startup minute only: no empty-track F2 train appearance, twenty reloads, route, boarding/cab/gangway/door animation, endurance, controlled performance or complete game exit is awarded. No current game/process/UI or production-source change occurs. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-17T00:25:55.052438+08:00 (UTC+08:00) — Scoped current startup coverage

Updated README and the acceptance/support/official coverage guides to reference the independently sealed official NF248 Memory Saver 0.4.7 / neutral observer 1.0.3 startup. The accepted external window is 60.0146004 seconds with 13/13 distinct valid samples at five-second cadence; native timestamps span 59.7471383 seconds. All sixteen plan-source/installed archive pairs, 1092 declarations/1091 distinct IDs and the observed DC01 cache regions remain scoped to this initial settled window. Native default-rail attribution and the contextual account-property error remain visible. No visual, boarding, reload, full-exit, route or performance pass is transferred.

Distinguished historical ReplaceFileW failures from the FileRenameInfoEx repair, and linked the sealed version-bound bundle audit instead of listing that completed audit as pending. The initial local documentation commit had an invalid root assessment link and no appended entry because its prerequisite command failed; corrected the link to the actual release README and amended only that owned, unpublished commit after checking all new targets. This final change includes the required timestamped walkthrough. No product JAR, game state or source resource archive was modified. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-17T00:30:03.697549+08:00 (UTC+08:00) — Same-handle native Windows identity queries

Removed the observer's external pwsh/CIM process-identity query after the root task confirmed the stopped/failed prior collectors remain unaccepted. WindowsProcess retains its owned 0x0410 query/read handle and now reads actual GetProcessId/GetProcessTimes, QueryFullProcessImageNameW and the complete class-60 command line from that same process object. Existing Windows argument parsing and exact launch.command verification remain mandatory; no field is supplied from the launch record and there is no CIM or descendant-search fallback. Native API/ABI support is explicitly limited to actual RtlGetVersion 10.0.19045 and native AMD64 caller/target; unsupported platforms, missing exports, errors and inconsistent data fail closed. Class60's inline kernel result avoids class0/PEB remote pointer chasing and additional layout/race assumptions, while retaining its version-specific qualification boundary. No privilege, ACL or Windows setting is changed.

Native command buffers validate bounded progressing size queries, NTSTATUS, returned/header length, aligned inline pointers, even UTF-16 lengths/maxima and complete bounds before dereference. Empty/embedded-null commands cannot qualify. Identity is bracketed by live/creation checks; recorded ExitTime also rejects a real exit259 despite STILL_ACTIVE's numeric overlap, including subsequent observer samples. Constructor failure controls verify owned handle close. The helper is copied/hash-frozen by observer, included in neutral source records and recorder.source_files and experiment.SOURCES, with helper drift rejecting acceptance in every observer mode. The main snapshot reader and stop protocol are unchanged.

Actual owned-child feasibility verifies Unicode/emoji, empty, quoted, spaced, trailing-backslash and 20k-character arguments and rejects wrong PID/start/exe/argv. An actual child exit between native size/data calls returns c000010a and is rejected. The first prototype correctly stops before querying because a venv redirector PID differs from the real interpreter PID; its actual records/source remain. Subsequent tests use a direct executable and never search for another PID to force agreement. The first test command's two wrong unittest class selectors are preserved as an unsuccessful invocation; corrected native/integration tests pass all16 with zero skips. A final16-test execution binds byte-preserved original unchanged test-file lines; runtime sources stay identical. Actual child/argv/native identity/memory/exit evidence, command/PID/UTC/exit receipts, complete source inputs and 74 SHA/size-indexed payloads are sealed under evidence/engineering-050/native-process-identity. Independent read-only review found no blocker in identity lifetime, buffer/error controls or fingerprint coverage.

Final hashes: helper f29dbd8f21f7eea1b0c8bad0a5d0f9cc9657739d53758192c98af0d80fa6cac3; observer 6235a887a54585fdaec49c4a52bc8b452ee3158acff3eaa0ca99a3f97aa931c7; recorder 9c0756d62285aeae80a6a51b7c7f8634ff2dce3a6f28df68b8dce9535f10129b; experiment 44c16a790a2ad6857e934353e7357664ed3d22eee9a8f1802a9f27b11571caa7. This batch does not query/control the Minecraft process or award reload/gameplay/endurance/performance passes. Original evidence and product binaries are unchanged; root continues fresh actual qualification. Commit author and committer use A-BenLi06 <ben_li06@outlook.com>.

## 2026-11-17T00:31:17.1799523+08:00 (UTC+08:00) — External PresentMon feasibility and wrapper exit recording

Executed two bounded external present-source feasibility attempts against the already-owned diagnostic Minecraft PID 18796, without game input or another Minecraft launch. The installed signed NVIDIA FrameView PresentMon 1.8.12407.0 helper naturally returns 1 with empty stdout/stderr and no CSV. Preserved its exact help, original exit-zero-assumption rejection, capture command/owner/time/QPC/UTC/exit receipts, missing-session observations and failed global sessions-before diagnostic. The already-running target's PID/creation/executable/command agree before and later after the attempts.

Downloaded the standalone official GameTechDev PresentMon v2.6.0 release to a separate repository cache without installation or overwriting FrameView. Exact release API asset ID/size/SHA-256 match the executable; actual Intel signature is Valid and actual help identifies 2.6.0. Kept all download/HTTP/license/version/signature/hash receipts. Its BOM-only UTF-16 stdout first caused a strict UTF-8 preflight rejection before any capture; complete actual usage/version lives in stderr. Preserved that failed preflight/source, then used strict BOM decoding. The single subsequent upstream command requests timed 25 seconds with a unique session and exact target PID, keeping display tracking and disabling input/GPU-work tracing. Actual stdout reports Started/Stopped recording; logman and independent read-only ControlTraceW observe its real unique session. Query-point EventsLost/LogBuffersLost/RealTimeBuffersLost are zero, but there is no CSV or target-present data. This does not establish zero losses over the full window or general driver/API incompatibility.

The upstream wrapper's post-wait QueryFullProcessImageName fails with real WinError 31 before persisting its return code. Original wait exit stays null; separate actual later CIM/native queries confirm only that the owned helper and unique session are absent and target identity is unchanged. No session-stop, service, permission or input command was issued, and no third PresentMon capture was attempted. Repaired the evidence wrapper to persist wait immediately before optional post-exit metadata and omit unavailable post-exit image lookup. One independent ordinary Python child (PID 73488, actual exit 7) reproduces the original WinError 31, retains its already-written exit receipt with identical SHA, and passes the repaired post-exit timing read. It launches neither PresentMon nor Minecraft and cannot reconstruct the earlier missing return code.

Sealed 147 payloads / 5,831,275 bytes under evidence/engineering-050/presentmon-feasibility. Independent assessment02 checks raw command SHA chains, actual owner/target/session/QPC evidence, official artifact binding, absent CSV and the wrapper control. The initial assessor's stdout-only version assumption and exact failed source remain preserved. audit_passed=true means evidence integrity only: capture_data_source_available=false, calibration_accepted=false and performance_accepted=false. Native render-loop, frame distributions, CPU/OS-memory/heap/GC metrics, full gameplay, consecutive reloads and whole-client calibration retain their separate pending gates. No product or current world/pack/runtime input was changed. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-17T01:29:15+08:00 (UTC+08:00) — 完整读取同一 JVM 的跨日原生日志

修复 recorder、reload observer 和 client_experiment 的原生日志输入，按实际发布 FML 模块 XML 与 Log4J2 2.22.1 的 TimeBased/OnStartup、fileIndex=min 规则，将日期升序、同日索引降序归档和当前 latest 前缀无损拼回同一逻辑字节流。NF248 的 FML 4.0.43 与 NF265 的 FML 4.0.45 分别核对实际 marker/profile/launch、依赖 JAR/配置/class SHA，并保留真实 javap 输出。新 helper/config 纳入 source pins，冻结 plan/launch/process、独立旧 prefix witness、原始 gzip/active 字节、CRC/长度/hash、文件身份、排序与前后 namespace/capture receipt。已见 prefix/retired 变更、foreign startup、同日序号缺口、重复/corruption 拒绝；正常 min 重索引按内容/身份验证，轮转发布仅有限重读，错误不静默转用 debug.log 或最后前缀通过。未修改原始日志、未重启游戏、未发送输入，未动持续 diagnostic collector/snapshot_io。

最终 targeted 60 项测试真实 exit0 且 11 个输入 before/after hash 相同；初轮完整 176 项中的 174 pass、一个旧测试异常类型预期不匹配、一个既有实时 shutdown fixture 失败均原样保留，不声明完整套件全过，也未放宽生产门槛。只读实际 PID18796 验证由 6598-byte gzip 解压 28764 bytes 加 latest1647 bytes 组成 30411-byte 完整现场前缀，逐字节包含原 startup02 的27952-byte witness，冻结旧诊断模块与5个原proof重放精确等于旧summary（原账户/网络及官方fallback错误未隐藏）。

证据位于 evidence/engineering-050/native-log-stream，217payload SHA索引；独立 sealed-only 子进程重算原始字节/gzipCRC/plan-launch-process/config/class/transcript/source/test receipts和冻结diagnostic replay，实际 exit0，外部回执位于 native-log-stream-verification。早期release-proof路径碰撞仍保留并明确不采信，正式proof-02用JAR SHA隔离。该证明限于已见anchor/segments一致性，不能证明attach前完全未知的archive从未被外部删除；日期无文件也不直接推断丢失。此批不授予20reload、车型外观、route、performance或完整游戏exit通过，亦不扩大历史startup02的初始分钟scope。

补充同一batch的只读独立review：三份实际发布JAR及两份XML已重算吻合。明确header当前只做instance路径字节substring，不能单独证明精确gameDir token/launch；实际附件由此前sealed witness及完整plan/launch/nativeidentity共同约束。长压缩/遗留临时文件以及无可见临时文件的partial gzip可能保守失败，有限重试不等同于所有I/O总时限。最终加入未执行的05 recorder/consumer/confirm命令，218payload新索引经过第二次sealed-only子进程exit0核验；第一次217payload成功回执保留未改。运行源码未再变更。
原始anchor/segment的.bin仅在本证据树标记binary，保留MTR原生日志ASCII图案尾随空白；未清洗原字节。Git stage对长class/package路径按命令开启core.longpaths，未修改全局Git配置。

## 2026-11-17T11:52:08.1567622+08:00 (UTC+08:00) — Minimal old 049c disposition

Preserved the stopped original 049c context without inferring its cause or exit status. The original collector remains observing with no terminal receipt; retained the complete original small logs, 3.43 MB GC log, three native files, plans/launches/marker/settings and early JFR command receipts. A fresh actual read-only query records old PID 18796 and its matching collector absent. The final three original snapshot lines are copied with exact byte offsets/read times, source size/SHA and independent range verification; the full 130 MB stream and both original JFR paths remain explicitly nonportable SHA/size references. Original acceptance.jfr remains zero bytes, while the early dump matches its original readable export SHA; neither establishes final shutdown. All copied bytes and original sources were independently rechecked. Exit code/time remain null, reason unknown, normal_exit_verified=false.

Included only the separate recovery's 15 small original JSON/command-output receipts under jfr-recovery. They record 22 copied chunks and unchanged sources, assemble exit 0 and summary exit 1 (Recording file is stuck in locked stream state). Large chunks and the 276 MB assembly stay external/nonportable; no verified first/last event or normal-exit claim is made. This does not claim the early dump is the only system JFR material. No new system-log search, capture, source/runtime/world change or access to 049d occurs. The compact disposition, independent verification and SHA index are under evidence/engineering-050/owned049c-disposition. Author and committer use A-BenLi06 <ben_li06@outlook.com>.


## 2026-11-17T11:53:58+08:00 (UTC+08:00) — 封存049d首轮未观察到实际重载的最小失败闭包

封存已停止的 owned049d reload attempt01，保留原API F3+t成功回执与selected确认，但未将它们提升为游戏实际重载成功。consumer的457.074028秒/92份有效样本均观察到PID45784运行，game time1770511→1779598；输入前到停止的完整日志仍为27396bytes且SHA完全一致，只有startup ResourceManager和epoch1 HEAD/RETURN，0次verified reload。summary保持stopped/passedfalse/errornull及原3条reload失败原因；正常stop原始228bytes、捕获副本、receipt/hash一致。recorder完整895行hashjournal保留446次published与正常stop/handleclosed边界。证据不支持把本次reader停止称为mod崩溃，也未确立输入无效的根因。

在 evidence/engineering-050/owned049d-reload-attempt01 仅复制record00000044三文件和其4个raw blob、唯一input-attempt、完整小journal/consumer samples/summary/原始停止文件/最终日志和native journals、所需native-log capture44与completion93闭包、冻结源码与proof依赖、小UI控制器及5个receipt。另445个records未复制；仍增长native-snapshots整份未读，原runtime/原数据未修改，也未启动reader/UI。90个明确read-time copy收据冻结95个payload（约2.50MB）。

当前JFR只封存collector execution的读取时checkpoint、export request以及实际dump/summary原stdout/stderr；manifest记载二者exit0、readable，并绑定sha256 dbbc078206c95ed4f52edde51b6d193fcf347fe525bac0263c6ee88e3bf9c936。JFR binary不入Git，本批未独立rehash/replay，未把observing checkpoint或JFR summary当成当前liveness/完整game exit/完整事件覆盖。consumer工具session85049 exit1、recorder86808 exit0与两次WGC timeout无所提供的落盘原回执，明确记录为parent-reported tool history，未重造raw receipt。

独立project-venv子进程只读导入本闭包冻结源码，验证895行journal、selected before/log/stop完整性，并将原failed reload及diagnostic结果与summary精确重放，实际exit0。外部5payload回执位于 owned049d-reload-attempt01-verification；seal index SHA256 d400701cce99014f3d5ac734e35af9334935d1c9ee56699f78819626ea97e716。通过的是失败边界完整性，不授予20reload、input delivery、route、performance、portable JFR或游戏exit验收。只为本证据树的原始.bin添加binary属性，保留所有原始字节。


## 2026-11-17T14:28:12+08:00 (UTC+08:00) — GitHub 对接、CI/CD 与 main 保护

对接 teamCreating/MTR-Memory-Saver，保留本地完整历史与远端初始MIT提交。远端初始许可证另存 LICENSE.repository，原产品LICENSE SHA256保持6492b753609d47712db23912e68093e602c3992ff1c8c3f6d777341dab3d4826，未修改产品源码、版本或在用客户端。GitHub认证通过本仓库的gh凭据助手，未存明文token；仅本地Git启用长路径。

CI从config/targets.json派生Java及官方目标，Linux/Windows构建、Java/neutral probe与Python工具测试、固定CI汇总门槛、测试报告和ZIP+SHA256产物。Actual qualified Windows child仅在生产平台限定通过时执行；API查询异常仍失败，未扩大Windows Server资格。发布标签必须等于v+modVersion且提交属于main，复用完整CI、核对包/JAR清单与校验和后才创建pre-release；手动Release只演练、不发版。Actions均按实际官方tag解引用的完整SHA锁定，最低GITHUB_TOKEN权限。

新增AGENTS.md明确每次commit后自动push当前工作分支及真实作者身份，main走PR/CI。main与不可变版本标签规则JSON随仓库管理，无管理员bypass；main要求最新基线CI、PR、讨论解决、线性历史，禁止force/delete，当前人工审批数0以适配单维护者。新增CI/CD文档并沿用独立仓库的Computer Use恢复约定。

本地验证：5项发布守卫测试通过（包含真实非main提交拒绝、版本不一致、损坏/缺失发布包与JAR指纹）；11项Windows身份测试通过；官方actionlint1.7.12下载SHA校验与workflow lint通过。远端CI与CD演练将在初始同步后按实际结果核查，游戏验收未由本批CI配置授予。


## 2026-11-17T14:47:03+08:00 (UTC+08:00) — 修复干净CI检出的测试输入

初轮远端run44031548489四个官方Linux/Windows releaseBundle+neutral probe构建全部成功，Python工具套件暴露真实输入缺失：两份原0.3.0 JAR受通用*.jar忽略，真实launcher命令夹具依赖未声明；Windows规范实例路径与短路径临时目录生成的日志头不一致。保留初轮失败日志，没有降低测试阈值或删除失败用例。

仅将两份config/legacy-baselines.json已审核的原始JAR纳入精确.gitignore例外，原SHA分别b9c95bbe79c6c76fe6a0c9af6bdb4f9ed7ce6b007fecdb1c9f543544ce562f02、eb21c0062f7944a7d2c015cb2eee5a1d24c11be4af2286bbbbfa4625d6cd2d54，原manifest指纹同时校验。新增requirements-test.txt固定已有launcher8.0和依赖，CI安装wheel并打印runner路径上下文；两处观察器测试夹具resolve临时根，保持生产reader严格前缀校验不变。未改在用JVM、生产模块或runtime reader源码。

本地Windows10全量280项Python测试通过（24.288s），workflow lint通过。main-protection27437423与immutable-release-tags27437424已经服务端active回读，bypass_actors为空、CI绑定GitHubActions15368；仓库默认token只读且不可自行批准PR。此次提交按新AGENTS约定立即push工作分支，后续通过受保护main的正常PR/CI合入。


## 2026-11-17T14:59:51+08:00 (UTC+08:00) — 以完成事件界定并发夹具

后续远端Linux工具测试和四个官方构建均成功；Windows只剩test_background_auxiliary_keeps_sampling_while_provider_is_blocked失败。runner上下文已证明TEMP为RUNNER~1短名、resolve为runneradmin，前批路径修正已消除其余路径失败。对剩余用例注入每次等待后60ms受控调度延迟，重现相同code1：9/9采样有效、NMT结果实际交付、唯一失败distributed_route_windows_unverified。该并发用例把0.6秒分成3个200ms路线窗口，对机器调度有无关要求。

仅修改测试夹具：仍要求后台阻塞期间主循环推进4次，收到实际completed事件才写stop-request；5秒仅作看门狗，不授予路线成功。断言stopped/passedfalse、完整采样有效、唯一预期未完成路线原因、原事件链和NMT计数、worker已退出。生产时长/采样/路线覆盖/错误规则未变。相同60ms延迟下修正用例通过，实际5/5采样有效且结果交付；完整本地工具套件再次检查。原CI与受控失败保留，不通过重试筛绿。

## 2026-11-17T15:12:45+08:00 (UTC+08:00) — 远端保护与CI/CD闭环验证

修复PR #1（https://github.com/teamCreating/MTR-Memory-Saver/pull/1）实际经历CI失败阻止合入、修复后全部通过，再以正常rebase合入受保护main；没有管理员绕过。main实际提交407463507c900256598844d86708661d505b8424，合入后Build and test run44036022867全部8个job成功（https://github.com/teamCreating/MTR-Memory-Saver/actions/runs/44036022867）。本地最后完整280项Python工具测试通过（22.499s），远端Linux/Windows工具与四组官方目标构建均通过；Windows Server仍保留其真实平台资格边界。

从同一main提交手动触发Release run44036028821（https://github.com/teamCreating/MTR-Memory-Saver/actions/runs/44036028821），10个验证/构建/资产job成功，publish按演练条件跳过。实际资产守卫报告verified_targets为official-nf248和official-nf265；发布包、构建清单和SHA链核验通过。演练后远端tags=0、releases=0，没有创建版本标签或发布候选，也没有授予游戏重载、路线或性能验收。

服务端再次回读main-protection27437423与immutable-release-tags27437424均active且bypass_actors为空。main实际protected=true，要求PR、讨论解决、线性历史、最新main基线的GitHubActions15368/CI检查，禁止删除与非快进；人工批准数0适配单维护者。v*标签禁止删除与非快进，Actions默认token只读且不能自行批准PR。版本化JSON与服务端实际规则一致。

远端rebase后的main内容与原工作分支相同；正常merge其祖先关系回当前codex/standalone，保留原本地提交及作者身份，附上本次验证记录后立即自动push该工作分支。未修改父仓库、产品源码、版本、在用客户端或原始证据；既有未跟踪JUnit binary目录保留。作者和提交者使用A-BenLi06 <ben_li06@outlook.com>。

## 2026-11-17T16:31:38+08:00 (UTC+08:00) — 整理Python测试包、历史脚本索引与Minecraft MCP扩展边界

将14个当前Python回归模块由tools迁至独立tests包，保留原用例与拒绝边界；共用日志流/诊断合成构造器抽取至minecraft_testkit/fixtures。新增仓库内开发测试包的test/list/verify/inventory命令，测试在独立解释器中设置旧工具的导入路径、按tests完整包名发现用例，零匹配返回失败。tools/test_suite.py使用标准unittest load_tests钩子兼容旧的全量discover命令，并验证两入口用例ID完全相同；旧文件名精确筛选改用新入口。包暂不独立pip分发。

447份evidence内的历史驱动、审计和冻结Python源码保留原位置与原字节，以reference-only清单记录工程批次、路径、字节数和SHA256；索引和验证不导入、不执行这些脚本。从原证据逐字节选取两组11份小样例共190723bytes，样例清单保留原路径、哈希与历史范围，测试实际改用这些经校验的样例。副本和原件均核验，未知/缺失/损坏成员拒绝；完整历史proof依赖仍在原封存树，两份历史JAR不再复制。现有20个顶层运行工具源码与改动前SHA一致，原始证据未修改，在用游戏、reader、世界和进程均未操作。

新增tests/tools/data分层说明及docs/MINECRAFT_MCP.md，标注未来从只读资源和离线分析、显式实例观察会话再到实际控制的扩展顺序。保留实例身份、来源、版本能力、任务句柄/真实终态和真实事件完成约束，将MTR专属契约与通用Minecraft能力分离。本批不实现MCP server/传输/游戏控制，不新增SDK、端口或后台服务；旧记录与合成序列不能冒充新的游戏操作。CI和当前文档改用统一verify+test入口，历史构建示例保留并注明旧布局。

验证：本地最终286项Python测试全部通过（25.866s），含新增6项样例来源/篡改/路径边界、索引漂移与不执行历史源码、零匹配拒绝、旧新入口等价测试。447份脚本、2组11份样例来源校验通过；workflow actionlint、相对文档链接和Git whitespace检查通过。保留原Windows平台资格限制与原游戏验收范围；本地286通过不授予实际重载、路线、性能或完整游戏exit通过。提交使用A-BenLi06 <ben_li06@outlook.com>，按AGENTS约定立即自动push当前工作分支，远端CI另核实际终态。

## 2026-11-17T16:41:01+08:00 (UTC+08:00) — 将历史shutdown回归从墙钟调度中解耦

首轮远端push run44047585429的Windows工具测试仅test_shutdown_completion_is_explicit_and_does_not_extend_route_window失败（https://github.com/teamCreating/MTR-Memory-Saver/actions/runs/44047585429）；同一提交的PR工具测试虽通过，未据此忽略失败或重跑筛绿。对原用例的采样等待注入120ms真实调度延迟，受控重现code1：shutdown worker已停止、completed结果已交付，唯一失败为distributed_route_windows_unverified，证明0.3秒墙钟切三窗口把无关调度压力混入关闭契约。

仅在该测试增加SamplingClock合成采样时钟，UTC和monotonic同源、按明确采样deadline推进；使用3秒逻辑时长和0.25秒步进覆盖原三个窗口。真实后台线程通过started/release事件同步，采样窗口冻结后才释放并完成，保留真实join与原终态事件/时间边界断言，新增elapsed精确等于3和路线窗口passed断言。生产观察器、路线覆盖规则与关闭超时未改；合成逻辑时间不冒充实际运行时长。首次合成夹具的UTC与采样边界不足在本地暴露并修正，没有放宽生产校验。

相同每次等待后120ms真实延迟下，修正用例实际13份采样、3个窗口通过、结果仅出现在终态、elapsed逻辑3秒，真实测试耗时1.605s；观察器73项回归通过（4.857s），最终完整286项通过（24.576s）。447份原历史脚本与11份样例再次校验通过；原始失败记录保留，本批不授予任何新的实际游戏验收。改动与思路随本提交记录，使用用户身份并立即自动push工作分支。

## 2026-11-17T18:40:02+08:00 (UTC+08:00) — 封存049d第三次PresentMon可用性探测

首轮重载已独立verified并稳定后，仅执行一次官方PresentMon2.6.0、exact PID45784与创建时间绑定的25秒可用性探测。真实owned helper69616 wait exit0且无timeout，退出时间10:28:02.011032Z；独占ETW session结束后QUERY返回4201，目标JVM身份前后一致。仍未生成CSV，实际schema、非零目标数据行及QPC/缺失值均不可验证，data_source_available=false；不授予calibration、performance或玩法通过，也不从通用权限警告归因。lost counters为0仅对应一次查询点，BuffersWritten70不能冒充目标present数量。

按精确解析路径、仓库边界、目标不存在与无reparse检查，用一次PowerShell Move-Item -LiteralPath将本次46文件共1230384bytes移到独立evidence/engineering-050/presentmon-owned049d-capture03。逐文件核对移动前后size/SHA一致，原绝对路径与argv保持原字节，另存来源映射。移动前两个预检分别因PowerShell参数集及字典测量方式失败，均发生在Move-Item之前、未移动或改写payload；修正预检后只实际移动一次。

复核旧presentmon-feasibility147个index-defined payload共5831275bytes全部size/SHA吻合，旧index与HEAD原bytes一致，本次capture子目录已移出；另有3份既存未索引bytecode缓存按root指示原位保留，不删不移、不归因为本次，也不声称旧物理目录每文件均在index。新增compact assessment、README、历史payload核对与独立SHA-index；旧seal和runtime未修改。以A-BenLi06 <ben_li06@outlook.com>作者/提交者限定提交本scope与walkthrough，并按仓库AGENTS自动push当前工作分支。

## 2026-11-17T18:54:29+08:00 (UTC+08:00) — 修复历史脚本目录遗漏与Windows CI退出状态覆盖

52b35b0的push run44067254320真实失败：Ubuntu Tools在minecraft_testkit verify因catalog447项而tracked归档脚本449项立即退出1；差集仅本次probe封存新增native-etw-source.py与pilot-source.py。Windows同样发生verify traceback，但同一pwsh step随后286tests通过，最终native命令成功覆盖前一失败，导致该job误绿；4组官方构建均通过，汇总CI正确因Tools失败而失败。保留旧failed run，不手工重跑或取消。

使用既有minecraft_testkit inventory生成器审阅刷新data/historical-scripts.json，仅增加上述2项路径、group、size和SHA，原447项逐项语义/指纹不变，原证据不修改。build.yml把verify与test拆成独立、各一条native Python命令的step，无continue-on-error；保留双OS与官方目标matrix、CI稳定名称、needs及汇总gate。独立只读review确认Windows首step非零不能再被下一step覆盖，既有release依赖仍拒绝失败。

验证：minecraft_testkit verify实际exit0（449份历史脚本、2组数据集、11份样例）；原入口完整286tests实际exit0、63.489s、OK（原始输出留ignored .cache/ci-052-catalog-step-fix/tests.log）；既存actionlint对build.yml实际exit0。tracked diff严格只有catalog/workflow/walkthrough，Git whitespace通过。live recorder-attempt03/session-start.json SHA7483cc778a7af9bf6d312a301d91e5460e890e1591ba52e3dc1cf1c8a55576bf及其9个runtime/config pins在修改前与全部验证后逐一相同；未改live reader/runtime、旧seal、权限或游戏状态。以A-BenLi06 <ben_li06@outlook.com>作者和提交者一次限定commit，普通push当前codex/standalone，随后只读跟踪新head实际CI终态；本地检查不替代该远端结果或游戏验收。


## 2026-11-17T19:24:14+08:00 (UTC+08:00) — 封存049d第4轮真实OOM与最终未验收边界

新sibling evidence/engineering-050/owned049d-reload-attempt03-oom 保留原049d PID45784/0.4.7的4个实际F3+t输入、5个epoch含startup的10行HEAD/RETURN、完整77281-byte completion log/diagnostics及531个consumer samples（376 verified）。第4输入10:52:07.877Z后，两次MTR-memory-parse『Shared Blockbench loader failed』/Java heap space发生于本机18:52:50.679/778 UTC+08（原log365/366、395/396）；栈为String.join→SegmentedResourceText.read:55/28→StrictResourceText/缓存/GenerationWorkCache，定位观察到的分配路径但不武断认定唯一根因。epoch5 10:55:14.974907300Z RETURN，1091/1092与pending0不能掩盖OOM。最终summary保持stopped/passedfalse/errornull，verified_reload_count与longest均0；前三历史prefix的1/2/3 verified结果仅在各自早期prefix准确，不授予最终全prefix通过。

原运行闭包保留255个read-time原件收据；另从root已封存并按旧artifact.inputs匹配的backup复制35份原0.4.7 Java（83065bytes）、原source-receipt及新copy收据，完全不读取将变化的live Java。最终225payload约14.23MB；仅保留input-before161/1079/1534/1894、历史post349/1294/1869和最后ineligible2482这8个RR records，其余2474 records不复制。完整4967行RR hashjournal保留2482captures/1274published/1208ineligible，最后ineligible原始snapshot、日志、callback前后prefix和NativeLog receipt闭包齐全。保留4input-attempt原件、controller v1/v2、focus helper、修正说明、source810730...与90e2f3...及原waiter deadline失败run。未落盘的terminal回执和无实际输入的guard rejection明确parent-reported，不编造第5输入。consumer45730 exit1、recorder14218 exit0、waiter13570 exit1与磁盘stop/summary边界区分来源。

只读复核actualinstalled产品/observer1.0.3/MTRbeta2 SHA与原plan一致，不重复复制binary。post-OOM diagnostic-02.jfr仅保留readtime collector execution checkpoint、export request及真实dump/summary原stdoutstderr，两命令exit0/readable，manifest SHA af4301d4c6af06a7b527ab56d6ff5214fa1c6be80e2ed6d10b3c0ff5eb50447a；不读取/复制JFRbinary或仍增长native-snapshots，不把observing值当成当前live/完整exit。

sealed-only独立子进程最终exit0，精确重放最终全prefix0 accepted、最后ineligible错误及三个原history范围的verified1/2/3；native/日志/输入/停止hash均验证。初次新verifier在最后可选latest_result缺键处KeyError的exit1、源码、原index及stdoutstderr完整保留，随后仅修正verifier可选字段读取，没有修改原数据或runtime。最终225payload sealed-only子进程exit0，35原Java与artifact.inputs逐一验证；seal index SHA 945b19b123de263865bfa5b9a16ff6b1736d87e5080406e397042b5bf64b64c1，最终verifier SHA 03fb689dfe7654216e7837a162a025da9c6b8c4d8064255de4cd92c15d6819fb。较早187payload成功回执、原verifier与index亦保留。最终catalog inventory新增23个archive.py，449→472且旧449条语义不变；现有verify实际exit0（472scripts/2datasets/11files），原470阶段catalog及回执不覆盖。外部回执在 owned049d-reload-attempt03-oom-verification。

原waiter缺口只写入README建议：实际RETURN后应先审完整新native diagnostics，不能等待本被OOM阻止的eligible publication才发现错误；保留其deadline_elapsed、未作strict replay的原事实，此批不改waiter/810评估器、runtime/prodJava、既有seal或UI。仅本新证据树.bin设置binary保留原字节，不授予20reload/route/performance/JFRcoverage/视觉或完整game exit通过。


### 2026-11-17T20:21:07+08:00 — 0.4.8 streamed native Blockbench input and engineering validation

Removed the module-owned complete input String from the audited official default-provider Blockbench path. Five exact native provider arguments now expose an explicit immutable UTF-16 snapshot/Reader capability; the same UTF-8 content identity and native shaded Gson/Blockbench algorithm remain. Unknown providers retain their actual String get contract and native DEBUG retains its local-file fallback. Reused the one CREATE_NEW/READ/WRITE/DELETE_ON_CLOSE channel owner. Prepared resources close before success or alias publication; source-close, parse, cancellation, retirement, timeout and late close errors retain original failures and independent suppressed errors without cause cycles. Added dynamic resource-ID failure context and wrapper-epoch source counters for actual runtime path confirmation. Version is 0.4.8; v6 validation stays paused (only common facade signature compatibility changed).

Final official NF248 and NF265 each passed 99/99 Java tests with no skips, verifyRelease, probeJar/probeManifest and the standalone snapshot allocation audit. Source snapshots match the live frozen files before/after both builds and again at sealing. The same generated 40 MiB whitespace+JSON input under a 64 MiB heap succeeds through the snapshot reader with identical digest/native schema and settled ownership, while one preserved complete-String control exits 1 with OutOfMemoryError at String.join. This uses explicit fixture limits and is not a production-default or game acceptance. A separate 99-test run's one failing retirement assertion is retained: the test inspected new current-epoch pending as though it were the retired epoch. Only that expectation was corrected, retaining the blocked-retirement, old pending future, two closed owners, released admission and original cancellation/suppressed-error checks; production code did not change for that correction. The failed run's stale manifest is explicitly ineligible.

Sealed byte-exact commands, raw outputs, all intermediate/failure records, JUnit XML, source snapshots, final product/probe JARs and manifests in evidence/engineering-051/streamed-blockbench-input (653 payload files, 3,587,600 bytes before the SHA manifest). Final product SHA256: NF248 34c0b27780f7a3d4d5f29845f98a655f22cae0b1eeca1a4a95ab86b60921b0c1; NF265 89720d30c76b4f5dfc6a71a398bb67c3138cf4f8f4e0afd0dbb062753552e735. Old 0.4.7/e8b JAR and its fourth-reload OOM witnesses remain unchanged. No client/UI action was performed by this batch. Packaged 24+18 checks/wrong-binary, fresh full-16-pack twenty reloads, and A/B/A/A/observer overhead remain separate release evidence; interaction and two-hour route coverage are outside the revised release scope. Main runtime/release docs are left to the root task after those actual results.


### 2026-11-17T20:29:32+08:00 — Register four frozen 0.4.8 engineering scripts for CI

Actual GitHub run 44082558819 for 6f710838948c641b17dd34adea5874cb85eb44ec completed failure: all four official build jobs succeeded, while both Tools jobs failed at `python -m minecraft_testkit verify` because the historical script closed set omitted the four newly archived runner/sealer files. Registered exactly those four engineering-051 records under the existing reference-only schema, including their actual byte counts and SHA256. The original 472 ordered records are exactly unchanged; none was removed or reclassified. The four immutable archived scripts were not executed.

`python -m minecraft_testkit verify` now passes with 476 scripts and original sample checks; the existing inventory-never-executes/detects-drift control passes. The original failed GitHub run remains unchanged at https://github.com/teamCreating/MTR-Memory-Saver/actions/runs/44082558819 . Only the catalog and this walkthrough change; frozen Java/JARs, observer/source pins, consumer live tools and client processes are untouched. New pushed CI must be checked independently before claiming CI completion.


### 2026-11-17T20:55:24+08:00 (UTC+08:00) — Read-only reload waiter diagnostic fail-fast repair

Added the separate generic tools/wait_reload_ready.py with explicit recorder/consumer/fresh-output locations. It imports only matching hash-pinned frozen producer sources, preserves their input/reload/diagnostic semantics, and checks an independently reconstructable closed post-RETURN published or ineligible raw capture before waiting for successful publication. Unreviewed native errors fail immediately at that boundary; an ineligible capture never counts as a verified reload. Ready still requires a verified baseline strictly before first input, all retained inputs verified/consecutive, fresh latest eligible evidence, zero pending/in-flight, settled state and both measured trailing spans at least 60 seconds without cadence credit. Deadline is checked after assessment before granting success; the owned Windows process handle closes even if native API or initial clock setup fails. Output cannot write into the producer or instance directories. This remains interim readiness and does not replace normal final consumer summary/sealed acceptance.

Final source SHA256 2ce1525514d71f0c18c4de274832491d7635cf86f46fb13f62816cba09aa66f1; final 16/16 targeted controls actually pass on Windows/project Python3.14 with zero skips and unchanged source bytes. Real old OOM record2482 replay takes about0.779s and yields diagnostics_failed from the four original unreviewed lines365/366/395/396 before any eligible publication or success replay. Original 90e waiter/810 evaluator remain byte-identical. Full historical Windows producer input-ledger controls remain Windows-only on CI rather than modifying captured Path semantics; real OOM fail-fast and remaining source/raw/deadline controls stay enabled on both OS. Local Linux execution is not claimed.

Preserved the first 9-test run's six fixture errors and corrected only its historical journal cut to the selected retained record; subsequent 12-,15-,16-test actual exit0 receipts and all frozen sources remain. A wrong-working-directory pre-test shell invocation is explicitly agent-reported, not fabricated raw receipt. The catalog's first default-GBK stdout error is also preserved with original stderr and its receipt gap labelled; explicit -X utf8 generation then exits0, adds only eight archive source copies (476→484), retains all old476 records exactly, and existing verify exits0 (484 scripts/2datasets/11files). Main25payload/197479bytes index SHA5b9a20e99cc7b571b9587db388f66de5d21f886fb81a7d1ffc4fad6614d66dec; independent read-only reviewer reports47/47 checks and exact final source/test/OOM match. No live JVM/reader/UI query or input, runtime/prodJava/old frozen evidence change, or game acceptance is attributed to this batch.


### 2026-11-17T21:02:16+08:00 (UTC+08:00) — Integrate new waiter tests with the formal discovery contract

The first waiter commit e5799dceb325e1201e07c278ec16374c7cd59c69 was pushed after an initial GitHub TLS EOF (ordinary retry only). Its actual CI44087888297 completed failure: metadata and all four official build jobs succeeded, while both Tools jobs failed the one existing strict legacy/current test-ID equivalence test. New16 tests had been placed in legacy tools/ although tests/ is now the formal suite, so the formal entry ran286 and legacy discovery included16 extra. The earlier targeted16 success did not cover this integration contract. Raw failed job logs and actual completed status are preserved in a new sibling reload-wait-discovery-fix, not written into the closed earlier seal.

Moved the new test module unchanged to tests/test_wait_reload_ready.py and documented its scope with one table row. The existing forwarding hook now discovers the same full formal set; no test gate/exclusion or source hash is relaxed. Production helper stays2ce1525514d71f0c18c4de274832491d7635cf86f46fb13f62816cba09aa66f1; moved test bytes stayca89567299f419ac489c2144813db17bdf443ca625a207fdb7a44ba95c0ecc63. Actual official entry runs302tests/30.885s/exit0/zero skips, including all16 new controls and strict discovery equality; source bytes remain identical before/after. Existing verify exits0 with484scripts/2datasets/11files and catalog bytes unchanged because no new archive.py is introduced. Preserve first log-fetch CLI terminal-escape refusal plus successful explicit raw fetch. No runtime reader/JVM/UI/game input or old frozen source/result was modified. Commit/push this scoped integration repair and independently inspect new CI rather than labelling the original failed run green.


### 2026-11-17T22:07:54+08:00 (UTC+08:00) — Seal completed 0.4.8 packaged component checks and wrong-binary rejection

Created the independent sibling evidence/engineering-051/packaged-client-checks from four already-terminal JVMs: NF248 capture03 PID39660 and NF265 PID54748 each actualprocess.wait exit0 with24 lifecycle+18 strict-resource booleans alltrue; NF248 mismatch60744/NF265 mismatch41096 each JVMexit1 with original launch.stderr fingerprint fatal before ResourceManager/memory-sharing registration. Two acceptance probe request/result IDs and audit byte copies agree; installed correct companion/probe hashes match tracked engineering051 runs06/07 final manifests/JARs. Wrong MTR SHA b4a1... differs from auditedff2b..., with no probe/lifecycle result installed for negative controls. Original smoke fault-injection ERROR/WARN logs are kept and do not become an unreviewed-error exemption for full gameplay. Scope is packaged component checks with base resources/no world/no external packs, not the ongoing051a full-catalogue reload chain.

Preserved initial NF248 execution stilllaunching/noPID/noerrortrace and parent-reported missing launcher cause; earlier capture02 JVM44444 exits0 but no lifecycle result, so neither incomplete attempt is accepted or merged into capture03. Disk execution.exit_code is the owned JVM wait result. Frozen collector does not forward childcode: actual wrapper62013/48261/63994/91696 terminal0 results are explicitly parent-reported because no original tool receipt was saved; no reconstructed raw receipt. Wrapper0 never converts a mismatch JVM1 into acceptance.

Copied83 original smallpayloads (1,250,405bytes) with readtime/before-afterstat/SHA receipts, nine frozen Python/two config sources and four product/probe manifests. Exact existing tracked product/probe JAR/source references avoid duplicate binaries; sealed-only verifier rechecks all122 manifestinput fingerprints, including generated/resource ZIP entries. Four actual on-exit JFRs and installed mods were independently hashed while these executions were terminal; no JFR/MTR/dependency/world binary is copied. Saved four original JFRsummary commands exit0/empty stderr with51/52/8/8s durations; smoke each1ClientFrame/0ServerTick is component/recording-readability evidence only. Earlier44444 JFR gets only its readtimehash, no readability/pass claim. Newseal totals90payload/1,353,055bytes; index1f89fa1d00b71316f6009469a4801289b4c64548aa56fdbed179f7f2ee16844c.

Actual isolated sealed-only verifier exit0 with unchanged source/index, no original-instance/process/UI access; verifier SHAeedb32370ee779df589fbe27840b01ad7b00d48c8e545b302141e04167c4f25b. Independent read-only original audit reports114/114 checks matching. Existing inventory registers exactly10 newarchive.py,484→494 with allold484 entries unchanged; existing verify exit0 (494scripts/2datasets/11files). Verification rawstdoutstderr/argv/exit/index saved in sibling packaged-client-checks-verification. Production/runtime/Java/051a sources, ongoing client/collector/readers and old seals remain untouched. Commit with A-BenLi06 author+committer and immediately ordinarypush, then check actual CI terminal independently.


### 2026-11-17T22:48:32+08:00 (UTC+08:00) — Seal original0.4.8 seventh reload OOM and automatic fallback failure

Preserved051a PID58036/start12:21:12.641Z as an independent failed sibling, with7 actual F3+t inputs, all immutable confirmation attempts, complete13,083-row RRjournal and1,392consumer samples/1,168verified. Consumer actualtool84998 exits1 withstopped/passedfalse/reload0/longest0; RR48395 exits0 withsession-endstopped/handleclosedtrue/captures6540. Normal stop receipts remain byte/SHA bound. Seventhinput14:19:31.029Z causesepoch8 start14:19:44.029530400Z withoutRETURN. Automatic fallbackepoch9 start14:19:57.859424100Z/return14:20:01.614681300Z has only422IDs/423declarations and cannot count as an eighth commanded or successful full-pack reload. Lastsnapshot native_settledtrue is preserved together withstarted9/completed8/in_flight1; no single field overrides the full evidence.

Full OOM/error/recovery log and nativecallbacks preserve stack occurrences521/556/592/623, observed String.join→original0.4.8 SegmentedResourceText47/20→StrictResourceText→Bounded/CompressedResourceTextCache→CustomResourceLoader.readResource→SnapshotResourceProvider.get26→VehicleModel allocation path. Four stack/log occurrences do not assert four independent OOM events or an exclusive root cause. The missingepoch8 pair makes complete-prefix default-rail attribution fail, so all original unreviewed records remain rather than adding a whitelist. Exact frozen-producer replay reproduces the entire final reload_evidence/native_diagnostics objects and global0accepted. Six earlier ready prefixes independently re-evaluate1–6 with original compact results, owned sample/journal prefixes and both measured60+s spans; they do not grant final acceptance. Seventhwaiter77410 actualtoolwrapper1 is distinct from saved childreturned_exit2/superseded source exception.

Minimal rawrecord scope14 comprises7 before records5038/5290/5500/5726/5944/6160/6370,6 historicalpost5244/5490/5703/5929/6146/6357 andlastineligible6540;6,526 redundantrecordpayloads omitted while every journal event remains. Literal7 attemptjournal-prefix files total35,275,701bytes so unchanged nearest-publication/input_events logic can replay directly; this and complete12.03MBsamples/5.84MBjournal dominate the62.27MB closure. Native-log contexts/anchors/ordered originalsegments and actual referencedreceipts are frozen, without assuming RR numbers equal logcapture numbers. Actorv3/v4/focus/config, seven rawinputreceipts and source2ce152...waiters are kept. Frozen original0.4.8 productJAR/source uses already-trackedruns06 reference and48inputfingerprints, never current liveJava/build; installed product/observer/MTRhashes matchplan, with only the44,068-byte exact observerJAR newlycopied.

After failure root usesAltF4 at14:26:10.955Z; closedcollector34640/ownedJVM actualexit0 is a later real exit and never cancelsOOM. Closedcollector execution/smalllogs/callbacks/finalsinglesnapshot and originalexport01 dump/summary exit0/readablemetadata are copied. RecordedJFR SHAa139b1e4f70d2061c952cde175241237f974751cd781dc1859d1304cbe8ec628; no JFRbinary read/copy/rehash. The43,334,964-byte collector snapshotstream is likewise not read/copied/rehashed; only recordedSHA/size are referenced. Unsaved terminaltoolreturns explicitly parent-reported, not fabricatedrawreceipts.

Finalsealed-only subprocess actuallyexit0 for285payload/62,274,121bytes; indexb19f70f80fc34ddd1ebb1603b842240b88c30deca785fc0e84c8a8282415e32a and verifier5811f105febc04f40cab287aa0e2aba88f4282c7321670dc89bfb6752ab119ff unchanged before/after. Initialnewverifier phasehead/start error exit1/source/index is preserved. Earlier successful audit replays used archivedFrozenProducer.resolve on recordedinstance: this could stat originaldirectory metadata despite no payload/process/JFR read, so originalscopewording is explicitly corrected. Finalnewaudit initializer usesPureWindowsPath only for recordedidentity while preserving alloriginalpins/import/replay checks; no archivedsource/globalpathlibpatch or runtimegatechange. Independentpeer confirms285payload hashes, historicalscope and resolvedmetadata boundary. Existingcatalog adds30archive.py,494→524 with old494entries identical; existingverify actualexit0(524scripts/2datasets/11files), with earlier523 runpreserved. Only newfailure evidence/verification, scoped.bin attribute, catalog andwalkthrough are staged; pausedframe tools and root's newJava fix remain outside this batch. Commit/push underuseridentity, then independentlycheckCI. This is failed-session integrity, no20reload/performance/route acceptance.

Pre-commit staged-byte audit first exceeded Windows command-line length (WinError206) when expanding all long evidence paths; no commit/push ran. Corrected only the git ls-files argument set to exact scope directories, retaining every staged-blob byte comparison. The explicitly agent-reported note is retained, with no payload/runtime change.

## 2026-11-17T23:37:40.0413431+08:00 — 流式读取原生 OBJ/MTL，保留解码与网格语义

051a 第七次重载的真实 OOM 已独立封存于 engineering-051/streamed051a-reload-oom（da63581）；旧 Blockbench 流式改动未覆盖 VehicleModel 的 OBJ String 读取分支。修订仍属于尚未发布的 0.4.8 候选，旧 34c0…/89720… 产物与失败证据保持原字节，不以旧检查代替新产物验收。

新增官方目标的显式 OBJ 快照入口：先排队描述符，在有界 worker/读许可内取得 owned snapshot，以 CommonsIO 2.15.1 的有界 UTF-8 ReaderInputStream 交给原 ObjReader/MtlReader InputStream 入口，保留 OBJ 的 US-ASCII 与 MTL 的默认 charset 解码。网格/材质构建继续调用原生私有方法；路径、纹理、flipV 和原生 MTL Exception 日志后继续的策略有原生对照。未知 provider 保持原生 String 合同，显式 declined capability 保留 String fallback。OBJ/MTL snapshot 在成功发布前关闭，generation retirement 持有 running ticket 至真实 owner 退出；只按 provider/model/texture/flip 路径复用，不按 OBJ digest 跨材质依赖错误合并。未调低生产限额、增大 3 GiB 堆、强制 GC 或简化模型。

两官方目标 test/verifyRelease/probeJar/probeManifest 与两项 64 MiB allocation controls 均真实 exit0，各105 tests/0失败/0跳过，源前后 changed=[]。40 MiB OBJ fixture 的 native parser/digest/cleanup 正控制成功；同输入/堆/fixture限额下整 String 负对照真实 exit1，在 String.join OOM，原 stdout/stderr/exit 保留。fixture显式限额不是生产默认堆保证。首轮定向46项中一项材质 oracle 漏用原路径 resolver，原失败 source/XML 已保留；修正对照后6/6和两套完整105通过。

新 NF248 JAR943b3d455fa3ce9d3ede74bc1a2071ece7bf70b09d9b7f829027347b53a9b588；NF265 JAR134770acd53ec81325993604e8441d213d9ea1be990adb3bc2877b0cb7cc17dd。两实际新 JVM57308/62672 各24 lifecycle+18 resource+27 OBJ布尔检查全true、正常exit0；含真实网格发布、OBJ/MTL不开String、close/size/读故障、同键修正重试、flip分离、epoch重读、unknown/declined合同及退休late owner/ticket关闭。错误 MTR 指纹 JVM44564/67416 均在注册前fatal exit1。对应封存前原始数据在 .cache/acceptance/streamed-obj048-validation 与 streamed-obj048-client-validation；JVM exit与collector wrapper exit分开读取。完整16包的新JVM69764已经启动，尚未获得20连续重载通过；性能对照/observer-off/独立帧源仍未完成。当前发布门槛仅用户指定1/2/5/6，交互回归与2小时路线不计入本次release门槛。

## 2026-11-18T00:33:32.1977925+08:00 — 封存 OBJ/MTL 修订的工程与真实客户端证据

将 a632149 的修订产物、源文件前后指纹、105/105×2 工程检查、64 MiB 原生流式正控制与 String.join OOM 负控制、首轮材质 oracle 失败及修正记录，以及四个已结束的实际客户端检查封存到 evidence/engineering-051/streamed-obj-input。NF248/NF265 各69项实际布尔检查通过并正常退出；两项错误二进制检查均在注册前拒绝并退出1。四份 JFR 的真实 summary exit0 和哈希元数据保存，未复制 JFR、世界、MTR 或第三方依赖。Runner 源拷贝是运行后参考，未冒称预冻结收据。

独立 sealed-only verify.py 实际验证508个payload；四个自有候选/probe JAR显式纳入Git，索引另计。历史脚本目录524→528，保留既有记录，minecraft_testkit verify实际通过。当前16包3GiB新JVM35348仍在进行真实重载，旧无效按键及含HeapDump选项的误报会话不计数。本次封存不代表20次重载或性能门槛通过；仅用户指定1/2/5/6范围。

## 2026-11-18T00:53:24.6019194+08:00 — 独立帧数据诊断与部分启动清理

接续既有 frame_diagnostics 草稿，完成独立原始 ETL 重解码/篡改拒绝检查。实际 Windows 诊断01明确拒绝 ets/rf 组合；改为128MiB有界文件与 owned wrapper finally清理，不再声称独立定时到期。诊断02启用提供程序时返回拒绝访问，仍部分创建会话；按先前不存在的唯一名称及实际GUID/handle核对后已停止并确认4201。补充启动失败也查询并清理自有部分会话的逻辑和回归，20项测试实际通过；一次 unittest discover 缺少顶层包参数的导入失败保留在工具返回，改用模块限定名运行，未修改测试掩盖导入问题。

原始两次命令/实际exit/输出、独立清理、离线PresentMon exit0无CSV，以及当前修订源与正式20测试stdout/stderr/exit封存于 engineering-052/frame-source-diagnostics。未复制ETL或提升权限；原intent的当时source哈希与当前运行后source快照明确区分。尚不知道具体被拒绝提供程序；不将采集失败推断为驱动故障或零帧。modern provider子集仍未具备测量资格，已知正渲染控制、observer-off和真实A/A A/B均未完成，无性能收益或发布通过声明。

## 2026-11-18T00:59:35.3922698+08:00 — 更新当前未发布 0.4.8 的公开状态

README新增当前候选实际行为、初版第七次重载OBJ String OOM、修订105工程检查与69实际客户端检查、错误二进制拒绝及独立帧源失败的证据链接。明确尚未具备重载耐久或性能收益结论，保留0.4.7历史身份，不以新检查覆盖旧产物。仅文档改动；检查所链README均存在、git diff check通过。正式full04 JVM65404正在完成第一轮重载的稳定观察，尚无20次通过声明。

## 2026-11-18T01:07:52.3041561+08:00 — 保留未获通过的按键校准与采集接入结果

engineering-052/input-route-calibration 保存关闭的 full01/full02/full03 诊断会话所选原始收据、reader结束/失败记录、完整平面journal/summary及collector执行/plan/launch元数据。full01是可选HeapDumpOnOutOfMemoryError选项原样回显被冻结扫描器拒绝，非真实OOM；去掉可选参数后用新JVM，未改扫描器/堆限额。full02普通API输入未触发、轮转后缺witness接入失败及新cohort旧未匹配输入造成严格回放不通过均保留；full03过早接入缺文件和系统Python缺launcher依赖不掩盖，后续venv实例独立记录。Alt+Shift后F3+T真实触发已记录，之后full04先确认T打开ChatScreen/Escape回游戏再开始正式20次，未发聊天内容。

所选证据明确不构成完整recorder replay closure：省略record/blob、input-attempt子树、native-log分段依赖和collector大snapshot流；原cache仍在。不用哈希一致冒充运行通过，不计任何20次耐久验收。复制逐文件记录读前后size/mtime并保存实际字节哈希；JFR及第三方二进制未复制。校验选定payload、关闭标记及catalog，README说明边界。当前full04连续前2次ready，第三次处理中；实际性能对照与独立帧源仍未通过。

## 2026-11-18T01:25:55.6704659+08:00 — 准备修订 0.4.8 的四组新性能模板

在此前工程与实际客户端均通过的新产物943b…上，完成NF248 baseline/plain、baseline/profile、candidate/plain、candidate/profile四个新模板的实际prepare，全部exit0，尚未启动qualification或scheduled JVM。baseline仍是原始0.3.0 b9c…及其固定manifest；observer始终1.0.3 1a4e…，16包、原始世界副本、3GiB/512MiB、1280×720匹配，profile启用完整JFR，两模式均不启用NMT。现有性能策略/门槛没有修改。复制旧scenario/camera/route，machine_context替换成当前只读CIM、电源方案和指定后台进程计数快照；不声称后台负载未来恒定。

两次前置prepare缺失sidecar的原始失败分别保留在独立attempt目录；从旧冻结prepared-controls取回baseline与observer原始清单，核对固定SHA后第三次prepare四组成功，不改身份校验。封存脚本/实际命令exit/当前元数据/plan/controls及自有baseline和observer JAR，不复制世界、MTR、依赖、JFR或ETL。明确这些是运行后参考拷贝，准备不冒充实际A/A A/B样本或测量通过。独立帧源/正控制、observer-off、四项新qualification和正式试验/配对分析仍未完成。当前20重载正式cohort连续6次ready，第七次原生返回进入稳定观察；不提前宣称20次通过。

## 2026-11-18T01:52:30.6822079+08:00 — 将四个真实客户端结果绑定到 0.4.8 交付包

新增 revised048-packaged-delivery/derive.py，从 engineering-051/streamed-obj-input 已封存原始字节按索引逐项验hash，独立推导NF248/NF265各faults/mismatch两例。实际Popen终态exit、PID/launch/plan/JFR元数据绑定；正例24+18+27检查全部严格true且workspace归零，负例指纹guard拒绝并无原生车辆注册记录。派生assessment四例passed仅限packaged范围，不是整体游戏/20重载/性能通过。config/delivery-evidence.json追加新0.4.8两目标精确JAR与assessment SHA记录，保留旧0.4.7条目不变。

两目标 verifyRelease/releaseBundle实际exit0；更新包JAR仍分别943b…/1347…，与真实客户端及CI33619ce下载包内JAR逐字节相同。支持文件现在是 verified-packaged-scope，保留验收范围。初次ci.py调用误用了不存在的--directory参数，工具实际返回argparse错误；修正为位置参数后独立checksums/verify-assets stdout/stderr/真实exit0已保存，验证两目标齐全。新增离线verify重推源结果、全payload/zipchecksum/JAR/包内VALIDATION/配置绑定，实际通过22payload/四例。仅交付数据/证据修改，Java字节未变，未将13次中间结果或准备模板写成发布通过。当前正式full04连续13次ready，第14次处理中；独立帧源和实际性能对照仍缺验收。

## 2026-11-18T02:53:48.9914053+08:00 — 完成 NF248 20 次连续重载，封存并保留性能发布门槛

修订0.4.8的943b…候选在全16包、3072MiB最大/512MiB初始堆的新JVM65404（2026-11-18T00:51:14.481+08:00）完成20个真实F3+T输入，唯一连续原生epoch2–21，startup1不计。主consumer自动reloads_verified/exit0，verified_reload_count=longest_run=20，1016完整采样中417有效；加载期间的599个无效/过期采样原样保留，未冒称全程均有效。19个原ready检查各有consumer/native双60秒稳定；主consumer结束后另一startup observer在同JVM epoch21取得14/14有效采样、64.99617919995217/65.4464114秒稳定。RR2458captures正常停止且句柄关闭；正常AltF4后collector及实际JVM均exit0。第20键前active=false保护拒绝发生在pressKey及收据创建之前，重新取得窗口/激活后再发真实20键；该来源明确为parent-reported说明，不伪装实际输入收据。正常关闭第一次被用户输入保护拦下，按工具要求get_window_state后独立命名重试成功，两份normal-close收据均保存。

engineering-052/revised048-reload20保留全部20个input-attempt原始目录/字面journal-prefix、完整journal/main及post20 samples/epochs/diagnostics，40份必要record closure及实际rolling-log receipt/segments。未假定RR/log序号相同，未裁剪失败为成功，旧34c…候选第7次OOM/旧0.4.7失败与此前未计数cohort仍独立保留。只沿用冻结原producer importer与判定算法，新增离线封存验证器以PureWindowsPath比较记录路径，避免查询原实例metadata；不调用进程/wait/JFR API。新constructor对旧失败会话也重放到同样0计数。初版离线验证635payload实际exit0，增加说明和显式16包/堆/19安装文件范围后，最终638payload/58,812,278bytes实际exit0；原始/最终verifier、index、stdout/stderr/argv/真实exit和前后不变证据保存在 sibling revised048-reload20-verification。最终index88420878c32e12dfe18d62d690ee0a2041422cd147e148c1bdf49add361a14ec，verifier6cb46acbde86ac3b0b56bc6d477819f4a5edcb5909c56058ff2a126c7bd2d4a0。记录后的19个安装文件全部hash匹配launch plan；JFR191350424bytes实际summary exit0，SHA1c315f00babdb00b2b85e2bcc3628a1b683e4a296d79773229911d0a9aa32787。JFR大文件、collector大snapshot流、MTR/pack/world/dependencies没有复制；读取/未读取边界写明。全包实例无acceptance fixture/probe JAR，acceptance-enable属性无production源码消费者，未调高生产堆或放宽门槛。

README更新本候选NF248耐久结论，.gitattributes为本次原始.bin设置binary标识；验证/回放脚本只是外部证据工具，未改Java产品字节或运行时判定。最终两目标包重建verifyRelease/releaseBundle与checksums/verify-assets均实际exit0，JAR仍943b…/1347…；ZIP分别3a148b0d9edf4f560063a74d843cd665e457dbe64ee204638e0609ed40a0bd61与deba49402c82c33be2d0cc9caea7adbbbd2247733e7a626de76591702062d718。首次final wrapper错把独立生成安装指南当源码README，build子进程exit0后不正确的文本假设assert失败；原runner/Gradle收据与明确parent-reported wrapper错误保留，不冒充原始wait日志。修正为逐字节比对实际bundleReadme/SUPPORT任务输出并保留JAR/scope严格校验，第二wrapper两目标通过，没有改产品指南掩盖检查错误。

engineering-052/release-decision明确当前packaged和NF248 reload20范围通过，四个性能模板仅准备、A/A及A/B正式样本均0，observer-off/独立帧源/观测开销未验收。ETW实际拒绝访问且本会话暂不能取得提升权限的执行；不改权限/安全设置，不将JFR渲染循环当独立呈现帧，不把缺失数据记为零，不量化性能收益。既有管理员诊断命令绑定的JVM已正常退出，已另记retired说明，原命令未篡改且身份检查会fail closed。当前用户限定1/2/5/6，未增加交互与两小时路线门槛；第5项未完成，所以0.4.8保持候选/不创建tag或发布。最后提交推送后核查该HEAD的实际CI及包指纹，结果在交付回复链接原始CI，不产生自引用提交哈希。只暂存本次三组封存、README/属性/catalog/walkthrough，既有无关binary目录与旧未跟踪JFR草稿不纳入。

## 2026-11-18T12:01:36.6509880+08:00 — 定位 ETW 提供程序权限并显式匹配 v1 帧契约

普通 token 对六个提供程序逐项启用并以自有 GUID/handle 清理：五个图形提供程序实际 exit0，仅 Kernel-Process 返回2147942405，全部会话最终4201。两个自有 WGL 正控制分别完成24833/25491 swap calls，技术上下文是 Intel HD Graphics P530；WGC 超时，未声称画面目视通过。graphics-only 25秒原始 ETL 启停成功、终态三类loss均0，tracerpt45秒超时保留partial XML；Get-WinEvent另计目标3262个Present_Info及3262个PresentHistoryDetailed_Start头，不将其当作completed frame。三次离线解码（含取消PID过滤/显式v1）及一次上游原生live采集均exit0无任何CSV，保留失败，不归咎驱动、不用swap markers/JFR循环替代呈现帧。

重放命令显式增加 --v1_metrics，匹配严格TimeInQPC/MsBetweenPresents解析契约，避免默认指标模式不匹配；不增加列别名或放宽门槛。相关20测试实际通过。engineering-053/frame-permission-differential封存所选原始日志/命令/上下文/源及独立测试exit；ETL、partial XML、class及swap流只保存原cache指纹，不冒称完整重放闭包。现有候选Java/ZIP字节未改。

用户授权先解决权限后发布；发起一次65秒正控制/25秒原生PresentMon的短时管理员对照，不修改权限组或安全设置。Start-Process RunAs 实际返回“操作已被用户取消”，脚本未启动，无管理员token/帧结果；请求结果仍待用户回复，不自动重复UAC。性能独立帧资格、observer-off、A/A A/B及开销未通过，0.4.8不打tag、不发布。

## 2026-11-18T12:26:55.2810580+08:00 — 接入用户指定的 spark 测量模组，保留严格身份冻结

用户要求改用spark模组测试。已从官方Modrinth项目元数据选择适配1.21.1/NeoForge的1.10.124（v5qtqRQi），下载3642581bytes，实际SHA-512与发布记录一致，SHA-256为647e8a81afbe414dba1df4ba15fd06c5d32d4cb544e68828405e8e074c2e16db。第三方JAR只保存在ignored cache，不放入发行包。

packaged_client新增通用、可重复的--measurement-mod参数，将显式测量JAR复制并冻结为measurement角色；performance校验仍要求唯一MTR/companion/observer，额外JAR必须与声明逐项一致，comparison_controls保留全部测量身份，不能靠增加角色绕过未声明文件。Windows文件名冲突改为casefold比较。新增缺失、覆盖核心文件、身份移除/替换拒绝测试，现有三模组计划保持兼容。文档明确新模组需要重新准备/资格，Spark采样权重不替代显示/JFR帧耗时，关闭隐式后台采样并保存本地profile。未改Java产品或收益门槛。

首个旧模板资格在启动JVM前实际失败：缺少显式-XX:+UseG1GC；原attempt保留qual053-baseline-plain01，不修改记录或计作正式样本，后续重新准备而不放宽检查。此前管理员诊断已通过系统安装的PowerShell7成功取得elevated=true；25秒PresentMon仍exit0无CSV，证明提升权限不足以解决缺帧。提交侧采集及官方1.9.2离线解码同样无CSV；一次旧版误用-no_console_stats被拒绝，改为其实际-no_top选项后exit0仍无CSV。普通权限事件ID过滤的25秒DxgKrnl诊断实际成功、零loss，原始QPC可读，仅是提交间隔，不称为显示帧通过。用户转向spark后，未完成的独立driver-present工具草稿移回ignored cache，不加入运行工具或发布范围。原始诊断cache均保留，正式Spark游戏采样尚未开始。
验证：packaged_client 43项、client_experiment 57项测试实际exit0；git diff --check通过。

## 2026-11-18T13:28:19.7674974+08:00 — 完成 spark 本地试采与官方 SDK 重放，保持性能发布门槛

按用户要求使用spark：独立NF248试采JVM74984（2026-11-18T04:34:24.160750+00:00）实际加载0.4.8 943b…、observer1.0.3、spark1.10.124、完整16包、Xms512M/Xmx3072M、显式G1和完整JFR，关闭隐式Spark后台采样。实际原生epoch1启动返回、一次CUA F3+T对应epoch2于04:45:27.671843300Z开始、04:56:59.147986800Z返回，耗时691.4761435秒。此轮没有完整严格输入收据闭包，不加入之前独立20重载验收计数。最初截图暂未见列车，后续F2实际看到完整车型；独立采样历史确实观察到既定route1634058583976595067和变化rail_progress，未把初始route0当有效路线或放宽场景要求。

第一份4ms全线程Java采样实际启动/停止并本地保存；日志显示大量4–8ms及更长ThreadDump safepoint与world-statistics超时。Windows不支持该JAR的async引擎，Java引擎有safepoint偏差；这轮明显干扰，不当作A/B收益或低开销资格。随后100ms全线程、timeout30、save-to-file真实自动停止并保存第二份文件。通过当前JAR SamplerModule字节码确认start参数将本地保存标志交给超时回调；不是猜测新版文档契约。两份profile未上传Spark服务，原始文件与完整机器/配置解码结果保留ignored cache。

初次技能解析器把players=-1当巨大无符号数，单位也不应将metadata interval4000当4000ms。新增独立SparkProfileExport.java，仅使用审计JAR的公开生成protobuf解码与getter，不访问私有字段、不运行Minecraft/插件初始化；保留有符号整数、opaque ByteString用显式Base64。第一次导出因ByteString未处理而失败，原exit/stderr/class保留；加入该类型后JDK --release17编译/内建自检及两份实际SDK导出均exit0。Python分析器按显式timeWindows及扁平直接children_refs计算权重，精确线程匹配，无缺失线程回退；验证引用、根/线程权重、一致时间轴并保留负残差诊断。新增6项测试实际通过。不是CPU elapsed/frame time：4ms渲染采样主要是ReadAdmission parking与纹理上传；100ms短采样含MTR原生drawElements，解析线程100%采样在等待。高宿主CPU负荷及4ms数据中小量负残差同样保留，不计算性能收益。

两份profile保存后正常AltF4，实际自有JVMwait exit0，collector工具返回exit0（后者为parent-tool-reported，不伪装原始Popen收据），窗口确认消失；62,017,654bytes JFR实际summary exit0且前后hash一致，4个安装JAR在关闭后均hash匹配launch plan。engineering-053/spark-pilot封存140个选定payload/35,736,801bytes、全采样/epoch/log/GC/safepoint、官方导出与6次分析实际收据、源和测试。明确不发布原Spark/JFR、完整解码机器配置、第三方JAR/资源包/世界/依赖/F2图；只记原文件指纹，选定封存不是完整raw replay闭包。最初错误解析的原始输出也保留并标为不用于正确指标。全部选定hash、6实际分析exit、JVMwait与JFRsummary独立校验通过。Java产品字节未改；正式四组资格、48个A/A/A/B试验、observer-off与低开销校准仍未完成，0.4.8不打tag、不发布。

## 2026-11-18T14:35:51.5646433+08:00 — 完成 12-JVM 实用配对性能验证与 Spark 协调工具链准备

未修改任何产品 Java 字节、目标矩阵、构建配置或既有 48-trial 协议政策（config/client-experiment.json）。按用户确认方案，补充 12-JVM 实用配对验证与 Spark 100 ms 本地采样自动化工具链：

1. 完善 	ools/spark_client_sampler.py（配合 config/client-samplers.json）：移除冗余导入并显式使用 uuid，兼容 Windows mArgs 脱敏路径及外置测试目录校验，可选导出 MTR-memory-parse 热点报告（0.3.0 基线不强制该线程名），并新增 erify_idle 验证 plain 对照未触发任何 Spark 采样文件或启动日志。
2. 调整 	ools/client_experiment_analysis.py 与 	ools/client_experiment.py：保留 scene_ready 与稳态窗口对目标路线 oute_ids 及最小位移的严格要求，仅在 ssess_observation 连续样本区间启用 llow_turnaround=True 以兼容存档约 140 s 单趟行程后的原生折返段 oute_id=0（全零行程与无关非零路线仍拒绝）；clone_prepared 对只读不可变子目录（ssets、libraries、ersions、esourcepacks、mods、.prepared-controls）优先硬链接克隆以节省 C 盘空间，可变目录与顶层配置独立深拷贝。
3. 新增 	ools/spark_operator.py、config/client-practical-verification.json 与 	ools/practical_client_verification.py：独立窗口协调器按 gent.md 约定核实进程创建身份与 
ative-observer.json 后切换美式英语键盘布局发送 /sparkc，具备基于 logs/latest.log 的幂等恢复与中断重试；12-JVM 日程覆盖 A/B plain、A/B profile+Spark 100 ms、A/A plain 噪声对照及 2-mod probe_off 校准。
4. 新增 	ests/test_spark_client_sampler.py 与 	ests/test_practical_client_verification.py；运行 .venv/Scripts/python.exe -m minecraft_testkit verify（636 historical scripts, 2 datasets, 11 files）及全量 .venv/Scripts/python.exe -m minecraft_testkit test，347 项测试全部通过（exit 0）。当前仅工具链与单测就绪，实际 12-JVM 客户端测量尚未开始。

## 2026-11-18T22:30:18.6963311+08:00 — 修复 0.4.8 配对验证证据清单复核

实用配对采集先生成哈希清单，再将清单写入 trial-summary.json。独立复核此前却要求同一清单包含这份收据自身，导致 12 项一律失败。让采集与复核共用根目录收据排除项，继续逐文件核对字节和 SHA-256。新增回归测试验证根收据可排除、同名的嵌套证据仍纳入清单、改写采样文件会被拒绝。

用修正后的审计重放实际 practical-run01，7 项原始记录通过，其中包含 5 个 plain JVM 和 2 个 probe-off JVM。其余为 1 次基线未在时限内达到目标场景，以及 4 次 Spark 窗口协调失败。原采集产物原样保留，重放输出独立写入 .cache/acceptance/spark-054/practical-run01-replay01.json。目录验证通过，348 项 Python 测试通过。

## 2026-11-19T19:46:11.6405304+08:00 — 完成 0.4.8 第 5 项实用 Spark 配对验证并保留性能失败结论

恢复时确认原采集队列已结束、全部相关进程已退出，沿用已完成记录。按原冻结的 official NF248 / 16包 / G1 / Xms512M / Xmx3072M 模板重放十二个选定 JVM，逐项验证文件清单、过程身份、原生样本/日志/窗口、原始 JFR 重读和四个 Spark 原始 profile 的独立 protobuf 解码。12/12 观察资格通过，身份唯一、实际执行窗口无重叠，每对保留 AB/BA 顺序。原 5 个失败尝试及配对重测时替换的一个成功候选一并保留，总计18份尝试。恢复对在原始对之后执行，不声称全局原顺序或48-trial统计协议完成。

plain 私有内存两对分别 -0.296%/-0.268%，中位 -0.282%（约12.93MiB）；加载 +9.401%/+10.279%，中位 +9.840%。两项均未达既定 -10%私有内存、+5%加载门槛。四份300s、100ms Spark采样真实本地保存并通过时间/身份/线程校验；profile 私有内存中位 -0.053%、加载 +13.034%，渲染循环p99两对 -5.548%/+1.154%、稳态均0 Full GC。AA/仪器等价和probe-off私有内存比较在既有预算内。判定按每对上限、等价绝对变化、probe-off仅私有内存口径记录于decision.json。资源/生命周期与20重载历史结论保留其原范围，本轮性能验收失败，0.4.8保持held。

封存engineering-054/practical-spark，包括原始选定payload的18份ZIP、逐文件指纹、独立assessment/decision、工具/配置与恢复脚本源快照。归档解压逐字节hash一致，36个选定文件索引校验通过；原JFR/Spark二进制及完整机器配置解码留在ignored cache并记录指纹，公开选定集不冒称完整binary replay闭包。README链接本轮结果。十二个JVM均由既有采集器完成测量后terminate并exit1，本轮不授予正常保存关闭资格；probe-off缺少live堆/帧/路线信息，独立显示帧和NF265性能仍未覆盖。未修改Java产品或发行JAR。

当前目录/样例验证和差异检查通过；代码修复提交07c137f此前348项Python测试及实际CI通过。本次仅封存结果与文档，不重复游戏或增设新验收要求。

## 2026-11-23T18:43:44.9284097+08:00 — 按并行负载说明补充成对异常值敏感性分析

用户说明宿主同时运行大量其他任务并允许实验排除异常值。检查原采样契约，启动期仅记录客户端内存/缺页/原生状态，没有同时间轴的整机CPU、磁盘和其他进程负载；Spark在加载后才开始，因此无法回溯认定具体一次加载为外部干扰。将当前耗时差异的因果归属记录为受并行负载影响而不确定，保留原始封存数据。

新增可配置client-outlier-analysis工具与策略，按mode/role分组、两处理使用相同inclusive Tukey IQR规则，一臂被标记则成对剔除，保留完整/筛选结果、边界、剔除身份和样本量。默认六次同组测量与1.5倍IQR是本次工程选择，可配置，不增加发布门槛；零IQR记录未决。禁止用当前稀少样本硬套剔除，本轮每组两次而自动剔除0对。逐一移除整对的敏感性显示plain加载仍+9.401%或+10.279%，私有内存-0.296%或-0.268%；profile对应+11.757%或+14.311%。原有10%内存收益仍未建立，报告并行负载不确定性不自动授予发布资格。

新增四项测试覆盖稀疏/单对、双臂对称剔除、整体处理偏移不被误判为异常、无效值/未通过资格拒绝。全量352项Python测试通过，目录/样例验证通过，独立重算与原封存SHA全部复核通过。更新README链接并新增有输入指纹的敏感性assessment/说明。本次不重跑游戏，未修改产品或原始验收产物。

## 2026-11-23T20:47:33.0978749+08:00 — 合并摘要计算与快照写入，完成 NF265 定向验证

用户授权继续优化，并将后续本机验证限定为NeoForge21.1.265，已记录于AGENTS。发现ResourceTextSnapshot先写完整UTF16临时文件、再读回计算UTF8摘要、解析再读，新增FilterReader在同次解码流读取中同时写入snapshot并计算原String UTF8摘要，移除摘要读回一遍。Utf16TextSnapshot增加有界offset写入以正确处理encoder携带的跨块高代理项，保留磁盘所有权、取消、长度及有限缓冲。回归实际检查capture阶段0读回、原文/摘要相同；读/rewind/取消注入改为验证实际reader消费位置。

前段已完成两目标各106项Java测试及64MiB堆Blockbench/OBJ流式控制。用户新限定后仅执行NF265 probe构建、16包native运行与6对真实模型source诊断。NF265 candidate SHA256 920c1f833b6f173c7443ff5956493b779acfeceb293fa640817a459985db3f5b，独立JVM21632注册1092项、651次Blockbench、974次OBJ，24+18+27实际组件检查均true，native stop及owned wait exit0。此前NF248记录保留其原scope与缺少最终owned退出码限制，不再重跑。

NF265旧134770…与新920c1f…对同一65,255,687-byte真实bbmodel进行6对AB/BA、每JVM3预热+3测量，全部12份exit0且独立Python摘要匹配，无剔除；benchmark当前线程CPU中位-19.237%、elapsed中位-19.371%。此轮agent自有游戏已退出再测，用户后台任务继续；单输入捕获/摘要/读回微基准无AA，不授予整机加载、稳态内存或完整性能通过。初轮248元数据诊断含游戏重叠，保留范围与原始数据。NF265 JAR仅3个class变化并新增capture reader class，其余payload相同。

封存engineering-055/snapshot-digest源、日志、逐进程诊断、冻结plan、实际client身份/请求/结果/exit、ZIP payload与总SHA。全部归档CRC、字节数和SHA复核通过，目录/样例验证及diff check通过。未发布，修订binary的重载耐久、完整性能与游戏交互仍未验收。本次保留0.4.8未发布候选版本，旧已封存JAR未改。

## 2026-11-23T21:14:51.7548559+08:00 — 修复 NF265 发布范围与新产物交付绑定

用户明确授权继续验证并发布。按此前仅265要求，targets增加显式releaseTargets=[official-nf265]并将默认目标设为265，保留历史可显式构建目标。CI矩阵与资产检查共用这一合法官方目标选择，拒绝空/重复/非官方/未知项，兼容旧配置缺省行为。新增两项测试，全量354项Python测试通过。

新920c1f…候选完成两次fresh packaged JVM：faults38188实际exit0，24+18+27检查全true、workspace归零；mismatch60548实际exit1且原日志证明指纹guard在车辆注册前拒绝。两份实际JFR均summary exit0并验hash。封存engineering-056/nf265-packaged，delivery-evidence的265项绑定新JAR和新assessment。NF265 releaseBundle与verifyNeutralProbe构建通过，修正此前bundleSupport旧绑定失败；248旧记录保留，新发布CI仅265。

另启独立world实例71724进行完整16包真实重载验证。初recorder在native snapshot尚未存在时失败，原记录保留，已停止对应consumer并在快照出现后重开独立目录。首次输入被中文IME接走，F3调试画面及无新epoch原样保留；切换当前窗口输入模式后实际F3+T已触发新的资源重载。尚未把输入API成功计作重载通过，耐久结果待后续独立封存。当前提交只完成打包修复与组件身份绑定，不授予性能或重载通过。

## 2026-11-23T22:01:12.6182010+08:00 — 同步受保护 main 的已压缩历史

PR #4 因 main 已经 squash 合入历史测试整理而显示冲突。合并 origin/main，逐项比较四个冲突文件；保留本分支后续 Windows CI 分步失败传播修复、更新后的历史脚本目录、reload waiter 测试说明和全部 walkthrough，main 的测试整理已包含在现有分支。未修改运行中观察器、产品源码或冻结验收规则。执行历史索引校验和完整工具回归后形成合并提交，并按约定自动 push。


## 2026-11-23T23:08:07.1009065+08:00 — 完成 NF265 20 次连续重载并准备 0.4.8 预发布

精确候选 920c1f833b6f173c7443ff5956493b779acfeceb293fa640817a459985db3f5b 在 NeoForge21.1.265、官方MTR beta.2、全16包、3072/512MiB、G1、observer1.0.3 的同一真实 JVM71724 完成连续epoch3–22共20轮，baseline2属于先前输入校准。主consumer1199样本中482有效、717加载期无效/过期样本全部保留，status reloads_verified、passed true、最长连续20。19个原ready双时钟稳定60秒；独立post20十四样本全通过，重放65.0032075/64.7949559秒。recorder2836次正常停止关闭句柄，原生AltF4保存退出，parent-owned实际wait exit0。最终19个mods/packs匹配原plan，213901766bytes完整JFR实际summary exit0，SHA e04b321266d981eda7bf9b5ddba1e1112133dd512e90aa2ed7a6b3433db51eb7。没有OOM和未归因模型错误，官方空rail诊断逐次归因，账户属性网络错误原样保留。

engineering-056/nf265-reload20保留40个选定record闭包、所有literal input-attempt及journal、consumer流、19个ready、终态和冻结reader；607个payload逐项hash后 canonical离线重放实际成功。初始化缺文件与IME首键未触发的旧cohort另存98份选定原件zip，明确该初步失败选集不构成完整回放、不计入20。未改产品Java、运行时规则或旧失败证据。README/BUILDING/验收与support刷新为0.4.8且默认NF265，248仅历史源构建。原整客户端性能门槛仍未通过，本次按用户继续验证发布授权作有范围说明的development pre-release；不宣称全局性能收益、全部玩法或两小时路线通过。

682份历史脚本和11样例校验、354工具测试全通过（51.005s）；NF265 releaseBundle/verifyNeutralProbe成功。仅选择NF265的新鲜发行资产目录经checksums及verify-assets通过，包内JAR逐字节等于真实游戏候选，observer/probe均未包含。最终提交推送后等待PR必需CI，再经保护main合入和v0.4.8标签工作流发布，不绕过检查。

封存提交前 Git whitespace 校验识别 .bin 中的原始MTR日志ASCII横幅尾空格；沿用既有证据目录规则将新056路径的.bin标为binary，完整保留原始字节与hash，未清理或重写日志。

## 2026-11-24T23:52:56.2899310+08:00 — 编写 Memory Saver 技术原理与全阶段对照试验文档

新增中文综合技术文档 `docs/TECHNICAL_PRINCIPLES.md`，并在 `README.md` 补充对应索引链接；未改动任何产品 Java 源码、历史 `TECHNICAL.md` 归档或既有封存 `evidence/` 证据载荷。

文档基于已核验的源码、`config/` 实验配置与 `evidence/`/`experiments/`/`performance/`/`compatibility/` 原始封存记录整理，涵盖三部分核心内容：（1）`0.4.8` 五层技术原理（`CompatibilityPlugin`/`BinaryFingerprint` 精确二进制门禁与 19 处 Mixin 注入矩阵、`GenerationWorkCache` L1/L2 两级单飞与无环异常保留、`SnapshotResourceProvider`/`ResourceTextSnapshot`/`Utf16TextSnapshot`/`ResourceTextDigest` 单遍边写边算哈希流式快照与 `BoundedTextCache`/`TextWorkspace`、`PackedVertices`/`DisplayRetention`/`VehicleJsonCache`、以及 `Performance v6` ABI/生命周期差异与 JVM 参数边界）；（2）三套受控配对试验协议（48-JVM 源码协议、48-JVM 整客户端冻结协议、12-JVM NF248 实用 Spark 验证）、中性观察器 1.0.3 与 `native-invalid-model` 逐次实时归因、非参数精确二项符号检验置信区间与事后 Tukey/留一对敏感性分析设计；（3）自 `v0.1.1` 至 `0.4.8` 全部对照试验、负对照与耐久结果的完整实测数据，忠实保留 `v0.1.2`/`v0.2.3`/`v0.2.4`/`v0.2.5` 否决记录、`2026-11-05` v6 8 GiB OOM 剖析、`0.4.2` 48-JVM 源码协议 `inconclusive`、`0.4.4`/`0.4.5`/`0.4.6`/`0.4.7`/`0.4.8` 错包与 64 MiB 负对照、第 4 次与初版第 7 次重载 OOM、3 次两小时路线失败、`engineering-054` 12-JVM 实用 Spark 验证不通过及并发宿主机负载敏感性、以及 `engineering-055`/`056` 单遍摘要优化微基准（NF265 线程 CPU −19.237% / 耗时 −19.371%）和 NF265 20 次连续全包重载封存。

完成最终文本校验：186 处相对路径链接零缺失、`git diff --check` 无空白错误、Mermaid 语法与 LaTeX `$` 转义检查通过；并重新执行 `minecraft_testkit verify`（682 份历史脚本、2 组数据集、11 样例）与 `minecraft_testkit test`（354 项工具测试）验证通过，随后提交至 `codex/standalone` 并推送 `origin`。

## 2026-11-25T00:29:40.8767742+08:00 — 重构 TECHNICAL_PRINCIPLES.md 为面向开发者与社区审计的参考文档

按后续可读性与展示需求，在原地将 `docs/TECHNICAL_PRINCIPLES.md` 重构为面向开发者上手和社区审计的文档结构（共 585 行、纯 LF 换行），未修改任何产品 Java 源码、`README.md`、历史 `TECHNICAL.md` 或既有 `evidence/` 载荷：

- **开篇直出核心进步**：新增“一眼看懂：我们实现了多大进步”总览与 10 项 Before→After 对比表（Java 堆上限由 `8 GiB` / v6 `8 GiB` 165 Full GC OOM 降至 `3 GiB`、活跃 `StoredVertexData` 由 `79,359,867` 清零、`StoredMatrixTransformations` 由 `2,494,194` 降至 `2,234`、核心 Gson 浅堆由 `385.75 MB` 降至 `99.87 MB`、文本缓存收敛为 `96 MiB` LRU、16M 大文本哈希分配降低 `99.898%–99.981%`、L1 路径优先 48-JVM A/B 分配 `−62.38%`/耗时 `−71.31%`、单遍快照摘要 NF265 线程 CPU `−19.24%`、3 GiB 连续 20/20 次全 16 包 F3+T 重载及强杀零残留/错包退出码 1），并在首屏高亮展示当前“已获证 vs 未通过/待关闭”真实边界以及按读者角色直达导航。
- **开发者速查与大表折叠**：将 19 处 Mixin 矩阵、14 轮历史消融表、`engineering-054` 12 试次原始表与全版本 64 位 SHA-256 附录整理进结构化速查表与 `<details>` 折叠块（保持 CommonMark/VitePress 空行兼容、移除易歧义的中文锚点与 Mermaid `<br>`/`&` 简写）。
- **社区自检与离线复现**：第 6 节提供经源码核实的本地 `./gradlew.bat test`/`build`、`minecraft_testkit verify/test`、`evidence/` 只读或 `.cache/` 离线 `verify_sealed.py` 重放、`client_outlier_analysis.py`、`SparkProfileExport.java` 命令以及 6 步审计核对清单。

校验结果：`docs/TECHNICAL_PRINCIPLES.md` 133 处相对链接零缺失、零未转义 `$` 与 Mermaid 语法错误；`evidence/engineering-056/nf265-reload20/verify_sealed.py` 离线复放通过（20 次重载、607 项载荷）；在最终文本修改后复验 `git diff --check` 无错误，且 `minecraft_testkit verify`（682 份历史脚本、2 组数据集、11 样例）与 `minecraft_testkit test`（354 项工具测试）均全部通过。

## 2026-11-25T20:42:23.8673467+08:00 — 将 TECHNICAL_PRINCIPLES.md 语言风格调整为常规项目开发文档风格

根据用户要求，在保留全部实验数据、技术细节、源码/证据链接及开篇核心进展展示的前提下，调整 `docs/TECHNICAL_PRINCIPLES.md`（共 578 行、纯 LF 换行）的章节标题、说明措辞与标注风格，使其与仓库内 `README.md`、`docs/RUNTIME_DESIGN.md` 等常规工程开发文档保持一致的平实客观语气，同时不修改任何产品源码、既有证据或 `README.md`。

校验结果：`docs/TECHNICAL_PRINCIPLES.md` 136 处相对路径链接零缺失、零未转义 `$`、零 Mermaid 语法问题、零全角感叹号；提交前将在最终文档修改后复验 `git diff --check`、`evidence/engineering-056/nf265-reload20/verify_sealed.py`、`minecraft_testkit verify` 与 `minecraft_testkit test`。

## 2026-11-25T20:48:05.8972547+08:00 — 将 TECHNICAL_PRINCIPLES.md 聚焦至官方 MTR 4.1.0-beta.2 与 Memory Saver 主线

按用户要求精简定制版 `Performance v6` 相关展开内容（仅在架构注记、构建目标注记、`5.1` 附注、P2 待办表及 SHA-256 附录末尾保留简要说明），使 [TECHNICAL_PRINCIPLES.md](docs/TECHNICAL_PRINCIPLES.md)（共 566 行、纯 LF 换行）全文围绕官方 **MTR `4.1.0-beta.2` + Memory Saver** 的技术原理、四层主架构（面向官方目标的 18 项 Mixin/Accessor）、13 轮演进历史（`v0.1.1 -> v0.3.0`）以及 `0.4.x` 至 `0.4.8` 对照试验和 `20/20` 次重载耐久展开；未修改任何产品 Java 源码、`README.md` 或既有 `evidence/` 证据载荷。

校验结果：`docs/TECHNICAL_PRINCIPLES.md` 136 处相对路径链接零缺失、零未转义 `$`、零 Mermaid 语法问题、零 `<details>` 空行缺失、零全角感叹号；提交前将在最终文档修改后运行 `git diff --check`、`evidence/engineering-056/nf265-reload20/verify_sealed.py`、`minecraft_testkit verify` 与 `minecraft_testkit test`。

## 2026-11-25T21:10:05.5835215+08:00 — 制作中英双语 GitHub README 与重写 0.4.8 Release Notes

按用户确认方案（英文主 `README.md` + 中文 `README.zh-CN.md` 互跳、中英双语 `v0.4.8` Release Notes、同步更新线上 GitHub Release `v0.4.8` 并提交合并到 `main` 的 PR），新增或重写以下文档（均为纯 LF 换行，未修改产品源码、构建脚本或既有 `evidence/` 载荷）：

- [README.md](README.md)（126 行）与 [README.zh-CN.md](README.zh-CN.md)（126 行）：顶部提供中英文切换与 `pack.png` 图标，突出面向官方 **MTR `4.1.0-beta.2` + Memory Saver (`official-nf265`)** 的核心定量进展（`8 GiB -> 3 GiB` 堆上限、`79,359,867 -> 0` `StoredVertexData`、`2,494,194 -> 2,234` 非展示变换、`385.75 -> 99.87 MB` Gson 浅堆、`96 MiB` LRU、单遍摘要 `-19.24% CPU / -19.37%` 耗时、`3 GiB` 连续 `20/20` 次重载、强杀零残留与错包退出码 `1`），同步明确当前已验证项与未通过/待关闭整客户端性能及 P1 门禁，提供安装回退、四层架构与本地构建/离线校验命令；定制版 `Performance v6` 仅作简要历史注记。
- [docs/releases/v0.4.8.md](docs/releases/v0.4.8.md)（86 行）：中英双语编写 `v0.4.8`（`official-nf265` 开发预发布）发布说明，完整覆盖 `.bbmodel`/`.obj`/`.mtl` 流式读取与单遍摘要更新、106 项 Java / 354 项 Python / 69 项实机 / 20 次重载验证结果、未关闭整客户端性能与 P1 边界、`mtr-memory-saver-official-nf265-0.4.8.zip` / `.jar` / 官方 MTR `4.1.0-beta.2` 的精确 SHA-256 及实机证据链接。

校验结果：三份新增/重写文档相对路径与 `main` 仓库路径均零缺失、零未转义 `$`、零全角感叹号；提交前将在最终编辑后运行 `git diff --check`、`evidence/engineering-056/nf265-reload20/verify_sealed.py`、`minecraft_testkit verify` 与 `minecraft_testkit test`，随后提交推送、更新 GitHub Release `v0.4.8` 并创建合入 `main` 的 PR。

## 2026-11-28T12:51:27.6621350+08:00 — 补充“仅装官方 MTR 4.1.0-beta.2 vs 安装 Memory Saver”关键内存对比

按用户需求，先通过 `git merge origin/main --no-edit` 同步 `codex/standalone` 与 PR `#5` 已合入的 `main` 基线（消除后续 PR 冲突），随后从已封存证据核实并提取“仅装官方 MTR `4.1.0-beta.2`（不装 Memory Saver）”与“官方 MTR `4.1.0-beta.2` + Memory Saver（`v0.3.0` 同夹具对照及 `0.4.8` 原生目录 16 包）”的完整实测数据，同步更新以下四份文档（未修改任何产品 Java 源码或既有 `evidence/` 载荷）：

- [README.md](README.md) 与 [README.zh-CN.md](README.zh-CN.md)：在成效总览首屏补充中英双语《仅装官方 MTR `4.1.0-beta.2` vs 安装 Memory Saver 内存占用对比》三列表，并更新分项表首行 `-Xmx` 基线与口径说明。
- [docs/TECHNICAL_PRINCIPLES.md](docs/TECHNICAL_PRINCIPLES.md)：在概览章节、“核心指标变化”表、“版本演进概览”流程图以及第 5.1 节补充仅装官方 `4.1.0-beta.2` 的 `> 12 GiB` OOM（崩溃前堆冲顶 `11.98 GiB`、部分加载直方图 `9.87 GiB` 浅堆含 `76.64M` `StoredVertexData` + `75.31M` `Color`）与 `v0.3.0` / `0.4.8`（`3 GiB` `-Xmx`、`0` `StoredVertexData`、稳态 `4.25–4.31 GiB` WS / `4.46–4.47 GiB` Private、`20/20` 次重载中位 `2.346 GiB` 堆 / `4.394 GiB` WS / `4.870 GiB` Private）对照。
- [docs/releases/v0.4.8.md](docs/releases/v0.4.8.md)：在中英双语部分分别补充该对比表及 GitHub 主分支证据链接，随后同步更新线上 GitHub Release `v0.4.8` 并提交 PR 至 `main`。

全部实测数值均逐项核对自已封存产物：[without-companion-live-heap.txt](evidence/without-companion-live-heap.txt)、[HISTORY.md](docs/HISTORY.md)、[neoforge-v030-acceptance.json](evidence/neoforge-v030-acceptance.json)、[engineering-054/practical-spark/assessment.json](evidence/engineering-054/practical-spark/assessment.json) 与 [engineering-056/nf265-reload20/observer/samples.jsonl](evidence/engineering-056/nf265-reload20/observer/samples.jsonl)，并如实保留无伴侣基线采自 Fabric `0.20.1` 旧 16 包且未单独采 OS 私有提交的口径边界。

## 2026-11-29T22:49:25.5340958+08:00 — 重排中英双语 README 为“效果优先 + 用户→社区→开发者”结构

按用户要求调整 [README.md](README.md) 与 [README.zh-CN.md](README.zh-CN.md) 篇幅与受众分层结构，突出实测效果并依次服务最终玩家、社区审计者与开发者（未改动 `docs/TECHNICAL_PRINCIPLES.md`、`docs/releases/v0.4.8.md`、产品源码或既有 `evidence/` 载荷）：

1. **首屏直接呈现核心效果（面向玩家）**：保留简明定位说明，并在顶部加入四行《At a Glance / 效果一览》摘要表（`12 GiB OOM -> 3 GiB` 堆上限降 `75%+`、`3 GiB` 下连续 `20/20` 次 `F3+T` 热重载零 OOM、`11.98 GiB` 冲顶 -> `2.30–2.35 GiB` 稳态堆与约 `4.25–5.86 GiB` Windows 进程占用、`76.64M -> 0` 顶点对象且画质与玩法无损），随后给出面向玩家的 `official-nf265` 三步安装指南、依赖校验表及无损回退说明。
2. **中段展示完整数据与核验边界（面向社区）**：集中保留“仅装官方 MTR `4.1.0-beta.2` vs 加装 Memory Saver `v0.3.0` / `0.4.8`”三列全量对照表、9 项分阶段优化明细、诚实的“已验证通过 vs 待关闭/未认证边界”及 `evidence/engineering-056/nf265-reload20/verify_sealed.py` 离线加密重放入口。
3. **末段汇集架构、构建与仓库文档索引（面向开发者）**：归置四层架构与 18 项 Mixin 概览、Java 21/Gradle/Python 测试命令、目录结构与全仓库文档索引（`Performance v6` 继续仅作简要暂停状态说明）。

## 2026-11-30T10:43:09.9553657+08:00 — 构建并验证正式发布版 v0.4.9（元数据、打包校验、游戏内实拍截图与发布流程）

按用户要求完成正式发布版 **`0.4.9`**（`official-nf265`）的全流程工程准备与实机取证，尚未绕过任何受保护分支或标签规则：

- **版本与模组信息升级**：将 [gradle.properties](gradle.properties) 升至 `0.4.9`；保留 [pack.png](src/main/resources/pack.png)（`512x512` RGBA，SHA-256 `9b9f413f5e6d0350be08e2460b1b9cbe84e317143976b4b1b13208d09ffac8a7`）不变，并在 [build.gradle](build.gradle)（`neoforge.mods.toml` 的 `issueTrackerURL`、`displayURL`、多行 `description` 与 `bundleReadme`）、[delivery-support.md](docs/templates/delivery-support.md) 以及 [en_us.json](src/main/resources/assets/mtr_memory_sharing/lang/en_us.json) / [zh_cn.json](src/main/resources/assets/mtr_memory_sharing/lang/zh_cn.json) 更新面向正式发布的中英文描述；更新 [.github/workflows/release.yml](.github/workflows/release.yml) 使正式标签以 `--latest` 发布正式 Release 并优先采用 `docs/releases/<tag>.md`。
- **0.4.9 构建、实机 69 项打包验证与错包拦截**：JDK 21 构建产物 `mtr-memory-saver-official-nf265-0.4.9.jar`（`343,170` B，SHA-256 `3239b9395719da0dc8fd75b13584a7f410b880a6f27bb698af1af5e984c07c08`），106 项 Java 回归与 `verifyRelease`/`verifyNeutralProbe` 通过。独立隔离客户端完成 `faults`（PID `27448`，退出码 `0`，24 生命周期 + 18 严格资源 + 27 OBJ 共 69 项通过，工作区归零，JFR 可读）与 `mismatch`（PID `3344`，退出码 `1`，注册前 `MixinInitialisationError` 拒绝，JFR 可读），证据归档至 [engineering-057/nf265-packaged](evidence/engineering-057/nf265-packaged/README.md) 并注册至 [delivery-evidence.json](config/delivery-evidence.json)（`assessmentSha256` `0b1f0455d027b2628d66f9ce5edc519b71620dc2a7ab7ccee9127d55697778e8`）；`releaseBundle` 包内 `docs/VALIDATION.json` 验证为 `verified-packaged-scope` 并通过 `tools/ci.py verify-assets`。
- **游戏内实拍截图与文档/Release Notes 更新**：经隔离桌面同源进程 `F2` 实拍采得 3 张 `0.4.9` 证据截图并归档于 [engineering-057/screenshots](evidence/engineering-057/screenshots/README.md)：无探针 NeoForge Mods 详情页 [v049-mods-screen.png](evidence/engineering-057/screenshots/v049-mods-screen.png)（PID `3872`，exit `0`）、全 16 包 `-Xmx3072M` `F3` 画面 [v049-ingame-f3-3gb.png](evidence/engineering-057/screenshots/v049-ingame-f3-3gb.png)（PID `5932`，exit `0`，1,092 声明 / 1,091 ID，采样堆 `2.07 GiB`）及干净 `F1` 双车编组实景 [v049-ingame-train.png](evidence/engineering-057/screenshots/v049-ingame-train.png)（PID `31244`，exit `0`，采样堆 `2.65 GiB`）。编写双语 [v0.4.9.md](docs/releases/v0.4.9.md)，同步更新 [README.md](README.md)、[README.zh-CN.md](README.zh-CN.md)、[SUPPORT.md](docs/SUPPORT.md) 与 [CI_CD.md](docs/CI_CD.md)；如实注明运行时 `src/` 代码沿用已在 `0.4.8` 完成 20 次重载验证的基线，以及 48-JVM 性能/两小时路线/全目录玩法仍为独立待关闭门禁。


## 2026-11-30T19:11:04+08:00 (UTC+08:00) — 将 Python 源码移至工具分支

清理主分支中的 750 个 Python 路径。python-debugging-tools 的提交 81b07ade0d0c2ce1fff1ff2d83f39599707db69b 保留相同的仓库路径和 Git 对象，提供逐文件清单。Gradle 构建继续使用主分支源和配置。构建、Python 回归及发布校验的相关步骤通过共用 action 将固定版本的 Python 文件恢复到临时 runner 的索引和工作区，保留历史清单所需的跟踪语义。更新双语首页及开发文档指向工具工作树。

在验证工作树移除全部 750 个路径后执行实际恢复命令，确认恢复后的 Git 变化为零。核对了 682 个历史脚本、11 个测试样例、354 项 Python 回归、官方 NF265 构建矩阵、v0.4.9 发布引用守卫及 20 次重载历史证据离线复核。此次调整通过常规 CI 和受保护 main 的 PR 交付。

## 2026-12-01T00:55:04.280760+08:00 — 规范产物命名为 mtr-memory-saver-版本号-mtr版本号-mc版本号-加载器版本号 并接入分离工具分支

按用户要求将发行产物与独立 JAR 命名规范统一为 `mtr-memory-saver-<version>-mtr<mtrVersion>-mc<mcVersion>-<loader><loaderVersion>`（本次 `0.4.9` `official-nf265` 对应为 `mtr-memory-saver-0.4.9-mtr4.1.0-beta.2-mc1.21.1-neoforge21.1.265`），并与主分支已合入的 `python-debugging-tools` 拆分结构保持一致：

- 将更新后的 `tools/ci.py` 与 `tests/test_ci.py` 推送至 `python-debugging-tools` 分支（提交 `550db7219bee9f16aefc0a9c752224b53c2e3b01`，全量 `682` 索引校验与 `354` 项 Python 测试通过），并在本分支更新 [.github/python-tools-revision](.github/python-tools-revision) 引用的固定提交 ID。
- 修改 [build.gradle](build.gradle)（统一 `jar`、`buildManifest`、`verifyRelease`、`bundleReadme`、`releaseBundle`、`probeJar`/`probeManifest` 命名并新增 `releaseJar` 任务将独立 `.jar` 复制至 `build/releases/`）与 [.github/workflows/build.yml](.github/workflows/build.yml)（保留 `restore-python-tools` 并产出上传 `.zip`、`.jar` 与各自 `.sha256`）；编译产出的 JAR 字节与 SHA-256 保持不变（`3239b9395719da0dc8fd75b13584a7f410b880a6f27bb698af1af5e984c07c08`）。
- 同步更新 [README.md](README.md)、[README.zh-CN.md](README.zh-CN.md)、[v0.4.9.md](docs/releases/v0.4.9.md) 与 [CI_CD.md](docs/CI_CD.md)，通过 CI 后随 PR 合入 `main` 并刷新线上 `v0.4.9` 附件与官网下载链接。

## 2026-12-01T13:33:00+08:00 — 更换新版 pack.png 图标、重跑 0.4.9 打包验证（engineering-058）并同步 Release 与官网

按用户要求更换包内与品牌展示所用的像素内存条图标：

- **源图与 `pack.png` 更新**：将用户提供的 `512x512` 像素风 `MTR` 内存条 + `CM` 角标图像保存为无损 PNG [artwork/pack-icon-source.png](artwork/pack-icon-source.png)（`528,508` B，SHA-256 `27c78cb6b5f13c0f996712bfbedeba87360906856edb2c9173093497c1c378e7`），经 `tools/render_pack_icon.py` 生成 [src/main/resources/pack.png](src/main/resources/pack.png)（`512x512` RGBA PNG，`608,900` B，SHA-256 `bff0021a4d8982abd4a98cf952edfba4670fd8f30ceea43f90f5754b8a9597a8`），更新 [artwork/README.md](artwork/README.md) 并同步替换官网 `public/images/mod/logo.png`。
- **重构建与 `engineering-058` 实机打包校验**：在基于 `origin/main` 的干净工作树使用 JDK 21 完成 `clean test jar buildManifest verifyRelease probeJar probeManifest -Ptarget=official-nf265`，新产物 `mtr-memory-saver-0.4.9-mtr4.1.0-beta.2-mc1.21.1-neoforge21.1.265.jar`（`708,922` B，SHA-256 `3d2a1407745085a5646f0765b38f66442fdb56be2d22b7e366b7ab6407e8e34c`）内嵌新版 `pack.png`（`bff0021a...`）。随后在独立隔离客户端完成 `faults`（PID `33896`，退出码 `0`，24 生命周期 + 18 严格资源 + 27 OBJ 共 `69` 项检查全通过，工作区归零，JFR `9f0707cb...` 可读）与 `mismatch`（PID `15276`，退出码 `1`，注册前 `MixinInitialisationError` 拦截，JFR `6e935015...` 可读），归档于 [evidence/engineering-058/nf265-packaged](evidence/engineering-058/nf265-packaged/README.md)（`assessment.json` SHA-256 `497cf6d8b8574a687300c587c6abdbf2ec7966d83b5e43c3d7a3433a9600f2a2`）并更新 [config/delivery-evidence.json](config/delivery-evidence.json)。`releaseBundle`、`releaseJar`、`verifyRelease`、`verifyNeutralProbe` 与 `tools/ci.py verify-assets` 均通过（ZIP `709,278` B，SHA-256 `f3593ba7b6a04ed113ae9214d6b8d6bb255f3dde7a0aa898f5ded197126fa4bd`，`docs/VALIDATION.json` 为 `verified-packaged-scope`）。
- **Mods 页面重采说明与文档同步**：尝试在无交互会话采集新版 Mods 页面 `F2` 截图因系统前台焦点不可用（`fg=0`）而如实停止且未造假，保留 [evidence/engineering-057/screenshots](evidence/engineering-057/screenshots/README.md) 同源码换标前截图并明确标注；同步更新 [README.md](README.md)、[README.zh-CN.md](README.zh-CN.md)、[SUPPORT.md](docs/SUPPORT.md) 与 [v0.4.9.md](docs/releases/v0.4.9.md)。

## 2026-12-03T20:35:00+08:00 — 准备 0.4.10 跨加载器候选版

- `official-nf265` 继续以 NeoForge `21.1.265` 构建，产品依赖声明放宽为 `[21.1.265,21.2)`，同时保持 Minecraft `1.21.1` 与官方 MTR 二进制指纹校验。Maven 版本解析实测接受 `21.1.265` 至 `21.1.268`。
- 新增 `official-fabric` 构建，以 Fabric Loader `0.20.1`、Fabric API `0.116.17+1.21.1` 和对应的官方 MTR `4.1.0-beta.2` 为验收配置。Gradle 9.5.1 与 Fabric Loom 1.16.3 负责 remap。共用 Mixin 按调用目标和命中数匹配各加载器生成的 lambda，保留精确的 MTR JAR 校验。同步沿用主分支 0.4.9 最新图标及其封存证据。
- 两个平台各通过 106 项 Java 回归，NeoForge 的独立观察器另通过 27 项，Python 全套通过 359 项。NeoForge 的同一产物在 `21.1.265` 和 `21.1.268` 各通过 69 项实机检查，退出码均为 0。`21.1.265` 的错包进程在注册前退出 1。Fabric 实机通过同样的 69 项。证据按产物 SHA-256 记录。
- NeoForge 3 GiB 实例加载全部 16 包并进入测试存档，观察到 1,092 个车辆声明与 1,091 个不同 ID。外部和 JVM 两个时钟均连续稳定超过 60 秒。窗口控制超时后另外准备只随验收探针打包的 Minecraft 资源重载、截图和退出请求。其回执与实际键盘 `F3+T` 验收分别记录。

## 2026-12-03T20:49:41+08:00 — 绑定 Fabric 打包验收并修复 Windows CI 路径夹具

Fabric 在等待加载遮罩消失后重新运行同一套实机用例，24 项生命周期、18 项资源、27 项 OBJ 均通过。候选 JAR 字节未变化。独立错包进程使用 Fabric Loader 的无界面选项，保留真实的注册前退出码 1。两份关闭后的 JFR 均可读。将 Fabric 加入 0.4.10 发行矩阵并绑定 [打包验收](evidence/engineering-059/fabric-1.21.1/assessment.json)。

Windows Actions 在短路径别名下运行 `%TEMP%`。验收日志测试夹具现在生成与生产启动器一致的规范 `file:` URI，本机用目录联接复现并通过目标用例，日志完整性约束沿用原规则。

## 2026-12-03T21:06:00+08:00 — 记录 Minecraft 1.21.4 兼容性与 NeoForge 重载

用当前 0.4.10 共用源码构建 Minecraft 1.21.4 的独立测试产物。官方 MTR 4.1.0-beta.2 分别在 NeoForge 21.4.161 和 Fabric Loader 0.20.1 + Fabric API 0.119.4+1.21.4 通过 69 项用例并退出 0。两个同版本错包均在资源重载前退出 1，四份 JFR 可读。兼容性测试使用基础夹具和 46 号资源包格式，23 个缺失的原版音频文件及测试边界见 [1.21.4 验证](evidence/engineering-059/minecraft-1.21.4/README.md)。发行矩阵保留两个 Minecraft 1.21.1 目标。

另保存 NeoForge 21.1.265 全 16 包在 3 GiB 下的三次原生引擎重载，逐轮匹配 MTR 渲染线程回执及双时钟至少 60 秒稳定观测。为给 Fabric 的连续验收释放本机资源，NeoForge 观察器在三轮后停止。已发出的下一轮完成后，客户端正常保存退出，最终 JFR 可读。发布候选包的独立 JAR、ZIP 与校验和均通过资产验证，Windows 和 Linux 的候选 CI 均通过。

## 2026-12-03T21:07:14+08:00 — 准备供主分支审查的 0.4.10 提交

从当前发布基线创建独立分支，保留主分支的 Python 工具恢复流程。CI 固定到已验证的工具提交，发行矩阵包含 Minecraft 1.21.1 的两个候选产物。

## 2026-12-03T21:19:44+08:00 — 按构建目标解析 Gradle 加载器插件

发布分支 Ubuntu NeoForge 作业在解析 Fabric Loom 时连续两次失败。Gradle 即使在 `apply false` 下也会提前解析插件。现在由目标矩阵在 settings 阶段建立单个插件别名，NeoForge 只解析 ModDevGradle，Fabric 才加载 Loom 及探针重映射任务类型。Windows 上对两个目标重新执行打包、Java 回归和探针任务，两个产品 JAR 的 SHA-256 都与实机记录一致。

## 2026-12-03T21:58:13+08:00 — 封存 Fabric 1.21.1 的 20 次全包引擎重载

Fabric 1.21.1 的 0.4.10 正式候选在 PID 51076、3 GiB 堆与同一批 16 包下完成 20/20 次 Minecraft 原生资源重载，对应 MTR epoch 2–21。全程每轮有 1,092 个声明、1,091 个不同车辆 ID。外部和 Java 最短稳定区间分别为 60.047 秒和 60.001 秒。独立复放校验 21 份日志捕获、20 对原生回执、每轮稳定样本及关闭后仍匹配的模组与资源包指纹。JVM 正常保存退出 0，157,747,955 字节 JFR 可读。

由于窗口控制超时，验收探针调用 `Minecraft.reloadResourcePacks()`，键盘 `F3+T` 单独保留为待验证触发方式。程序化重载的证据见 [Fabric 重载复核](evidence/engineering-059/fabric-1.21.1/engine-reloads-validation.json)。候选构建的 Windows 和 Ubuntu 门禁均已通过。

## 2026-12-04T17:35:49+08:00 — 同步 0.4.10 的发布入口

发布前核对候选提交 `1a516e4` 的 Linux 和 Windows CI、两个正式目标以及本地发布资产的 SHA-256。将中英文首页的安装入口切换至 0.4.10，分别列明 NeoForge 和 Fabric 的依赖，更新支持文档中的当前版本。0.4.9 的实测数据继续按原版本保留。

## 2026-12-04T17:39:23+08:00 — 固定正式发布页的说明链接

将 0.4.10 发布说明中的十个证据和安装链接固定到相同版本标签，并核对对应文件都存在于候选树。GitHub Release 复用这份 Markdown。

## 2026-12-06T12:08:28+08:00 (UTC+08:00)

整理 v0.4.10 的 GitHub 发布说明，按加载器列出 JAR、ZIP 和各自的 SHA-256。
校验现有八个附件的 ID、原始文件名、长度和摘要，确认 ZIP 内的 JAR 与独立
下载一致。保留原文件名，说明 ZIP 的安装文档用途与 GitHub 自动生成的源码归档。

为 Minecraft 1.21.4 准备独立的兼容性预发行说明，沿用 0.4.10 的完整文件命名
格式。两个发布附件使用打包实测通过的原始字节，随附各自的 SHA-256。
证据记录中的 Fabric 和 NeoForge 构建分别通过基础夹具的 69 项检查及误配
拒绝测试。说明中列出安装版本和实测范围，并与 1.21.1 正式版互相链接。

## 2026-12-06T17:13:46+08:00 (UTC+08:00)

将 Memory Saver 的默认实机验收简化为原版 MTR 与加装 Memory Saver 两组。
从同一存档快照建立独立实例，固定同一套 16 个资源包、加载顺序和 Java 堆上限。
能运行的每组做 10 次完整重载。记录启动与重载结果，在可比的阶段记录内存，
遇到 OOM 保留失败点和完成次数。路线耐久、采样和长试验作为专项诊断。

同步更新验收文档、协作约定、支持说明与工具示例。检查相对链接、差异空白和
固定版本观察器的重载命令参数。历史实测、发布记录、产品代码及 CI 配置保持原样。

## 2026-12-06T17:14:53+08:00 (UTC+08:00)

明确对照保留相同的客户端配置。默认流程按 Minecraft 完成的完整资源重载计数，
F3+T 只是触发方式之一。核对修改后的验收正文与差异空白。

## 2026-12-07T15:00:15+08:00 (UTC+08:00)

整理 v0.4.10 正式发布附件，保留 Minecraft 1.21.1 和 1.21.4 的 Fabric / NeoForge
四个最低加载器版本带 + 的 JAR 和对应校验文件。移除原始严格版、旧 custom-mtr
命名及 ZIP 附件。整理前下载全 20 个附件并按 GitHub 摘要和大小核对，同时核对
四套保留文件的校验内容。同步更新中英文首页和发行说明，保留原始实测的产物归属。

## 2026-12-07T15:01:36+08:00 (UTC+08:00)

移除中英文首页残留的旧文件名和严格指纹说明。下载表统一列出实际加载器要求。

## 2026-12-26T16:23:05+08:00 (UTC+08:00) — 0.5.0 资源注册与窗口响应

反馈中扩大文本缓存后命中次数没有增加，渲染线程仍在反复压缩和还原文本。
因此默认保留原始不可变 String，命中时直接复用。沿用 96 MiB 加权 LRU、
每码元两字节的保守计费、单飞和跨重载取消。保留 -Dmtr.memory.compressText=true
作为旧方案对照。未修改任何堆上限、读取许可、解析线程或工作区配置，1.21.1 仍为 3 GiB。
原文占用可能导致更早驱逐，因此保留命中、读取和旁路计数。

仅在渲染线程发起的注册期间，于缓存调用前按至少 100 ms 间隔处理 GLFW 事件，
限制回调重入并记录次数，可通过 -Dmtr.memory.disableEventPolling=true 关闭。
原生 ZIP 解压和模型注册仍可同步阻塞。未改动资源包、顶点渲染和跨包材质解析。

官方 NeoForge 21.1.265 构建及产物验证通过，108 项 Java 测试通过。
3 GiB 下以独立回放程序顺序读取本机 16 包的 6,658 个 OBJ、MTL、JSON 和 BBModel，
每项连续读取两次。默认模式 6,661 次源读取、6,655 次命中、6 次超限旁路，
0 次压缩尝试和解压，峰值计费 100,663,170 B。仓库新增的回放工具另用 52 文件
小包复查两种模式，校验值一致。相邻读取不能代表实际访问顺序和启动耗时。
按用户后续安排，完整测试延期，不作实机性能或稳定性结论。v6 验证继续暂停。

## 2026-12-26T20:51:09+08:00 (UTC+08:00) — 0.5.0 真机对照

按 3 GiB 原上限，在 NeoForge 21.1.265 和官方 MTR 4.1.0-beta.2 下复用相同的 16 包顺序和存档快照。初次监控误读 JVM 参数，弃用该次预跑并去掉自动终止逻辑。新实例 A2 启动时 Java 堆溢出，B2 仅增加 0.5.0，159.9 秒进入可操作世界，10/10 次完整资源重载通过，全维度保存并退出 0。重载至恢复可操作中位 156.6 秒。启动和十轮的 MTR 近似区间 701 次窗口采样中 1 次未响应，全观察区间仍有 21 次。未与旧版配对测速。记录[逐轮数据与测试边界](evidence/v0.5.0-nf265-20261226/README.md)，未修改产品代码或堆配置。

## 2026-12-26T22:43:37+08:00 (UTC+08:00) — 0.4.10 与 0.5.0 同条件真机对照

使用与 0.5.0 相同的 376 项共同输入、Java、3 GiB 堆上限和采集程序重跑官方 NeoForge 21.1.265 的 0.4.10 发布包。复核 0.5.0 原始摘要并统一计算两版数据。均完成 10/10 次重载，保存退出 0。启动从 201.9 秒降至 159.9 秒，未响应采样比例从 81.9% 降至 2.3%。重载中位数增加 3.0 秒，均值减少 4.4 秒，观察末堆中位数增加 106 MiB。记录[两版数据、采样时间轴和方法](evidence/v0.4.10-v0.5.0-nf265-20261226/README.md)。本次只增加测试证据，未修改模组或堆参数。

## 2026-12-26T23:38:33+08:00 (UTC+08:00) — 0.5.0 模型解析与大纹理峰值优化

保留 Java 21、3 GiB 堆上限、现有读取许可和文本预算。官方模型快照改用 64 KiB 分页，小文件不落盘。对大 OBJ 并行预读已解码快照与解析，超大 OBJ 单独限流，按组处理独立角点索引并分块压缩顶点。相邻注册校验模型、纹理、翻转、MTL 内容和所选显示部件，复用有权重上限的 CPU 模型源，重新创建车辆加载器。显示部件确定后才提交车辆 Blockbench 任务，避免缓存未使用的整套显示变换。

诊断轮在注册前峰值捕获到 SimpleTexture 上传。分批提交后 C4 的工作集峰值仍有 5715 MiB，C5 再对大型 MTR PNG 核对原始输入摘要、纹理参数和 GL 对象，保持分辨率，避免每轮重复解码上传。开关与限制见[版本说明](docs/releases/v0.5.0.md)。

测试交接给指定的 gpt-6-luna 后，修复真机发现的构造器匹配问题。已排除未进入世界和使用旧 JAR 的两次尝试。最终 official-nf265 离线构建 114 项测试通过，安装包 SHA-256 为 `740d062cf594b6a80cbcb9168dd0bdbafaa8bac1f9064204af000ae67c3b5288`。同快照和 16 个包的 C4、C5 各通过 10/10 次重载并保存退出。相对前次 0.5.0，C5 单次启动 159.882 → 146.011 秒，重载中位数 156.580 → 28.207 秒，总体标准差 25.068 → 1.149 秒，峰值工作集 5671 → 4925 MiB，观察末工作集中位数增加 61.5 MiB，重载未响应采样 20/821 → 4/216。保留[四组记录与适用范围](evidence/v0.5.0-pipeline-nf265-20261226/README.md)，未扩展到 v6 或换包、路线耐久验证。

## 2026-12-27T02:34:04+08:00 (UTC+08:00) — 0.5.0 首次加载与重载驻留优化

官方车辆的 Blockbench 文件仍完整校验，解析时跳过原生模型结构未读取的编辑器字段。将原生烘焙角点直接送入分列编码器，减少临时向量和整组顶点列表，限制复用缓冲区数量。C6 首次实测出现慢启动，单独采集 JFR 后定位到大型子部件数组映射逐次查重。C7 保留原生顺序、合并规则和结果类型，先用有序哈希表收集再批量构建。可用逻辑处理器至少 8 个、最大堆至少 3 GiB 时读取与 Blockbench 默认并发由 2 调至 3，超大 Blockbench 仅允许一个创建模型树。显式并发参数仍优先。

保留最大堆 3 GiB。上一轮网格估算权重达到最大堆 1/8、G1 使用默认空闲比例时，在注册期间临时调整进程级 MaxHeapFreeRatio，退出时恢复，便于自然 GC 归还空闲区域。未主动请求 GC。提供 `-Dmtr.memory.disableHeapTrim=true` 关闭选项。

gpt-6-luna 负责构建和真机测试。official-nf265 119 项测试通过，覆盖原生结构、跨块 6,168 顶点、子项顺序与合并、并发门槛及 G1 设置恢复。C6 与 C7 各完成 10/10 重载并正常退出。C5 相邻复测首次工具路径错误，已在新快照上改用绝对目录重跑。启动 137.269 → 99.709 秒。相对前次同条件 C5 完整十轮，重载中位数 28.207 → 24.142 秒，观察末工作集中位数 4676.5 → 4455 MiB，私有提交 4840 → 4639.5 MiB，观察末已用堆 2145 → 2275.5 MiB。10/10 次临时调整均已恢复。详见[实测与限制](evidence/v0.5.0-startup-nf265-20261227/README.md)。未测试 v6 或其他加载器。

## 2026-12-27T12:57:08+08:00 0.5.0 全版本构建与启动优化

- 将 MTR 4.0.5 的 Java 17 构建配置和 4.1.0-beta.2 的 Java 21 构建配置接回同一条流水线。1.20.1、1.20.4 为 Fabric / Forge，1.21.1、1.21.4 为 Fabric / NeoForge。用 tools/build-all.ps1 逐个清理构建目录并暂存校验后的包。原 CI 脚本可展开 Windows 与 Linux 共 16 个任务。未改最大堆。
- 4.0.5 保留原生统一索引，复用有界文本缓存和双缓冲 OBJ 预读。按组和材质逐个构建，避免同时保留所有子网格。4.1 保留并行加载、按角点解析和子部件烘焙优化。字节码检查发现 Fabric 与 NeoForge 合成方法编号不同，改用限定方法族并要求唯一转换调用。1.21.4 适配 ReloadableTexture 分块上传和探针元数据，解码前跳过相同大纹理的策略仅适用于 1.21.1。
- 本机分批验证 8 个目标，4 个旧版各 23 项、4 个新版各 121 项产品测试，全部构建通过。6 个非 Forge 目标构建验收探针，2 个 NeoForge 目标完成独立观察器验证。使用固定版本 tools/ci.py 的 checksums 与 verify_assets 核对全部发布文件，复查 Fabric 运行时映射。产物位于 dist/local/0.5.0/。本轮未新增真机性能数据，未打标签或发布。

## 2026-12-27T15:08:44+08:00 0.5.0 全版本三轮真机测试

- Luna 子代理串行运行 0335728 的 8 个正式 JAR。使用各版本原始存档副本和 16 包，保持历史最大堆。按用户要求，每组取一次有效启动和三轮重载，记录完成回执、静置后堆与进程内存、Windows 窗口未响应连续采样。没有修改产品代码和 JVM 上限。
- 8 组有效记录均正常退出。核对发布包 SHA-256、32 个阶段、24 次完整重载和有效窗口采样。1.21.1 NeoForge 重载波动最大。1.21.4 两组首轮前的采样中断均单列。1.21.1 Fabric 仅保留末轮堆快照。1.20.1 Fabric 排除一组无窗口和工作集数据的诊断后补测，1.20.4 Forge 首次进世界后铁傀儡更新崩溃，同条件重试通过。
- 见[汇总和异常说明](evidence/v0.5.0-matrix-20261227/README.md)及[逐轮数据](evidence/v0.5.0-matrix-20261227/rounds.csv)。原始日志仅在本机 .cache/luna 目录保留。

## 2026-12-27T15:09:03+08:00 支持矩阵索引

在 docs/SUPPORT.md 中区分本轮八目标三次重载与较早的单版本十轮结果，核实两个链接均指向已有报告。

## 2026-12-27T16:05:14+08:00 Forge 加载器范围

沿用现有 forgeRange 配置，1.20.1 放宽到 [47.4.28,48)，1.20.4 放宽到 [49.2.13,50)。保留原构建版本、最低版本及 Minecraft 精确版本约束，允许同一系列后续更新。同步支持文档。按用户要求跳过验证，未重新构建。

## 2026-12-27T21:37:11+08:00 接入 mc-publish

正式 GitHub Release 成功后复用已发布的独立 JAR。根据标签的发行矩阵为各平台分配独立任务，限定单个加载器和游戏版本，上传前核对 SHA-256。未配置的平台自动跳过，支持从 main 手动预览和单目标补发。v0.5.0 只读预览识别 8 个不同的 JAR、两个平台共 16 个候选任务，upload=false。未提供第三方令牌，未执行平台上传。

## 2026-12-27T21:54:03+08:00 Modrinth 项目 ID 兼容

兼容将 MODRINTH_ID 存为 Actions secret 的仓库。正式发布显式转交项目 ID，手动补发与自动分发均优先使用原变量。预览仅输出配置是否存在，任务矩阵不包含凭据。未上传外部平台文件。
