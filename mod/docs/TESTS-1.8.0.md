# Stillwater 1.8.0 · NeoForge multiplayer tests

One client Universal JAR was tested against each corresponding local vanilla dedicated server. These are independent Minecraft Java clients and servers running on Linux with offline test profiles. The server did not load Stillwater. Authentication, public server rules, anti-cheat, proxies, third-party mod packs and native Windows or macOS launches were outside this test.

**SHA-256** `01f73b2f888a72995d7bca847052fabaec3266bc9f0c102153f512ade2434479`

## Test procedure

1. Run the packaged client mod and a separate test driver. Join the matching server over loopback. Confirm the client selected the expected version.
2. Open a chest, trigger Sort all and reopen it. Verify four occupied slots at the front, cod first, 75 dirt, three diamonds and no gaps. Open the planner and verify the source hints for the registered enchantments.
3. Supply two recorded book locations to the fetch routine. Retrieve two Power IV books, including one through a visible gap, cross a one-block obstacle and return to the starting point. Peak Y is measured from a starting height of 64.
4. Use the anvil preview and confirmation buttons. Check that Power V and the remaining levels persist in the server's player data.
5. Start fishing with J. Check that the hook enters the water and a reel-in consumes one point of rod durability. Fishing ticks include setup time. This is a functional check, not a speed benchmark.

The driver uses the planner's internal target selection and supplies container records. It does not simulate every mouse action or verify every optional setting. Only use automation where permitted.

## Connection note for Minecraft 1.21.9

An initial login failed with a duplicate NeoForge vanilla_filter handler before gameplay. The same JAR and NeoForge build then passed two complete runs on fresh servers. A separate NeoForge client without Stillwater also connected successfully. The cause of the first failure remains unconfirmed. Results below use the second successful run.

## Results

The NeoForge column lists the exact builds tested. Eight Minecraft versions were tested with beta loader builds. A Stillwater release does not change the support status of the loader.

| Minecraft | NeoForge | Sort | Book guide | Fetch peak Y | Anvil levels | Fishing ticks |
| --- | --- | --- | --- | --- | --- | --- |
| 26.4.1 | 26.4.1.5-beta | Pass | Pass | 65.25 | 50 → 45 | 115 |
| 26.4 | 26.4.0.34-beta | Pass | Pass | 65.25 | 50 → 45 | 149 |
| 26.3 | 26.3.0.119 | Pass | Pass | 65.25 | 50 → 45 | 359 |
| 26.2 | 26.2.0.95 | Pass | Pass | 65.25 | 50 → 45 | 104 |
| 26.1.2 | 26.1.2.130 | Pass | Pass | 65.25 | 50 → 45 | 302 |
| 26.1.1 | 26.1.1.15-beta | Pass | Pass | 65.25 | 50 → 45 | 179 |
| 26.1 | 26.1.0.19-beta | Pass | Pass | 65.25 | 50 → 45 | 96 |
| 1.21.11 | 21.11.48 | Pass | Pass | 65.25 | 50 → 45 | 68 |
| 1.21.10 | 21.10.64 | Pass | Pass | 65.25 | 50 → 45 | 264 |
| 1.21.9 | 21.9.16-beta | Pass | Pass | 65.25 | 50 → 45 | 353 |
| 1.21.8 | 21.8.57 | Pass | Pass | 65.25 | 50 → 45 | 235 |
| 1.21.7 | 21.7.25-beta | Pass | Pass | 65.25 | 50 → 45 | 326 |
| 1.21.6 | 21.6.20-beta | Pass | Pass | 65.25 | 50 → 45 | 100 |
| 1.21.5 | 21.5.101 | Pass | Pass | 65.25 | 50 → 45 | 339 |
| 1.21.4 | 21.4.161 | Pass | Pass | 65.25 | 50 → 45 | 370 |
| 1.21.3 | 21.3.100 | Pass | Pass | 65.25 | 50 → 45 | 131 |
| 1.21.2 | 21.2.1-beta | Pass | Pass | 65.25 | 50 → 45 | 172 |
| 1.21.1 | 21.1.268 | Pass | Pass | 65.25 | 50 → 45 | 351 |
| 1.21 | 21.0.167 | Pass | Pass | 65.25 | 50 → 45 | 351 |
