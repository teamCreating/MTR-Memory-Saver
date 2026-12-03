# MTR 4.0.5 experiment evidence

The [fixture catalogue](fixture-catalogue.json) records five original packs by
SHA-256. Each archive passes a full ZIP read. Its MTR descriptor parses as
standard JSON and the five descriptors declare 96 vehicles in total. The
native registry count includes the assets installed by MTR itself.

The [packaged audits](runtime-audits.json) record one Fabric 1.20.4 client and
two wrong-binary controls. On the positive client the legacy MTR lookup returned
the exact decoded text for a 10,816,718-code-unit BBModel and a 22,111,184-code-unit
OBJ. The second lookup for each matched the expected SHA-256, added one cache hit,
and triggered no additional read. The title snapshot records 519 declarations
and 518 distinct IDs. Its JFR is readable and the client exited 0.

There was one Windows file-sharing error while publishing a probe snapshot.
Fresh snapshots and both text-audit requests completed afterward.

Each negative control changes only the official MTR ZIP comment. On Fabric
1.20.4 and 1.20.1 the packaged companion rejects the changed bytes before
resource reload, exits 1, and produces a readable JFR.
