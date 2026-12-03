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
