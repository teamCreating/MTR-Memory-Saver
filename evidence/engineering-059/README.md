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
