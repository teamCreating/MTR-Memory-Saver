# Development build

Install a Java 17 JDK for the Minecraft 1.20.x toolchains. Install a Java 21 JDK and select it with `JAVA_HOME`. The checked-in Gradle
wrapper verifies the distribution checksum. On Windows use PowerShell 7 and
`./gradlew.bat`; on Linux/macOS use `./gradlew`.

```powershell
# Build all eight official targets with per-target tests and SHA-256 checks.
./tools/build-all.ps1
# Or select one target.
./gradlew.bat build -Ptarget=official-mtr405-forge-1201
./gradlew.bat build -Ptarget=official-mtr405-fabric-1204
./gradlew.bat build -Ptarget=official-nf214161
./gradlew.bat build -Ptarget=official-fabric-1214
./gradlew.bat build
./gradlew.bat build -Ptarget=official-nf265
./gradlew.bat build -Ptarget=official-fabric
./gradlew.bat build -Ptarget=v6-nf248 -PmtrJar='<exact custom MTR JAR>'
./gradlew.bat build -Ptarget=v6-nf265 -PmtrJar='<exact custom MTR JAR>'
./gradlew.bat releaseBundle
```

`config/targets.json` defines the source variant, loader, build version, runtime
dependency range, Minecraft version, exact MTR SHA-256 and Mixin set per target.
The default is `official-nf265`. `buildTargets` selects the regular CI matrix,
and `releaseTargets` selects the artifacts eligible for tagged builds.
Historical presets remain explicit build options.
`gradle.properties` contains the sole current version, which must stay `0.x.x`.
NeoForge uses ModDevGradle for game dependencies, and Fabric Loom remaps the
official Fabric MTR dependency for compilation and the bundled JAR for runtime.
Gradle resolves the plugin for the selected target. Each plugin uses its own cache.

For official MTR, the build downloads and verifies the pinned public release on
first use. For offline use, supply that exact JAR with `-PmtrJar=<path>`. v6 has no
configured public source and always needs an explicit audited JAR. Gradle itself
also needs cached dependencies when run offline (`--offline`).

Forge 1.20.x compiles against FML and MTR without Minecraft name remapping.
The matrix script runs clean builds sequentially, stages each bundle and manifest
in a fresh `.cache/matrix-<id>/` directory and prints its path. The combined ZIP
contains the product JARs and checksums. Install only one matching JAR.
Pass `-Offline` once dependencies are cached.

## Outputs and verification

`build/libs/` contains the target-named JAR and `.build.json` identity manifest.
`releaseBundle` puts an installable ZIP in `build/releases/`. JAR entries have stable
timestamps and order. A clean build of the same inputs should produce the same JAR
SHA-256. Manifests identify source/resource bytes, MTR dependency and exact target;
updating a dependency requires a matrix change and fresh validation.

```powershell
./gradlew.bat test
./gradlew.bat test -Ptarget=official-fabric
```

## Python tools and regression tests

The [Python script catalogue](https://github.com/teamCreating/MTR-Memory-Saver/blob/python-debugging-tools/PYTHON_DEBUGGING_TOOLS.md) describes the tooling, tests, and
historical Python sources in the [tooling branch](https://github.com/teamCreating/MTR-Memory-Saver/tree/python-debugging-tools). For the exact
version used by the current checkout's CI, use a dedicated worktree:

```powershell
$toolRevision = (Get-Content -LiteralPath .github/python-tools-revision -Raw).Trim()
git fetch --no-tags origin $toolRevision
git worktree add --detach ../mtr-memory-saver-python $toolRevision
Set-Location ../mtr-memory-saver-python
python -m pip install -r requirements-test.txt
python -m minecraft_testkit verify
python -m minecraft_testkit test
```

The [Python test kit](tests/README.md) organizes regressions, verified samples and
the historical script catalog; [Minecraft MCP](docs/MINECRAFT_MCP.md) is a future
extension plan. Unit tests run without a game instance. Runtime acceptance is
separate: it must
identify its input packs, world, target binaries, heap and process, exercise actual
Mixin application and verify completed reload epochs.

In the tooling worktree, run `python tools/build_vehicle_memory_mod.py --target official-nf265`
to invoke Gradle. Historical instance builds use the explicit `--legacy`
option with the original release inputs.

The native reference audits and paired benchmark are documented in
[tools/acceptance/README.md](tools/acceptance/README.md). `probeJar` creates a
separate optional client observation tool; ordinary bundles exclude it.

## Artwork and resources

`src/main/resources/` provides the resource pack metadata template, locale descriptions
and the 512-pixel icon. The loader, Mixin, pack format and target metadata come from
the selected matrix entry.
Optional `requirements-artwork.txt` supplies Pillow for the tooling branch's `tools/render_pack_icon.py`;
normal builds use the committed PNG and need no artwork/Python dependencies.

See [SUPPORT.md](docs/SUPPORT.md), [INSTALL.md](docs/INSTALL.md), the
[engineering review](docs/ENGINEERING_REVIEW.md) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).

Supplied/downloaded MTR bytes are checked and cached under a SHA-named JAR in
`.cache/dependencies/` before compilation/testing. Supplied filenames remain
unchanged. This gives a stable dependency identity and avoids Windows launcher
argument-file failures for non-ASCII supplied artifact names. The build also checks
the audited JAR's actual loader metadata version against the selected matrix.
