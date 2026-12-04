# Archived MTR 4.0.5 experiment

The `0.4.10-mtr40-exp.1` experiment covered official MTR 4.0.5 Fabric on
Minecraft 1.20.4 and 1.20.1. MTR 4.0.x support was discontinued after the
full 16-pack comparison. The experiment's build targets, runtime hooks and
acceptance probe were retired. The evidence records the tested dependencies,
binary fingerprints and actual runtime observations.

MTR 4.0.5 has its own model and resource-loader classes. Its experimental
companion used the bounded compressed text cache, segmented text decoding and
incremental encoding for native OBJ and MTL readers. The game-specific MTR
fingerprint was checked before the Mixins applied. MTR 4.0.4 and 4.0.0 have
different model-loading and resource-provider interfaces.
[Official MTR 1.20.4](https://modrinth.com/mod/minecraft-transit-railway/version/Xurz5xWy),
[Official MTR 1.20.1](https://modrinth.com/mod/minecraft-transit-railway/version/5cxaj3g8)

## Test record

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

The clean-client comparison used the same 16 legacy ZIPs across the two
Fabric targets and Minecraft 1.21.1 NeoForge. Both stock 4.0.5 combinations
loaded the packs with an 8 GiB heap limit. The experimental companion reduced
post-Full-GC heap use by 34 MiB on 1.20.4 and 35 MiB on 1.20.1. With the same
heap limit and stock MTR 4.1.0-beta.2, Minecraft 1.21.1 reported Java heap
exhaustion on NeoForge and on Fabric.
[Full 16-pack results](../evidence/mtr-4.0.5-exp1/full-16-clean/README.md) ·
[Stock Fabric follow-up](../evidence/mtr-4.0.5-exp1/full-16-clean/fabric-java21/README.md)
