# No Signal

A standalone NeoForge 1.21.1 horror addon for The Broken Script.

**Mod ID:** `no_signal`  
**Display name:** No Signal  
**Minecraft:** 1.21.1  
**NeoForge:** 21.1.x  
**Java:** 21

## Features
- Weighted, configurable server-side horror event scheduler.
- Distant watcher, distant audio, fake chat and torch anomalies.
- Signal TV encounters with a custom screen texture and broadcast audio.
- Surreal liminal/backrooms ambience and spatial echo events.
- Optional client-side jumpscare flash with accessibility controls.
- Operator commands: `/nosignal list` and `/nosignal trigger <event> [player]`.

## Dependency policy
The Broken Script is a required runtime dependency, ordered AFTER. Its JAR is never included or compiled against. This addon uses only vanilla/NeoForge APIs and public registry identifiers. Put your own copy of The Broken Script in `run/mods/` for local testing; `run/` is gitignored.

The second monster registry ID is intentionally configurable. Replace the placeholder in the generated config with the ID discovered using in-game summon tab completion.

## Build
Requires JDK 21.

```bash
./gradlew build
```

The distributable JAR is in `build/libs/`.

## Signal assets
The addon owns all files under `assets/no_signal/`. The TV texture and broadcast audio are independent assets; no files are extracted from The Broken Script.
