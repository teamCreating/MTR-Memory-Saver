# Client acceptance

## Default A/B comparison

1. Create two disposable client instances from the same saved world snapshot.
   Use the same Minecraft, loader, Java, official MTR JAR, required dependencies,
   client settings, JVM settings and heap cap. Enable the same 16 pack archives in
   the same order. The baseline runs official MTR. The second instance adds the
   Memory Saver JAR.
2. Start each instance in a fresh JVM and load the world. For each arm that
   can start, perform **10 consecutive full resource reloads** through Minecraft,
   for example with `F3+T`. Count a reload after all 16 packs finish loading and
   the client returns to the playable world. Wait before triggering the next reload.
3. Record the startup result, completed reload count and memory at the same
   settled point in each arm. Keep the original heap cap for the pair. If an arm
   exhausts the heap, crashes or fails a reload, record the stage and completed
   count, then finish the other arm independently.

Use the outcome to answer whether adding Memory Saver improves memory behavior
for this fixture. Completing the workload at a heap cap that exhausts the
baseline demonstrates better memory headroom. Report a memory difference only
from matching measurements. Keep any timing or frame-rate conclusion tied to
the metric actually measured.

## Optional diagnostics and evidence

Use a separate investigation when a specific issue calls for route endurance,
vehicle interactions, fault injection, GPU checks or extended profiling.
[Acceptance tools](../tools/acceptance/README.md) ·
[Whole-client profiling protocol](CLIENT_EXPERIMENT.md) ·
[Historical coverage audit](COVERAGE_OFFICIAL.md)
