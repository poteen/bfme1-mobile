# Standalone RTS roadmap

## S0 — Project skeleton
- [ ] Add isolated Android Gradle application under `standalone/android`.
- [ ] Add GitHub-hosted build workflow scoped to `standalone-rts`.
- [ ] App opens to a landscape title/menu screen.
- [ ] Add automated unit-test task for pure simulation code.

Acceptance: APK builds on GitHub-hosted Ubuntu, installs on Android 10+ ARM64 and opens without legacy game data.

## S1 — Battlefield sandbox
- [ ] Render a small original tile map with terrain and obstacles.
- [ ] Add camera pan and zoom.
- [ ] Add touch selection and tap-to-move for a test unit.
- [ ] Show selected-unit state and basic HUD.

Acceptance: the player can pan/zoom, select a unit and move it around the map.

## S2 — Core RTS loop
- [ ] Add headquarters and resource structures.
- [ ] Add resource gathering/income and build costs.
- [ ] Add barracks production queue and population cap.
- [ ] Add infantry, ranged and cavalry prototypes.
- [ ] Add move, attack and hold orders.

Acceptance: player can gather resources, build, train an army and defeat stationary targets.

## S3 — Opponent AI
- [ ] Add enemy base and economy.
- [ ] Add simple AI state machine: gather, build, train, defend, attack.
- [ ] Add victory/defeat rules.

Acceptance: a complete offline skirmish can be won or lost.

## S4 — Content and polish
- [ ] Replace placeholders with original art and sound.
- [ ] Add a second map and faction-specific units/buildings.
- [ ] Add save/resume and accessibility options.
- [ ] Profile frame time, memory and battery on Galaxy Tab S10 FE.

## Out of scope until S3 is complete
- Campaign story, online multiplayer, mod support, advanced hero systems, cinematic cutscenes and large asset libraries.
