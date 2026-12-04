# MTR 4.0.5 experimental build

`0.4.10-mtr40-exp.1` targets the official MTR 4.0.5 Fabric JARs for Minecraft
1.20.4 and 1.20.1. The client requires Java 17 or later and Fabric Loader
0.20.1 or later. The audited Java runtime and matching Fabric API are listed
with the experiment results.

| Minecraft | Gradle target | Tested Fabric API |
| --- | --- | --- |
| `1.20.4` | `experimental-mtr405-fabric-1204` | `0.97.3+1.20.4` |
| `1.20.1` | `experimental-mtr405-fabric-1201` | `0.92.12+1.20.1` |

MTR 4.0.5 has its own model and resource-loader classes. Its experimental
companion uses the bounded compressed text cache, segmented text decoding and
incremental encoding for native OBJ and MTL readers. The game-specific MTR
fingerprint is checked before the Mixins apply. MTR 4.0.4 and 4.0.0 have
different model-loading and resource-provider interfaces. The experimental
targets stay outside the regular release matrix.
[Official MTR 1.20.4](https://modrinth.com/mod/minecraft-transit-railway/version/Xurz5xWy),
[Official MTR 1.20.1](https://modrinth.com/mod/minecraft-transit-railway/version/5cxaj3g8)

## Build

Run Gradle with Java 21 and make a Java 17 toolchain available for compilation.
The build downloads the matching audited MTR JAR. For cached dependencies,
`-PmtrJar=<matching JAR>` supplies the same exact bytes offline.

```powershell
./gradlew.bat releaseBundle releaseJar probeManifest -Ptarget=experimental-mtr405-fabric-1204
./gradlew.bat releaseBundle releaseJar probeManifest -Ptarget=experimental-mtr405-fabric-1201
```

Install the companion JAR in the matching game's client `mods` folder with MTR
and Fabric API. The separate acceptance probe is used for experiments.

## Experiment

The five original resource packs are identified in the fixture catalogue by
their complete SHA-256 hashes. The two clients in each pair use the same stock
MTR binary, resource-pack order, Fabric API and observer. Each starts on the
title screen with a 512 MiB initial heap, a 3 GiB maximum heap and JFR. The
observer checks 60 seconds of fresh settled registration at startup and after
a separate Minecraft resource reload. The reported heap and Windows process
memory are independently sampled medians. Fixture resource reads are audited
separately from the paired measurements.
[Fixture catalogue](../evidence/mtr-4.0.5-exp1/fixture-catalogue.json),
[native audit results](../evidence/mtr-4.0.5-exp1/runtime-audits.json),
[paired experiment results](../evidence/mtr-4.0.5-exp1/README.md)

The separate clean-client comparison shares the historical 16 legacy ZIPs
across both Fabric targets and Minecraft 1.21.1 NeoForge. It measures title
startup with the official MTR JAR and adds only Memory Saver in treatment.
[Full 16-pack results](../evidence/mtr-4.0.5-exp1/full-16-clean/README.md)
