import hashlib
import json
from pathlib import Path
import subprocess
import tempfile
import unittest
import zipfile

import ci


class ReleaseTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.root = Path(self.temp.name)
        (self.root / "config").mkdir()
        self.matrix = json.loads((ci.ROOT / "config/targets.json").read_text(encoding="utf-8"))
        (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
        (self.root / "gradle.properties").write_text("modVersion=0.8.1\n", encoding="utf-8")
        self.assets = self.root / "assets"
        self.assets.mkdir()

    def git(self, *args):
        return subprocess.check_output(["git", *args], cwd=self.root, stderr=subprocess.STDOUT, text=True).strip()

    def initialize_git(self):
        self.git("init", "-b", "main")
        self.git("config", "user.name", "A-BenLi06")
        self.git("config", "user.email", "ben_li06@outlook.com")
        self.git("add", "gradle.properties", "config/targets.json")
        self.git("commit", "-m", "Fixture main")
        self.git("update-ref", "refs/remotes/origin/main", "HEAD")

    def bundle(self, target, *, version="0.8.1", java=None, bad_jar=False, bad_standalone_jar=False):
        stem = ci.artifact_stem(self.matrix, "0.8.1", target)
        jar_name = stem + ".jar"
        jar = b"fixture companion bytes"
        specification = self.matrix["targets"][target]
        loader, loader_version, loader_range = ci.target_loader(specification)
        mtr = ci.target_mtr(self.matrix, specification)
        identity = {"target": target, "version": version,
                    "java": ci.target_java(self.matrix, specification) if java is None else java,
                    "minecraft": ci.target_minecraft(self.matrix, specification),
                    "loader": loader, "loaderVersion": loader_version, "loaderRange": loader_range,
                    "mtrSha256": mtr["sha256"], "mtrVersion": mtr["version"],
                    "artifact": jar_name, "sha256": hashlib.sha256(jar).hexdigest()}
        path = self.assets / (stem + ".zip")
        with zipfile.ZipFile(path, "w") as archive:
            archive.writestr(jar_name, b"changed" if bad_jar else jar)
            archive.writestr(stem + ".build.json", json.dumps(identity))
        (self.assets / jar_name).write_bytes(b"tampered" if bad_standalone_jar else jar)
        return path

    def test_metadata_uses_current_official_matrix_and_property_version(self):
        matrix, version, targets = ci.configuration(self.root)
        self.assertEqual(version, "0.8.1")
        self.assertEqual(targets, sorted(matrix["releaseTargets"]))
        self.assertTrue(all(matrix["targets"][t]["variant"] != "v6" for t in targets))
        self.assertEqual(
            ci.artifact_stem(matrix, "0.4.10", "official-nf265"),
            "mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.1-neoforge21.1.265",
        )
        self.assertEqual(
            ci.artifact_stem(matrix, "0.4.10", "official-fabric"),
            "mtr-memory-saver-0.4.10-mtr4.1.0-beta.2-mc1.21.1-fabric0.20.1",
        )
        (self.root / "gradle.properties").write_text("modVersion=1.0.0\n", encoding="utf-8")
        with self.assertRaises(ValueError):
            ci.configuration(self.root)

    def test_explicit_release_scope_rejects_unknown_duplicate_and_nonofficial_targets(self):
        for selection in ([], ["unknown"], ["v6-nf265"], ["official-nf265", "official-nf265"]):
            self.matrix["releaseTargets"] = selection
            (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
            with self.assertRaises(ValueError):
                ci.configuration(self.root)

    def test_absent_release_selection_preserves_all_official_targets(self):
        self.matrix.pop("releaseTargets", None)
        self.matrix.pop("buildTargets", None)
        (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
        self.assertEqual(set(ci.configuration(self.root)[2]), {
            name for name, target in self.matrix["targets"].items() if target["variant"] == "official"
        })

    def test_candidate_only_build_target_can_be_promoted_after_checks(self):
        self.matrix["buildTargets"] = ["official-nf265", "official-fabric"]
        self.matrix["releaseTargets"] = ["official-nf265"]
        (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
        self.assertEqual(ci.configuration(self.root, scope="build")[2], ["official-fabric", "official-nf265"])
        self.assertEqual(ci.configuration(self.root)[2], ["official-nf265"])
        self.matrix["releaseTargets"].append("official-fabric")
        (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
        for target in self.matrix["releaseTargets"]:
            self.bundle(target)
        ci.checksums(self.assets)
        self.assertEqual(ci.verify_assets(self.assets, self.root), ["official-fabric", "official-nf265"])

    def configure_legacy_forge(self):
        name = "fixture-legacy-forge"
        mtr_identity = "fixture-legacy-forge-mtr"
        self.matrix.setdefault("sourceProfiles", {}).setdefault("official-4.0", {})
        self.matrix["mtr"][mtr_identity] = {
            "version": "4.0.5", "url": "https://example.test/mtr.jar", "sha256": "a" * 64,
        }
        self.matrix["targets"][name] = {
            "variant": "official-4.0", "mtr": mtr_identity,
            "java": 17, "minecraft": "1.20.1", "loader": "forge",
            "loaderVersion": "47.4.28", "forgeRange": "[47.4.28,48)",
        }
        for field in ("buildTargets", "releaseTargets"):
            self.matrix[field] = ["official-nf265", name]
        (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
        return name, self.matrix["targets"][name], self.matrix["mtr"][mtr_identity]

    def test_legacy_forge_uses_target_java_loader_range_and_supported_probes(self):
        name, target, _ = self.configure_legacy_forge()
        matrix, _, targets = ci.configuration(self.root)
        self.assertEqual(targets, [name, "official-nf265"])
        self.assertEqual(ci.artifact_stem(matrix, "0.4.10", name),
                         "mtr-memory-saver-0.4.10-mtr4.0.5-mc1.20.1-forge47.4.28")
        self.assertEqual(ci.target_loader(target), ("forge", "47.4.28", "[47.4.28,48)"))
        self.assertEqual(
            ci.target_loader({key: value for key, value in target.items() if key != "forgeRange"}),
            ("forge", "47.4.28", "[47.4.28]"),
        )
        jobs = ci.build_jobs(matrix, targets)
        self.assertEqual(len(jobs), 2 * len(ci.RUNNERS))
        for job in jobs:
            if job["target"] == name:
                self.assertEqual((job["java"], job["probe"], job["neutralProbe"]), (17, False, False))
            else:
                self.assertEqual((job["java"], job["probe"], job["neutralProbe"]),
                                 (matrix["java"], True, True))
        for release_target in targets:
            self.bundle(release_target)
        ci.checksums(self.assets)
        self.assertEqual(ci.verify_assets(self.assets, self.root), targets)
        self.bundle(name, java=matrix["java"])
        ci.checksums(self.assets)
        with self.assertRaisesRegex(ValueError, "audited matrix"):
            ci.verify_assets(self.assets, self.root)

    def test_legacy_entry_requires_production_scope_and_public_mtr_pin(self):
        _, target, mtr = self.configure_legacy_forge()
        for mapping, key, value in ((target, "experimental", True),
                                    (mtr, "url", None),
                                    (mtr, "sha256", "not-a-fingerprint")):
            with self.subTest(key=key):
                previous = mapping.get(key)
                mapping[key] = value
                (self.root / "config/targets.json").write_text(json.dumps(self.matrix), encoding="utf-8")
                with self.assertRaisesRegex(ValueError, "official targets"):
                    ci.configuration(self.root)
                mapping[key] = previous

    def test_tag_and_dispatch_guard_including_real_off_main_commit(self):
        self.initialize_git()
        self.assertEqual(ci.release_ref("push", "refs/tags/v0.8.1", self.root), "v0.8.1")
        self.assertEqual(ci.release_ref("workflow_dispatch", "refs/heads/main", self.root), "v0.8.1")
        for event, ref in [("push", "refs/tags/v0.8.2"), ("push", "refs/heads/main"),
                           ("workflow_dispatch", "refs/heads/topic"), ("pull_request", "refs/heads/main")]:
            with self.subTest(event=event, ref=ref), self.assertRaises(ValueError):
                ci.release_ref(event, ref, self.root)
        self.git("checkout", "-b", "topic")
        (self.root / "unmerged.txt").write_text("unmerged", encoding="utf-8")
        self.git("add", "unmerged.txt")
        self.git("commit", "-m", "Fixture unmerged work")
        with self.assertRaises(subprocess.CalledProcessError):
            ci.release_ref("push", "refs/tags/v0.8.1", self.root)

    def test_complete_bundles_pass_and_missing_target_or_changed_zip_or_jar_fails(self):
        _, _, targets = ci.configuration(self.root)
        for target in targets:
            self.bundle(target)
        ci.checksums(self.assets)
        self.assertEqual(ci.verify_assets(self.assets, self.root), targets)
        stem = ci.artifact_stem(self.matrix, "0.8.1", targets[0])
        path = self.assets / (stem + ".zip")
        original = path.read_bytes()
        path.write_bytes(original + b"tampered")
        with self.assertRaisesRegex(ValueError, "checksum"):
            ci.verify_assets(self.assets, self.root)
        path.write_bytes(original)
        path.unlink()
        (self.assets / (stem + ".zip.sha256")).unlink()
        with self.assertRaises(ValueError):
            ci.verify_assets(self.assets, self.root)
        self.bundle(targets[0], bad_standalone_jar=True)
        ci.checksums(self.assets)
        with self.assertRaisesRegex(ValueError, "Standalone JAR"):
            ci.verify_assets(self.assets, self.root)

    def test_rehashed_bundle_cannot_hide_wrong_version_or_jar(self):
        _, _, targets = ci.configuration(self.root)
        for target in targets:
            self.bundle(target)
        for options in ({"version": "0.8.0"}, {"bad_jar": True}):
            with self.subTest(options=options):
                self.bundle(targets[0], **options)
                ci.checksums(self.assets)
                with self.assertRaises(ValueError):
                    ci.verify_assets(self.assets, self.root)

    def test_unexpected_files_and_empty_release_fail(self):
        with self.assertRaises(ValueError):
            ci.checksums(self.assets)
        with self.assertRaises(ValueError):
            ci.verify_assets(self.assets, self.root)
        (self.assets / "unexpected.txt").write_text("extra", encoding="utf-8")
        with self.assertRaises(ValueError):
            ci.verify_assets(self.assets, self.root)


if __name__ == "__main__":
    unittest.main()
