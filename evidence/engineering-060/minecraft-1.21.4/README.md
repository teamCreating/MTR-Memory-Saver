# Minecraft 1.21.4 full-pack validation

## Java and packaged client checks

Both loader targets passed 106 Java regression cases on Temurin 21.0.11+10
at a 512 MiB heap limit, with identical case IDs and results. NeoForge loaded
the published JAR directly. Fabric loaded the verified named artifact from
the existing pre-remap build. The test runs compiled only test/helper code
and preserved the product inputs byte-for-byte. [Java results](java-regression.json)

The same published JARs previously passed 69 packaged checks per loader and
rejected modified MTR binaries before resource reload. [Packaged results](../../engineering-059/minecraft-1.21.4/results.json)

## 3 GiB startup comparison

Four fresh clients ran Java 21.0.11+10 with a 512 MiB initial heap and a
3,072 MiB maximum heap. Each pair used the same official MTR 4.1.0-beta.2
binary, original 205-file world, 16 archive hashes and pack order, vanilla
asset index, client options, and JVM settings. Fabric also used Fabric API
0.119.4+1.21.4. The Memory Saver arms used the exact published 0.4.10 JARs.
JFR and GC logging were enabled in all arms. No acceptance probe was installed.

The 16 packs still declare format 34. The isolated client explicitly accepted
these packs and each ResourceManager log confirmed the order. The archives kept
their original bytes. The entire official 1.21.4 asset index was verified.
[Compared inputs and raw receipt hashes](startup-ab.json)

| Loader | Official MTR at 3 GiB | Official MTR + Memory Saver at 3 GiB |
| --- | --- | --- |
| Fabric 0.20.1 | Java heap exhausted after 127.2 s, before registration and world entry | 1,092 declarations, world entered in 306.4 s, observed for 60.6 s, save and exit 0 |
| NeoForge 21.4.161 | Java heap exhausted after 179.2 s, before registration and world entry | 1,092 declarations, world entered in 229.9 s, observed for 60.6 s, save and exit 0 |

The observed Java heap use at the end of each in-world window was 2.40 GiB
on Fabric and 2.57 GiB on NeoForge. Both controls exhausted their heaps
before reaching the equivalent measurement point, so this trial cannot
quantify steady-state memory saved. Windows working set and private bytes
are recorded separately from the Java heap. Both successful runs produced
readable JFR files. The stock JVMs stopped at a heap allocation failure
before emitting JFR data and retained complete GC logs through those failures.

The integrated server on each successful run reported the same 340 rejected
`mtr:recipe/` entries. The rejected recipe paths exist in the respective
official MTR JARs. All four clients reported the default empty rail model
diagnostic and five MTR missing sound-file warnings. These diagnostics
remain in scope for the gameplay and audio checks.

## Fabric engine reload endurance

The Fabric 0.20.1 client completed 20 consecutive Minecraft resource reloads
at a 3 GiB heap limit. Independent replay verified all 21 captures from
startup through epoch 21, including the exact 16 active packs and load order.
Every capture recorded 1,092 vehicle declarations, 1,091 distinct IDs, and a
settled observation window. The shortest window was 60.043 seconds externally
and 60.094 seconds on the JVM clock. The client saved the fixture and exited
with code 0. The JDK read the full 11-chunk, 135,256,531-byte JFR.

The separate acceptance probe called `Minecraft.reloadResourcePacks()`.
These are ResourceManager reload results. A physical keyboard trigger has
its own acceptance evidence. [Controller results](fabric-reloads/engine-reloads.json)
[Independent replay](fabric-reloads/engine-reloads-validation.json)
[Observations](fabric-reloads/engine-reload-samples.jsonl.gz)

## NeoForge engine reload at 3 GiB

NeoForge 21.4.161 passed the first seven full-pack reloads with the same
readiness and 60-second stability criteria as Fabric. On reload 8, at native
epoch 9, the OBJ worker hit `java.lang.OutOfMemoryError: Java heap space`.
The stack reaches `ObjUtils.makeNormalsUnique` while converting
`mtr:hxd3d/25t__doors_b351ad1ecabb.obj`. The entry is 102,035,449 bytes before
ZIP compression in the HXD3D/25T resource pack.

The native epoch returned and the JVM saved the world and exited with code
0. Its JFR was readable. The allocation failure still invalidates reload 8
and the overall 3 GiB endurance run. [Independent failure replay](neoforge-3072-reloads/failure-validation.json)
[Native exception](neoforge-3072-reloads/obj-heap-error.log)
[Shutdown receipt](neoforge-3072-reloads/shutdown-after-failure.json)

## NeoForge engine reload at 4 GiB

A fresh NeoForge client used the same published JAR, 205-file world, and
ordered 16-pack fixture with a 4 GiB heap cap. It completed all 20 consecutive
full-pack engine reloads. Independent replay verified the 21 epochs, with
1,092 native declarations and 1,091 distinct IDs each. The shortest settled
interval was 60.042 seconds externally and 60.082 seconds on the JVM clock.
The client saved all dimensions and exited 0. The JDK read the entire
135,546,128-byte JFR. [Independent replay](neoforge-4096-reloads/engine-reloads-validation.json)
[Process exit receipt](neoforge-4096-reloads/packaged-client-exit.json)

The accepted Fabric 3 GiB and NeoForge 4 GiB sessions both cleared the parser
counters, permits, and text workspace in every accepted sample. The recorded
heap values are samples across the settled windows. Natural GC and
allocation during those windows contribute to the spread.
[Fabric sample analysis](fabric-reloads/sampled-heap.json)
[NeoForge sample analysis](neoforge-4096-reloads/sampled-heap.json)

## Additional Fabric runtime controls

A fresh official MTR client used the same stock configuration with an 8 GiB
heap cap. It activated all 16 packs, registered 1,092 vehicle declarations,
then exhausted the Java heap before the player joined. The last Full GC
still retained 8,181 MiB of heap. Some of the same MTR recipe errors appeared
in this stock client before it ran out of heap. The result establishes that
the recipe errors also occur with official MTR alone in this isolated
instance. [8 GiB stock evidence](fabric-stock-8192.json)

A separate 3 GiB Fabric client reloaded all 16 packs with the physical
`F3+T` shortcut. The observer matched the Windows input receipt to the
ResourceManager reload and a new native render-thread epoch. The first
two input attempts produced no new resource epoch. The successful attempt
used the active Latin input mode. [Physical keyboard evidence](fabric-keyboard-reload.json)
