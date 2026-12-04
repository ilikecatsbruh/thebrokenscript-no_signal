# No Signal

A standalone NeoForge 1.21.1 horror-event addon for **The Broken Script**.

## Original No Signal entities

- `no_signal:signal_tv` — an independent broadcast-TV entity.
- `no_signal:signal_stalker` — an original tall, thin hunter with its own entity class, model, renderer, attributes and melee AI. It actively hunts players and gradually accelerates during a chase.

The hunter is entirely implemented in this addon. It does not reuse or subclass any entity from The Broken Script. The original mod remains a required runtime dependency and can still be referenced through public registry IDs or commands.

## Events

- Signal TV encounter
- Circuit Hunt (spawns `no_signal:signal_stalker`)
- Distant sound
- Backrooms echo
- Fake chat

## Commands

Operator only:

- `/nosignal list`
- `/nosignal trigger <event>`
- `/nosignal trigger <event> <player>`

## Build

Minecraft 1.21.1 · NeoForge 21.1.x · Java 21 · ModDevGradle · official Mojang mappings.

```bash
./gradlew build
```

The Broken Script JAR is never bundled, copied, decompiled or compiled against. For local testing, place your own copy in `run/mods/`; the `run/` directory is gitignored.
