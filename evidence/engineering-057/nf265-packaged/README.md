# NF265 0.4.9 Release Artifact Binding

The 0.4.9 `official-nf265` artifact, SHA-256 `3239b9395719da0dc8fd75b13584a7f410b880a6f27bb698af1af5e984c07c08`, passes a fresh packaged NeoForge 21.1.265 client with 24 lifecycle, 18 strict-resource, and 27 OBJ checks (69 checks total). Its text workspace settles cleanly (`used_bytes == 0`, `waiting_requests == 0`) and the owned JVM exits with code `0`.

A separate same-version wrong-MTR-binary negative-control client throws `MixinInitialisationError` (`Loaded MTR fingerprint does not match the audited build target`) and exits with code `1` before vehicle registration. Both generated `acceptance.jfr` recordings pass the JDK 21 `jfr summary` reader.

`assessment.json` binds these version-specific packaged outcomes into `config/delivery-evidence.json` (`bundleSupport` / `docs/VALIDATION.json`). Full 20-reload endurance (`0.4.8` `engineering-056`), 48-JVM controlled performance, 2-hour route, and full-catalog vehicle interaction remain separate evidence gates.
