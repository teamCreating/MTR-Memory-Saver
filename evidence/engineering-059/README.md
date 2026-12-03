# MTR Memory Saver 0.4.10 candidate evidence

The [NeoForge 1.21.1 assessment](neoforge-1.21.1/assessment.json) records the same
packaged candidate running on NeoForge `21.1.265` and `21.1.268`. Both complete
24 lifecycle, 18 strict-resource, and 27 OBJ checks with a settled workspace,
readable JFR, and exit code 0. The `21.1.265` wrong-binary control changes only
the official MTR JAR's ZIP comment and exits with code 1 before registration.

The [16-pack NeoForge startup](neoforge-1.21.1/full-pack-startup.json) records a
3 GiB client in the fixture world with 1,092 native declarations and 1,091
distinct vehicle IDs. It retains 61.269 seconds of fresh external observations
and 60.765 seconds on the native JVM clock. The known empty default-rail
diagnostic is retained in the record. The ordinary startup session was stopped
after a readable JFR dump when desktop window control was unavailable.

A second NeoForge instance completed [three fully observed engine reloads](neoforge-1.21.1/engine-reloads.json).
Each paired the Minecraft resource reload with a distinct MTR render-thread
epoch and at least 60 seconds of fresh observations on both clocks. The
controller ended its NeoForge run after three verified intervals to leave the
machine available for the longer Fabric test. One additional reload had already
started. The client finished that operation and closed normally using the
acceptance probe. The additional reload has no verified 60-second interval.

The [Fabric 1.21.1 assessment](fabric-1.21.1/assessment.json) records the same
69 checks with Fabric Loader `0.20.1` and Fabric API `0.116.17+1.21.1`. The
first probe attempted to exit while Minecraft was still loading textures.
The packaged repeat waits for the loading overlay to close and the parse queue
to settle. The repeat exits 0 with a readable JFR and no shutdown exception.
The same-version wrong-binary repeat uses Fabric Loader's no-GUI mode to record
the native fatal exit code 1 without waiting for its error-dialog window.

The packaged exit receipts bind the PID and launch SHA to the exit status
returned by the parent process's wait. Their `timestamp` was sampled when the
wait began. The JFR summaries and game observations retain their own clocks.

## Fabric 1.21.1 full-pack reload endurance

One client ran all 16 packs with a 3 GiB maximum heap and passed 20 consecutive
Minecraft resource reloads. All 20 matched distinct MTR render-thread epochs
2–21, 1,092 native vehicle declarations, and 1,091 distinct vehicle IDs. The
shortest stable post-reload interval was 60.047 seconds on the external clock
and 60.001 seconds on the Java clock. Independent replay verified all 21 native
log captures, including startup. The client saved the world and exited 0.
The JDK read the complete 157,747,955-byte JFR successfully.

The isolated acceptance probe called `Minecraft.reloadResourcePacks()` because
desktop window control was unavailable. The recorded trigger is the engine
request, and keyboard input has a separate acceptance check. The replay retains
the offline account lookup failure and the known empty default-rail diagnostic.
[Reload records](fabric-1.21.1/engine-reloads.json),
[independent verification](fabric-1.21.1/engine-reloads-validation.json),
[observations](fabric-1.21.1/engine-reload-samples.jsonl.gz)

## Minecraft 1.21.4 compatibility

The same 0.4.10 product source, separately compiled and packaged for Minecraft
1.21.4, passed the 69 base-fixture checks on NeoForge 21.4.161 and Fabric Loader
0.20.1 with Fabric API 0.119.4+1.21.4. Both wrong-binary controls exited 1 before
resource reload. [Compatibility results](minecraft-1.21.4/README.md)
