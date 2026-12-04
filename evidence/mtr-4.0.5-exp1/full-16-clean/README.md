# Clean-client comparison with 16 legacy resource packs

The follow-up fixes Java 21 and Fabric Loader across both stock clients and
checks whether the 8 GiB failure also occurs on Fabric.
[Stock Fabric follow-up](fabric-java21/README.md)

The experiment uses the existing 16 legacy archives from the historical v0.3.0
acceptance fixture. All three runtimes use the same ZIP bytes and load order.
The `[MTR4.1]` prefix is part of these filenames. The archives retain the legacy
resource descriptors. The Fabric clients explicitly accept pack format 34.
[Fixture catalogue](fixture-catalogue.json)

Stock A has the exact official MTR JAR, with Fabric API where Fabric requires
it. Treatment B adds the matching Memory Saver JAR. The launcher verifies the
whole `mods` inventory. All runs use a 512 MiB initial heap and 8 GiB maximum
heap on Windows 10 22H2. The measurement uses one clean start per arm at each
target. The clients use the same 1280×720 window and 60 FPS cap within each
pair. Minecraft's own log must list all 16 archives in order and report a
single completed set of MTR registration counts. NeoForge's log removes
Minecraft display color codes from one filename. The inventory check always
uses the original filename and SHA-256.

JFR and external Windows counters observe the game without a measurement
mod. The natural window starts 10 seconds after native registration and spans
at least 60 seconds. One diagnostic Full GC then provides a separate
retained-heap measurement, reported from the GC log. Windows private commit
and working set are separate views of process memory. The failed stock
NeoForge arm retains its loading samples and JFR. Its retry without external
packs has no usable settled sample for the full workload.

The first 1.20.4 candidate was staged but did not launch because the controls
digest included the instance directory in the official Log4j file URI.
The normalized comparison replays the original stock plan, command, and
controls digest from the surviving launch evidence. The fresh candidate's
normalized controls match that replay. Both actual input rosters were verified.

## Results

Both Fabric runtimes loaded all 16 packs in both arms. Within each Fabric pair,
MTR registered 2,541 vehicle declarations, 149 signs, 23 rails, 290 objects,
and one lift. Each cell gives stock → Memory Saver and the difference in MiB.
The Windows values are natural-window medians. Heap values were taken after
the diagnostic Full GC.

| Minecraft and loader | Working set | Private commit | Heap after Full GC |
| --- | ---: | ---: | ---: |
| 1.20.4 Fabric | 3,246.9 → 3,127.8 (−119.1) | 4,815.8 → 4,769.3 (−46.5) | 1,221 → 1,187 (−34) |
| 1.20.1 Fabric | 3,201.2 → 3,672.8 (+471.6) | 5,514.5 → 4,569.6 (−944.9) | 1,220 → 1,185 (−35) |

On Minecraft 1.21.1 with NeoForge 21.1.265 and MTR 4.1.0-beta.2, stock hit
`OutOfMemoryError: Java heap space` while loading the 16 packs and fell back
to a resource reload with no external packs. Its last pre-failure G1
compaction left 8,185 MiB used out of 8,192 MiB. Memory Saver 0.4.10 loaded
all 16 and registered 2,541 vehicle declarations, 142 signs, 23 rails, 290
objects, and one lift. Its natural-window medians were 5.393 GiB working set
and 5.566 GiB private commit. The diagnostic Full GC left 1,666 MiB used.

The NeoForge pair shows a startup-capacity difference at 8 GiB. The Fabric
pairs show smaller reductions in retained heap and different directions for
the two Windows counters. The comparison covers title-screen loading with
this fixture and one run per arm.

[Verified results](results.json) · [External samples](external-samples.csv)
