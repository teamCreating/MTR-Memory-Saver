# Stock Fabric startup with Java 21 and an 8 GiB heap limit

The two clients ran serially on Windows 10 with byte-identical Fabric Loader
0.20.1 and Temurin 21.0.11+10, matching JVM flags, a 512 MiB initial heap and
an 8,192 MiB maximum heap. Each used the official MTR JAR and its required
Fabric API. Both clients opened the same 16 legacy ZIPs in the same order.
The launcher verified the installed JARs and the game log verified pack
selection. Measurement used JFR and external process and system counters.
[Ordered fixture catalogue](../fixture-catalogue.json)

| Minecraft | Stock MTR | Fabric API | Result |
| --- | --- | --- | --- |
| 1.20.4 | 4.0.5 | 0.97.3+1.20.4 | Loaded all packs, remained settled for 60.97 s and exited 0 |
| 1.21.1 | 4.1.0-beta.2 | 0.116.17+1.21.1 | Render thread reported `OutOfMemoryError: Java heap space` |

The 1.20.4 client registered 2,541 vehicle declarations. Its natural-window
working set and private commit medians were 2.58 GiB and 3.04 GiB. A
diagnostic Full GC after that window left 1,222 MiB of Java heap in use.

The 1.21.1 client also registered 2,541 vehicle declarations. It reported an
asynchronous model parsing timeout after registration and failed before a
stable startup window was accepted. The last Full GC at or before the heap
error collected from 8,157 MiB to 8,156 MiB out of 8,192 MiB. The largest
sampled system commit was 42.55 GiB against a 50.93 GiB commit limit. The
minimum sampled available physical memory was 4.50 GiB. A normal close did
not finish after the error. The owned client was terminated and the JFR file
was empty. The game log records the heap failure. The unified GC log and
external samples record the memory state.

This reproduces the earlier 8 GiB NeoForge startup capacity failure on a
Fabric stack. Minecraft and Fabric API differ between the two Fabric cases,
so this run establishes a stock runtime outcome for each combination.

[Verified results](results.json) · [External samples](samples.csv)
