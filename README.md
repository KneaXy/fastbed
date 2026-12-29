<img src="logo.png" alt="FastBed logo" width="128">

# FastBed

**Your bed is already checked. Why search for a random spawn as well?**

When a player with a bed dies, Minecraft first checks the bed, then still searches for a random spawn point that it does not use. If that search has to generate new terrain, the whole server can freeze for a moment. This is a known Minecraft bug: [MC-263407](https://bugs.mojang.com/browse/MC-263407).

FastBed skips that useless search. Players respawn at the same place, just faster.

## Results
Time the server takes to respawn a player who has a bed (median of 15 respawns, new world, no other content mods):

| `spawnRadius` | Without FastBed | With FastBed |
|---|---|---|
| 10 (default) | 4.1 ms | 3.7 ms |
| 1000 | 1104 ms | 4.0 ms |
| 10000 | 286 ms | 3.3 ms |

The slowest respawn went from 7.7 seconds to 0.05 seconds. Your results will depend on your computer, world and mods.

## When is it useful?
- Your world or modpack uses a **large `spawnRadius`**
- With the default value (10), the difference is very small

To check your value, use `/gamerule spawnRadius`.

## Features
- Works with beds, respawn points set with `/spawnpoint`, and when you come back from the End
- If the bed is missing or blocked, the game works as usual
- Works in single player and on servers
- No settings

## Installation

This branch is for Minecraft 1.16.5. For 1.18.2, 1.19.2, 1.20.1 and 1.21.1, see the [`1.18-1.21` branch](https://github.com/KneaXy/fastbed/tree/1.18-1.21).

Minecraft **1.16.5** with Forge **36.2.42**.
- **Single player:** install it in your game.
- **Server:** install it on the server only. Players do not need it.

FastBed does not change respawns without a bed. For those, see [Instant Spawn Points](https://www.curseforge.com/minecraft/mc-mods/instant-spawn-points). Both mods work together.

## Building

The project does not use Gradle. On Windows, with PowerShell 7, a JDK (9 to 25) and Forge 1.16.5-36.2.42 already installed and started once:

```powershell
./build.ps1
```

If your game is not in the default CurseForge folder, add `-Libraries "path\to\libraries"`. The file is created in `build`.

The code uses SRG names such as `func_75069_d`, because it is compiled directly against the installed game.

## Reporting a bug

Open an issue with your Forge version, your mod list and the `logs/latest.log` file. Remove any private information from the log first.

## License

The source code is public, but this is **not** an open source license. See [LICENSE](LICENSE).

You can read the code, change it for your own use, and share the original mod with credit, including in modpacks. Please ask before publishing a modified version or reusing the code in another project.

Designed and tested by KneaXy, with code written by AI tools (Claude and Codex).
