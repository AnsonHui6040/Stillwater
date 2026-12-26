# Stillwater 1.9 · Universal JAR multiplayer tests

All 56 combinations used the same file, `Stillwater-1.9-universal.jar`.

**SHA-256** `b5c8ab0a5df6340f1646392f3d4b534db3f370f4085b961dfc1388c89cb9fdaf`

Each run used a fresh Linux client profile, a separate test driver and a matching vanilla dedicated server on loopback. The server ran without Stillwater. For each client, the log identified the selected loader and game variant. The file installed in the client was compared with the distribution after the test.

## What was checked

1. Sort a mixed chest, close it and reopen it. Check that four occupied slots come first, with cod first, 75 dirt and three diamonds. Check the planner’s book source hints.
2. Supply two known chest locations. Retrieve two Power IV books, access a chest through a visible gap, cross a one-block obstacle and return to the starting point at Y=64.
3. Preview the anvil operation and confirm it. Verify Power V and 45 remaining levels in the saved server data.
4. Toggle fishing with J. Check that the hook enters the water, the client reels in and the saved rod durability decreases by one. Timing includes setup and varies with the bite.

The driver supplies container records and selects a planner target internally. Coverage excludes arbitrary terrain, manual testing of every control, Microsoft sign-in, third-party servers and mod packs, anti-cheat, proxies and native Windows or macOS launches.

## Connection note

On Minecraft 1.21.3 (NeoForge 21.3.100) and 26.1 (NeoForge 26.1.0.19-beta), one login per version ended before gameplay with `Duplicate handler name: neoforge:vanilla_filter`. On each version, a control client without Stillwater or the test driver connected. Two fresh runs per version with the same Stillwater JAR and corresponding NeoForge build then passed all checks. The cause of the initial disconnects is unconfirmed. The table uses the second successful run on each version.

## Results

For Fabric the build column identifies Fabric API with Fabric Loader 0.20.1. For Forge and NeoForge it identifies the loader build. Beta labels refer to the loader. [Forge](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.21.3.html) skips Minecraft 1.21.2.

