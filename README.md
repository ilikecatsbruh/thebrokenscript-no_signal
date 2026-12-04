# No Signal

A standalone NeoForge 1.21.1 horror-event addon for **The Broken Script**.

- **Mod ID:** `no_signal`
- **Minecraft:** 1.21.1
- **NeoForge:** 21.1.x
- **Java:** 21
- **Build:** ModDevGradle, official Mojang mappings

## Current events

- **Signal TV:** spawns a standalone No Signal TV entity.
- **Circuit Hunt:** resolves configured entity registry IDs (default `thebrokenscript:circuit`) and spawns the selected entity at a safe position behind or beside the target. When the resolved entity is a vanilla `Mob`, the addon sets its target to the player using the public Mob API.
- **Distant Sound:** plays a sound at a distant position.
- **Backrooms Echo:** plays a low cave resonance at an offset position to suggest impossible space.
- **Fake Chat:** sends an unsettling fake system-chat line.

All events are selected by a weighted scheduler, with a global interval and per-player cooldown. Creative and spectator players are excluded by default.

## Commands

Requires permission level 2 (operator):

- `/nosignal list`
- `/nosignal trigger <event>`
- `/nosignal trigger <event> <player>`

## Configuration

The common config is generated under `config/no_signal-common.toml`.

The default entity ID list includes `thebrokenscript:circuit` and a deliberately invalid second placeholder. Replace the placeholder with the second entity's real registry ID, discovered through in-game `/summon` tab completion. Unknown IDs are skipped with a warning; they do not crash the game.

## Dependency policy

The Broken Script is a required runtime dependency, ordered AFTER. Its JAR is never included, copied, decompiled, or compiled against. This addon only uses vanilla/NeoForge APIs and public registry identifiers. Put your own copy of The Broken Script in `run/mods/` for local testing. The entire `run/` directory is gitignored.

## Build

Requires JDK 21.

```bash
./gradlew build
```

The distributable JAR is in `build/libs/`.
