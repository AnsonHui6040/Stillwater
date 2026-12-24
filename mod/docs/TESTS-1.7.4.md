# Stillwater 1.7.4 Universal · Multiplayer verification

All 19 tests used the same client JAR with Fabric Loader 0.20.1 on Linux. Each run started a separate vanilla Java dedicated server on loopback, using a fresh world and an offline test account. A test-only client harness operated the mod. The harness is excluded from the download.

- Fishing required a cast and automatic reel, confirmed by the server's saved rod durability.
- Storage required sorting a mixed chest, closing it and checking the compacted stacks and item counts on reopening.
- The planner test checked that every registered vanilla enchantment had a source, including specific checks for Mending, Power and Wind Burst.
- Retrieval required opening a chest through a gap, stepping up one block, collecting both books and returning to the starting point.
- The anvil combined two Power IV books into Power V. Saved player data confirmed the book and the change from level 50 to 45.

These runs cover the listed vanilla scenarios. Public server rules, anti-cheat plugins and custom data packs may affect behavior.

| Minecraft | Fabric API | Fishing | Storage | Book Wiki | Retrieval | Anvil |
|---|---|---|---|---|---|---|
| 26.4.1 | 0.170.1+26.4.1 | Pass | Pass | Pass | Pass | Pass |
| 26.4 | 0.169.3+26.4 | Pass | Pass | Pass | Pass | Pass |
| 26.3 | 0.170.0+26.3 | Pass | Pass | Pass | Pass | Pass |
| 26.2 | 0.161.2+26.2 | Pass | Pass | Pass | Pass | Pass |
| 26.1.2 | 0.155.5+26.1.2 | Pass | Pass | Pass | Pass | Pass |
| 26.1.1 | 0.145.4+26.1.1 | Pass | Pass | Pass | Pass | Pass |
| 26.1 | 0.145.1+26.1 | Pass | Pass | Pass | Pass | Pass |
| 1.21.11 | 0.141.7+1.21.11 | Pass | Pass | Pass | Pass | Pass |
| 1.21.10 | 0.138.4+1.21.10 | Pass | Pass | Pass | Pass | Pass |
| 1.21.9 | 0.134.1+1.21.9 | Pass | Pass | Pass | Pass | Pass |
| 1.21.8 | 0.136.1+1.21.8 | Pass | Pass | Pass | Pass | Pass |
| 1.21.7 | 0.129.0+1.21.7 | Pass | Pass | Pass | Pass | Pass |
| 1.21.6 | 0.128.2+1.21.6 | Pass | Pass | Pass | Pass | Pass |
| 1.21.5 | 0.128.2+1.21.5 | Pass | Pass | Pass | Pass | Pass |
| 1.21.4 | 0.119.4+1.21.4 | Pass | Pass | Pass | Pass | Pass |
| 1.21.3 | 0.114.1+1.21.3 | Pass | Pass | Pass | Pass | Pass |
| 1.21.2 | 0.106.1+1.21.2 | Pass | Pass | Pass | Pass | Pass |
| 1.21.1 | 0.116.19+1.21.1 | Pass | Pass | Pass | Pass | Pass |
| 1.21 | 0.102.0+1.21 | Pass | Pass | Pass | Pass | Pass |

SHA-256 of `Stillwater-1.7.4-fabric-universal.jar`

`6122572e7594590c8ad93b322bd111cc89fb32a8fccdfeb2b2c0238c8f6abecf`