| Minecraft | Loader | Build | Sort | Book guide | Fetch peak Y | Anvil levels | Fishing ticks |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 26.4.1 | Fabric | 0.170.1+26.4.1 | Pass | Pass | 65.25 | 50 → 45 | 105 |
| 26.4.1 | NeoForge | 26.4.1.5-beta | Pass | Pass | 65.25 | 50 → 45 | 54 |
| 26.4.1 | Forge | 68.0.2 (beta) | Pass | Pass | 65.25 | 50 → 45 | 112 |
| 26.4 | Fabric | 0.169.3+26.4 | Pass | Pass | 65.25 | 50 → 45 | 222 |
| 26.4 | NeoForge | 26.4.0.34-beta | Pass | Pass | 65.25 | 50 → 45 | 333 |
| 26.4 | Forge | 67.0.8 (beta) | Pass | Pass | 65.25 | 50 → 45 | 368 |
| 26.3 | Fabric | 0.170.0+26.3 | Pass | Pass | 65.25 | 50 → 45 | 229 |
| 26.3 | NeoForge | 26.3.0.119 | Pass | Pass | 65.25 | 50 → 45 | 121 |
| 26.3 | Forge | 66.1.13 | Pass | Pass | 65.25 | 50 → 45 | 202 |
| 26.2 | Fabric | 0.161.2+26.2 | Pass | Pass | 65.25 | 50 → 45 | 109 |
| 26.2 | NeoForge | 26.2.0.95 | Pass | Pass | 65.25 | 50 → 45 | 227 |
| 26.2 | Forge | 65.1.10 | Pass | Pass | 65.25 | 50 → 45 | 378 |
| 26.1.2 | Fabric | 0.155.5+26.1.2 | Pass | Pass | 65.25 | 50 → 45 | 88 |
| 26.1.2 | NeoForge | 26.1.2.130 | Pass | Pass | 65.25 | 50 → 45 | 285 |
| 26.1.2 | Forge | 64.1.8 | Pass | Pass | 65.25 | 50 → 45 | 150 |
| 26.1.1 | Fabric | 0.145.4+26.1.1 | Pass | Pass | 65.25 | 50 → 45 | 146 |
| 26.1.1 | NeoForge | 26.1.1.15-beta | Pass | Pass | 65.25 | 50 → 45 | 161 |
| 26.1.1 | Forge | 63.0.2 (beta) | Pass | Pass | 65.25 | 50 → 45 | 307 |
| 26.1 | Fabric | 0.145.1+26.1 | Pass | Pass | 65.25 | 50 → 45 | 296 |
| 26.1 | NeoForge | 26.1.0.19-beta | Pass | Pass | 65.25 | 50 → 45 | 201 |
| 26.1 | Forge | 62.0.9 (beta) | Pass | Pass | 65.25 | 50 → 45 | 318 |
| 1.21.11 | Fabric | 0.141.7+1.21.11 | Pass | Pass | 65.25 | 50 → 45 | 356 |
| 1.21.11 | NeoForge | 21.11.48 | Pass | Pass | 65.25 | 50 → 45 | 188 |
| 1.21.11 | Forge | 61.2.6 | Pass | Pass | 65.25 | 50 → 45 | 267 |
| 1.21.10 | Fabric | 0.138.4+1.21.10 | Pass | Pass | 65.25 | 50 → 45 | 272 |
| 1.21.10 | NeoForge | 21.10.64 | Pass | Pass | 65.25 | 50 → 45 | 313 |
| 1.21.10 | Forge | 60.1.18 | Pass | Pass | 65.25 | 50 → 45 | 276 |
| 1.21.9 | Fabric | 0.134.1+1.21.9 | Pass | Pass | 65.25 | 50 → 45 | 363 |
| 1.21.9 | NeoForge | 21.9.16-beta | Pass | Pass | 65.25 | 50 → 45 | 182 |
| 1.21.9 | Forge | 59.0.5 (beta) | Pass | Pass | 65.25 | 50 → 45 | 119 |
| 1.21.8 | Fabric | 0.136.1+1.21.8 | Pass | Pass | 65.25 | 50 → 45 | 311 |
| 1.21.8 | NeoForge | 21.8.57 | Pass | Pass | 65.25 | 50 → 45 | 344 |
| 1.21.8 | Forge | 58.1.26 | Pass | Pass | 65.25 | 50 → 45 | 154 |
| 1.21.7 | Fabric | 0.129.0+1.21.7 | Pass | Pass | 65.25 | 50 → 45 | 243 |
| 1.21.7 | NeoForge | 21.7.25-beta | Pass | Pass | 65.25 | 50 → 45 | 269 |
| 1.21.7 | Forge | 57.0.3 (beta) | Pass | Pass | 65.25 | 50 → 45 | 283 |
| 1.21.6 | Fabric | 0.128.2+1.21.6 | Pass | Pass | 65.25 | 50 → 45 | 185 |
| 1.21.6 | NeoForge | 21.6.20-beta | Pass | Pass | 65.25 | 50 → 45 | 181 |
| 1.21.6 | Forge | 56.0.9 (beta) | Pass | Pass | 65.25 | 50 → 45 | 76 |
| 1.21.5 | Fabric | 0.128.2+1.21.5 | Pass | Pass | 65.25 | 50 → 45 | 118 |
| 1.21.5 | NeoForge | 21.5.101 | Pass | Pass | 65.25 | 50 → 45 | 388 |
| 1.21.5 | Forge | 55.1.18 | Pass | Pass | 65.25 | 50 → 45 | 91 |
| 1.21.4 | Fabric | 0.119.4+1.21.4 | Pass | Pass | 65.25 | 50 → 45 | 250 |
| 1.21.4 | NeoForge | 21.4.161 | Pass | Pass | 65.25 | 50 → 45 | 133 |
| 1.21.4 | Forge | 54.1.22 | Pass | Pass | 65.25 | 50 → 45 | 200 |
| 1.21.3 | Fabric | 0.114.1+1.21.3 | Pass | Pass | 65.25 | 50 → 45 | 190 |
| 1.21.3 | NeoForge | 21.3.100 | Pass | Pass | 65.25 | 50 → 45 | 296 |
| 1.21.3 | Forge | 53.1.16 | Pass | Pass | 65.25 | 50 → 45 | 311 |
| 1.21.2 | Fabric | 0.106.1+1.21.2 | Pass | Pass | 65.25 | 50 → 45 | 318 |
| 1.21.2 | NeoForge | 21.2.1-beta | Pass | Pass | 65.25 | 50 → 45 | 133 |
| 1.21.1 | Fabric | 0.116.19+1.21.1 | Pass | Pass | 65.25 | 50 → 45 | 335 |
| 1.21.1 | NeoForge | 21.1.268 | Pass | Pass | 65.25 | 50 → 45 | 348 |
| 1.21.1 | Forge | 52.1.22 | Pass | Pass | 65.25 | 50 → 45 | 200 |
| 1.21 | Fabric | 0.102.0+1.21 | Pass | Pass | 65.25 | 50 → 45 | 274 |
| 1.21 | NeoForge | 21.0.167 | Pass | Pass | 65.25 | 50 → 45 | 209 |
| 1.21 | Forge | 51.0.33 (beta) | Pass | Pass | 65.25 | 50 → 45 | 70 |
