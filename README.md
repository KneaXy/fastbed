<img src="logo.png" alt="FastBed logo" width="128">

# FastBed

**Your bed is already checked. Why search for a random spawn as well?**

When a player with a bed dies, Minecraft first checks the bed, then still searches for a random spawn point that it does not use. If that search has to generate new terrain, the whole server can freeze for a moment. This is a known Minecraft bug: [MC-263407](https://bugs.mojang.com/browse/MC-263407).

FastBed skips that useless search. Players respawn at the same place, just faster.

## Results
Minecraft 1.16.5. Time the server takes to respawn a player who has a bed (median of 15 respawns, new world, no other content mods):

| `spawnRadius` | Without FastBed | With FastBed |
|---|---|---|
| 10 (default) | 4.1 ms | 3.7 ms |
| 1000 | 1104 ms | 4.0 ms |
| 10000 | 286 ms | 3.3 ms |

The slowest respawn went from 7.7 seconds to 0.05 seconds. Your results will depend on your computer, world and mods.

### Other Minecraft versions
Same test with `spawnRadius` 1000. Without FastBed, each median uses 3 to 10 respawns because they are slow.

| Minecraft | Without FastBed | With FastBed |
|---|---|---|
| 1.18.2 Forge | 1519 ms | 14 ms |
| 1.19.2 Forge | 1325 ms | 22 ms |
| 1.19.2 Fabric | 960 ms | 48 ms |
| 1.20.1 Forge | 875 ms | 31 ms |
| 1.20.1 Fabric | 1188 ms | 27 ms |
| 1.21.1 Fabric | 2002 ms | 8 ms |
## When is it useful?
- Your world or modpack uses a **large `spawnRadius`**
- With the default value (10), the difference is very small

To check your value, use `/gamerule spawnRadius`.

## Features
- Works with beds, respawn points set with `/spawnpoint`, and when you come back from the End
- If the bed is missing or blocked, the game works as usual
- In 1.21.1, the game also repeats the search when you have **no bed**: FastBed skips the second one
- Works in single player and on servers
- No settings

## Installation
Choose the file for your Minecraft version and mod loader. Fabric API is not needed.

| Minecraft | Forge | Fabric |
|---|---|---|
| 1.21.1 | - | yes |
| 1.20.1 | 47 | yes |
| 1.19.2 | 43 | yes |
| 1.18.2 | 40 | - |
| 1.16.5 | 36.2.42 | - |
- **Single player:** install it in your game.
- **Server:** install it on the server only. Players do not need it.

For respawns without a bed, see [Instant Spawn Points](https://www.curseforge.com/minecraft/mc-mods/instant-spawn-points). Both mods work together.

## Building

This branch contains the files for Minecraft 1.18.2 to 1.21.1. The 1.16.5 version is in the `main` branch.

The project does not use Gradle. On Windows, you need PowerShell 7, a JDK (21 to 25), and each game version installed and started once with its loader:

```powershell
./build.ps1
```

To build a single version, add `-Only 1.20.1`. If your game is not in the default CurseForge folder, add `-Install "path\to\Install"`. The files are created in `build`.

- `common`: code used by every version
- `before-1.21` and `since-1.21`: the parts that depend on the Minecraft version
- `forge` and `fabric`: what each mod loader needs

The code uses Mojang's official names. The script translates them for each mod loader with `tools/Remap.java`.
## Reporting a bug

Open an issue with your Minecraft and mod loader versions, your mod list and the `logs/latest.log` file. Remove any private information from the log first.

## License

The source code is public, but this is **not** an open source license. See [LICENSE](LICENSE).

You can read the code, change it for your own use, and share the original mod with credit, including in modpacks. Please ask before publishing a modified version or reusing the code in another project.

Designed and tested by KneaXy, with code written by AI tools (Claude and Codex).
