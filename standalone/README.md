# Standalone RTS for Android

This directory is the clean-room replacement track for the former game-data-dependent port. It is an original RTS project inspired by broad genre mechanics (base building, battalions, resource control, army composition and siege warfare). It must not use BFME/LOTR game data, source assets, extracted archives, names, maps, dialogue, music, models, textures or other proprietary material.

## Product target

- Primary device: Samsung Galaxy Tab S10 FE (Android, ARM64).
- Offline single-player first; no account or network requirement.
- Landscape, touch-first controls, scalable UI and readable battlefield.
- Buildable through GitHub-hosted Actions; no local PC required from the player.
- Original art, audio, faction names, unit names, maps and writing.

## Technical direction for the first prototype

Use a small native Android application with Kotlin and a custom Canvas renderer for the first 2D vertical slice. This avoids carrying the legacy SAGE/Generals engine and its game-data assumptions into the new product. Keep simulation logic independent from rendering so a more capable renderer can replace Canvas later without rewriting game rules.

Initial simulation:
- Fixed-step simulation (target 20 ticks/second) with rendering independent of simulation.
- Tile/grid battlefield with walkable terrain, obstacles and build zones.
- Entity-component-like data model for units, structures, resources and orders.
- Deterministic movement/combat rules where practical.
- Touch selection, tap-to-move, multi-select and contextual command panel.
- Save format versioned from the first milestone.

## First playable slice (MVP)

1. One original skirmish map.
2. Two original factions with distinct visual palettes and unit roles.
3. Headquarters, resource structure and barracks.
4. Three unit roles: infantry, ranged and cavalry.
5. Resource income, building costs, unit production and population cap.
6. Basic attack/move/hold orders and simple enemy AI.
7. Victory/defeat conditions and pause/speed controls.

Do not implement campaign, online multiplayer, hero progression, voice acting or large-scale asset packs before the skirmish loop is playable.

## Engineering rules

- Keep all new code under `standalone/`; do not modify the legacy engine or `bfme` branch.
- No downloaded game assets or proprietary content.
- Prefer procedural placeholder art for the first vertical slice; replace it only with original commissioned/generated assets with suitable rights.
- Add unit tests for economy, production, pathing and combat calculations.
- Build a debug APK and verify installation/launch before adding more gameplay.
- Record build artifacts and SHA-256 checksums; never claim a playable game based only on a successful APK build.
