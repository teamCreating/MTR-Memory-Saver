# NF265 0.4.9 In-Game Evidence Screenshots

All screenshots below were captured natively via `F2` from isolated `official-nf265` clients running **Minecraft `1.21.1`**, **NeoForge `21.1.265`**, **Java `21.0.11`**, **Official MTR `4.1.0-beta.2`** (`ff2b753d...`), and **MTR Memory Saver `0.4.9`** (JAR SHA-256 `3239b9395719da0dc8fd75b13584a7f410b880a6f27bb698af1af5e984c07c08`) with `-Xms512M -Xmx3072M`.

| Screenshot | Captured Scenario | Process PID & Exit | Notes |
| :--- | :--- | :--- | :--- |
| `v049-mods-screen.png` | NeoForge `ModListScreen` (`MTR Memory Saver 0.4.9` selected, no test probe installed) | PID `3872`, exit `0` | Shows `pack.png` (`512x512` RGBA, `logoBlur=false`), `ModID: mtr_memory_sharing`, `Version: 0.4.9`, homepage link, and updated description (`477481` B, SHA-256 `1d6d0c3ba9e2c9a3af6e714999f7b9b0bc2a433ccc86505efa0e238303c273c2`) |
| `v049-ingame-f3-3gb.png` | All 16 native-catalogue packs in `Vehicle Acceptance 1_21_1` with `F3` HUD (`-Xmx3072M`) | PID `5932`, exit `0` | `1,092` vehicle declarations / `1,091` unique IDs settled (`native-observer.json` heap used `2,221,645,328` B = `2.07 GiB` / `3072 MiB`); renders `neoforge-21.1.265`, `Allocated: 100% 3072MB`, and two-car `DC01 Update` train (`197691` B, SHA-256 `7d107b9fab0cb543211a9017eb43867dfe6a3136cf48e71743ec28e67c08fdd7`) |
| `v049-ingame-train.png` | Clean `F1` in-world view (`-55.5, 4.5, 20.5`, `-Xmx3072M`, all 16 packs) | PID `31244`, exit `0` | Shows complete two-car `DC01 Update` consist (`native-observer.json` heap used `2,843,738,112` B = `2.65 GiB` / `3072 MiB`) after `F3+T`-free cold start (`158399` B, SHA-256 `063c3e8b18a7a5da9a2e80f4f7c4a65acbc325c469536abe0b43a1b05754ea71`) |

Note: These live screenshots establish `0.4.9` mod metadata presentation, `-Xmx3072M` 16-pack loading, and representative `DC01` visibility in the isolated acceptance world; full-catalog vehicle visual/interaction coverage, 48-JVM controlled performance, and 2-hour route endurance remain separate gates.
