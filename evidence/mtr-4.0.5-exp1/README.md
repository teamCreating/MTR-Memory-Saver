# MTR 4.0.5 experiment evidence

The MTR 4.0.x experiment has been retired. This directory preserves the test
record. [Experiment summary](../../docs/EXPERIMENT_MTR_4_0_5.md)

The clean-client comparison against NeoForge uses the same 16 legacy archives
on every runtime. [Full 16-pack comparison](full-16-clean/README.md)

The [fixture catalogue](fixture-catalogue.json) records five original packs by
SHA-256. Each archive passes a full ZIP read. Its MTR descriptor parses as
standard JSON and the five descriptors declare 96 vehicles in total. The
native registry count includes the assets installed by MTR itself.

The [packaged audits](runtime-audits.json) record one Fabric 1.20.4 client and
two wrong-binary controls. On the positive client the legacy MTR lookup returned
the exact decoded text for a 10,816,718-code-unit BBModel and a 22,111,184-code-unit
OBJ. The second lookup for each matched the expected SHA-256, added one cache hit,
and triggered no additional read. The title snapshot records 519 declarations
and 518 distinct IDs. Its JFR is readable and the client exited 0.

There was one Windows file-sharing error while publishing a probe snapshot.
Fresh snapshots and both text-audit requests completed afterward.

Each negative control changes only the official MTR ZIP comment. On Fabric
1.20.4 and 1.20.1 the packaged companion rejects the changed bytes before
resource reload, exits 1, and produces a readable JFR.

## Paired title-screen pilot

Stock MTR (A) and MTR with Memory Saver (B) use the same five packs, load order,
resolution, Java 17.0.15 build, Fabric Loader 0.20.1 and packaged observer for
each Minecraft version. Each owned client uses a 512 MiB initial heap and a
3 GiB maximum heap. Each measurement window spans at least 60 seconds on the
observer wall clock, observer monotonic clock, and collector monotonic clock.
The second window follows a separate Minecraft resource reload with a completed
MTR render-thread epoch. Each version has an A/B and a B/A pair. The 1.20.1 B/A
pair was added after the first pair showed higher post-reload memory on B.

The initial 1.20.4 collector rejected three synchronous shutdowns because the
request and completion shared a wall-clock tick. Independent replay checked the
two receipts against strict monotonic order, actual exit code 0, an intact JFR,
frozen mod and pack hashes, and the original measurement windows. The 1.20.1
collector uses this shutdown validation rule. Reload and measurement validation
retain strict advancement on both observer clocks.

All eight clients registered 518 distinct IDs and 519 declarations, exited
with code 0, and produced a readable JFR. The table gives B minus A for sample
medians in MiB. Negative values indicate lower usage with Memory Saver.

| Minecraft | Order | Window | Heap used | Heap committed | Process private commit | Process working set |
| --- | --- | --- | ---: | ---: | ---: | ---: |
| 1.20.4 | AB | Startup | -88.6 | -114.0 | -105.9 | -96.4 |
| 1.20.4 | AB | After reload | -80.7 | -116.0 | -172.5 | -5.6 |
| 1.20.4 | BA | Startup | +14.5 | -550.0 | -574.1 | +102.1 |
| 1.20.4 | BA | After reload | -213.4 | -22.0 | -66.9 | -203.9 |
| 1.20.1 | AB | Startup | -95.3 | -168.0 | -165.9 | -248.5 |
| 1.20.1 | AB | After reload | +171.7 | +394.0 | +402.7 | +406.2 |
| 1.20.1 | BA | Startup | -105.9 | -546.0 | -577.9 | -150.7 |
| 1.20.1 | BA | After reload | -111.0 | -366.0 | -400.6 | +73.2 |

In the 1.20.1 A/B post-reload window, stock had one young G1 collection and
the candidate had none. The median committed heap was 1,254 MiB on stock and
1,648 MiB on the candidate. The counter differences describe the sampled
windows and their GC timing.

The [replay evidence](paired-title-pilot.json) records the full trial metadata,
sample statistics, and verified file hashes. The [selected samples](paired-title-samples.csv)
contain the original byte counters and the elapsed times for each retained window.
