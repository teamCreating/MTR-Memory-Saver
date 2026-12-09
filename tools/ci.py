"""Repository-derived CI metadata and fail-closed release validation."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
import zipfile

ROOT = Path(__file__).resolve().parent.parent
RUNNERS = ("ubuntu-24.04", "windows-2022")


def configuration(root=ROOT, *, scope="release"):
    matrix = json.loads((root / "config/targets.json").read_text(encoding="utf-8"))
    properties = (root / "gradle.properties").read_text(encoding="utf-8")
    versions = re.findall(r"(?m)^modVersion\s*=\s*(\S+)\s*$", properties)
    if len(versions) != 1 or not re.fullmatch(r"0\.\d+\.\d+(?:[-+][A-Za-z0-9.-]+)?", versions[0]):
        raise ValueError("Require one valid 0.x.x modVersion in gradle.properties.")
    specifications = matrix["targets"]
    official = {name for name, target in specifications.items() if official_target(matrix, target)}
    default_release = sorted(name for name in official if specifications[name]["variant"] == "official")
    release_targets = matrix.get("releaseTargets", default_release)
    build_targets = matrix.get("buildTargets", release_targets)
    for targets in (release_targets, build_targets):
        if (not isinstance(targets, list) or not targets
                or any(not isinstance(name, str) or name not in official for name in targets)
                or len(set(targets)) != len(targets)):
            raise ValueError("Build and release targets must be nonempty unique selections of official targets.")
    if not set(release_targets) <= set(build_targets):
        raise ValueError("Every release target must run in the normal CI build matrix.")
    return matrix, versions[0], sorted(build_targets if scope == "build" else release_targets)


def official_target(matrix, target):
    variant = target["variant"]
    profile_variant = variant.startswith("official-") and variant in matrix.get("sourceProfiles", {})
    if target.get("experimental") or (variant != "official" and not profile_variant):
        return False
    mtr = matrix["mtr"].get(target.get("mtr", variant), {})
    return str(mtr.get("url", "")).startswith("https://") and bool(
        re.fullmatch(r"[0-9a-f]{64}", str(mtr.get("sha256", "")))
    )


def target_mtr(matrix, target):
    return matrix["mtr"][target.get("mtr", target["variant"])]


def target_minecraft(matrix, target):
    return target.get("minecraft", matrix["minecraft"])


def target_java(matrix, target):
    return target.get("java", matrix["java"])


def target_loader(target):
    loader = target.get("loader", "neoforge")
    if loader == "neoforge":
        version = target["neoForge"]
        return loader, version, target.get("neoForgeRange", f"[{version}]")
    if loader == "fabric":
        version = target["loaderVersion"]
        return loader, version, f">={version}"
    if loader == "forge":
        version = target["loaderVersion"]
        return loader, version, target.get("forgeRange", f"[{version}]")
    raise ValueError(f"Unsupported loader in target matrix: {loader}")


def build_jobs(matrix, targets):
    jobs = []
    for runner in RUNNERS:
        for name in targets:
            target = matrix["targets"][name]
            loader, _, _ = target_loader(target)
            jobs.append({
                "os": runner,
                "target": name,
                "java": target_java(matrix, target),
                "probe": loader != "forge",
                "neutralProbe": loader == "neoforge",
            })
    return jobs


def artifact_stem(matrix, version, target_name):
    target = matrix["targets"][target_name]
    mc_version = target_minecraft(matrix, target)
    mtr_raw = str(target_mtr(matrix, target)["version"])
    mtr_version = mtr_raw.removesuffix(f"-mc{mc_version}")
    loader_name, loader_version, _ = target_loader(target)
    return f"mtr-memory-saver-{version}-mtr{mtr_version}-mc{mc_version}-{loader_name}{loader_version}"


def release_ref(event, ref, root=ROOT):
    _, version, _ = configuration(root)
    tag = "v" + version
    if event == "push":
        if ref != "refs/tags/" + tag:
            raise ValueError("Release tag must exactly match gradle.properties modVersion.")
    elif event != "workflow_dispatch" or ref != "refs/heads/main":
        raise ValueError("Rehearsals must run on main; publishing requires a version tag.")
    subprocess.run(["git", "merge-base", "--is-ancestor", "HEAD", "refs/remotes/origin/main"], cwd=root, check=True)
    return tag


def digest(path):
    with path.open("rb") as source:
        return hashlib.file_digest(source, "sha256").hexdigest()


def checksums(directory):
    archives = sorted(directory.glob("*.zip"))
    jars = sorted(directory.glob("*.jar"))
    if not archives or not jars:
        raise ValueError("Both release bundles and standalone JARs must be built.")
    for item in archives + jars:
        Path(str(item) + ".sha256").write_text(digest(item) + "  " + item.name + "\n", encoding="utf-8")


def verify_assets(directory, root=ROOT):
    matrix, version, targets = configuration(root)
    archives = sorted(directory.glob("*.zip"))
    jars = sorted(directory.glob("*.jar"))
    if not archives or not jars:
        raise ValueError("Both release bundles and standalone JARs are required.")
    expected_checksums = {path.name + ".sha256" for path in archives + jars}
    if {p.name for p in directory.iterdir()} != {p.name for p in archives + jars} | expected_checksums:
        raise ValueError("Release assets contain missing or unexpected files.")
    found = set()
    for archive in archives:
        expected = digest(archive) + "  " + archive.name + "\n"
        if Path(str(archive) + ".sha256").read_text(encoding="utf-8") != expected:
            raise ValueError("Bundle checksum mismatch: " + archive.name)
        with zipfile.ZipFile(archive) as bundle:
            names = bundle.namelist()
            if len(names) != len(set(names)):
                raise ValueError("Duplicate bundle members.")
            manifests = [name for name in names if name.endswith(".build.json") and "/" not in name]
            if len(manifests) != 1:
                raise ValueError("Require exactly one root build manifest.")
            identity = json.loads(bundle.read(manifests[0]))
            target = identity["target"]
            if target not in targets or target in found or identity["version"] != version:
                raise ValueError("Unexpected, duplicate or wrong-version release target.")
            specification = matrix["targets"][target]
            loader, loader_version, loader_range = target_loader(specification)
            mtr = target_mtr(matrix, specification)
            expected = {"java": target_java(matrix, specification),
                        "minecraft": target_minecraft(matrix, specification),
                        "loader": loader, "loaderVersion": loader_version, "loaderRange": loader_range,
                        "mtrVersion": mtr["version"], "mtrSha256": mtr["sha256"]}
            if any(identity.get(key) != value for key, value in expected.items()):
                raise ValueError("Bundle target differs from the audited matrix.")
            stem = artifact_stem(matrix, version, target)
            if archive.name != stem + ".zip":
                raise ValueError("Unexpected bundle filename: " + archive.name)
            artifact = identity["artifact"]
            if artifact != stem + ".jar" or Path(artifact).name != artifact or hashlib.sha256(bundle.read(artifact)).hexdigest() != identity["sha256"]:
                raise ValueError("Companion JAR differs from its build manifest.")
            standalone_jar = directory / artifact
            if not standalone_jar.is_file() or digest(standalone_jar) != identity["sha256"]:
                raise ValueError("Standalone JAR missing or differs from its build manifest.")
            expected_jar_sum = identity["sha256"] + "  " + artifact + "\n"
            if Path(str(standalone_jar) + ".sha256").read_text(encoding="utf-8") != expected_jar_sum:
                raise ValueError("Standalone JAR checksum mismatch: " + artifact)
            found.add(target)
    if found != set(targets) or len(jars) != len(targets):
        raise ValueError("All official targets must be present before publication.")
    return sorted(found)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("command", choices=("matrix", "release-ref", "checksums", "verify-assets"))
    parser.add_argument("directory", type=Path, nargs="?")
    parser.add_argument("--scope", choices=("build", "release"), default="build")
    args = parser.parse_args()
    if args.command == "matrix":
        config, _, targets = configuration(scope=args.scope)
        print("java=" + str(config["java"]))
        jobs = build_jobs(config, targets)
        print("matrix=" + json.dumps({"include": jobs}, separators=(",", ":")))
    elif args.command == "release-ref":
        print("tag=" + release_ref(os.environ["GITHUB_EVENT_NAME"], os.environ["GITHUB_REF"]))
    elif args.directory is None:
        parser.error("This command requires an asset directory.")
    elif args.command == "checksums":
        checksums(args.directory)
    else:
        print(json.dumps({"verified_targets": verify_assets(args.directory)}))


if __name__ == "__main__":
    main()
