# PowerShell 7. Keep each product outside build/ while clean switches mappings.
param([switch]$Offline, [string[]]$Targets)
$ErrorActionPreference = 'Stop'
Push-Location (Join-Path $PSScriptRoot '..')
try {
    $config = Get-Content config/targets.json -Raw | ConvertFrom-Json
    if (!$Targets) { $Targets = $config.releaseTargets }
    $stage = (New-Item -ItemType Directory ".cache/matrix-$(New-Guid)").FullName
    $hashes = foreach ($name in $Targets) {
        if ($name -notin $config.releaseTargets) { throw "Unknown release target $name" }
        $loader = $config.targets.$name.loader ?? 'neoforge'
        $options = @('clean', 'releaseBundle', 'releaseJar', "-Ptarget=$name", '--console=plain', '--max-workers=3')
        # Release builds need remapped binaries only, matching the hosted CI job.
        if ($loader -eq 'fabric') { $options += '-Dfabric.loom.ci=true' }
        if ($Offline) { $options += '--offline' }
        if ($loader -ne 'forge') { $options += 'probeJar' }
        if ($loader -eq 'neoforge') { $options += 'verifyNeutralProbe' }
        Write-Host "Building $name in $stage"
        & ./gradlew.bat @options | ForEach-Object { Write-Host $_ }
        if ($LASTEXITCODE) { throw "Build failed for $name" }
        $jars = @(Get-ChildItem build/releases/*.jar)
        if ($jars.Count -ne 1) { throw "Expected one product for $name" }
        $jar = $jars[0]
        $manifest = "build/libs/$($jar.BaseName).build.json"
        $info = Get-Content $manifest -Raw | ConvertFrom-Json
        $hash = (Get-FileHash $jar.FullName -Algorithm SHA256).Hash.ToLowerInvariant()
        if ($info.sha256 -ne $hash -or $info.target -ne $name -or $info.artifact -ne $jar.Name) {
            throw "Identity mismatch for $name"
        }
        Copy-Item $jar.FullName,$manifest,"build/releases/$($jar.BaseName).zip" -Destination $stage
        $tests = Get-ChildItem build/test-results/test/*.xml | ForEach-Object { [int]([xml](Get-Content $_ -Raw)).testsuite.tests }
        Write-Host "$name passed $(($tests | Measure-Object -Sum).Sum) product tests"
        "$hash  $($jar.Name)"
    }
    $hashes | Set-Content "$stage/SHA256SUMS" -Encoding ascii
    Compress-Archive -Path "$stage/*.jar","$stage/SHA256SUMS" -DestinationPath "$stage/mtr-memory-saver-$($info.version)-jars.zip"
    Write-Host "Verified products in $stage"
} finally {
    Pop-Location
}
