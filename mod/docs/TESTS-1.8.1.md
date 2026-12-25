# Stillwater 1.8.1 · Forge multiplayer tests

One client Universal JAR was tested against each corresponding local vanilla dedicated server. These are independent Minecraft Java clients and servers running on Linux with offline test profiles. The server did not load Stillwater. Authentication, public server rules, anti-cheat, proxies, third-party mod packs and native Windows or macOS launches were outside this test.

**SHA-256** `9a51312e3f27fcf32f5f6af8519c1122e8f892174a314e6832c7658e46ee34fc`

## Test procedure

1. Run the packaged client mod and a separate test driver. Join the matching server over loopback. Confirm the client selected the expected version.
2. Open a chest, trigger Sort all and reopen it. Check that the Sort translation resolves. Verify four occupied slots at the front, cod first, 75 dirt, three diamonds and no gaps. Open the planner and verify the source hints for the registered enchantments.
3. Supply two recorded book locations to the fetch routine. Retrieve two Power IV books, including one through a visible gap, cross a one-block obstacle and return to the starting point. Peak Y is measured from a starting height of 64.
4. Use the anvil preview and confirmation buttons. Check that Power V and the remaining levels persist in the server's player data.
5. Start fishing with J. Check that the hook enters the water and a reel-in consumes one point of rod durability. Fishing ticks include setup time. These timings vary with fishing conditions.

The driver uses the planner's internal target selection and supplies container records. It does not simulate every mouse action or verify every optional setting. Only use automation where permitted.

## Results

The Forge column lists the exact loader builds tested. A beta label records the status reported by Forge’s own version checker during testing. Stillwater 1.8.1 is a release. The [Forge version list](https://files.minecraftforge.net/net/minecraftforge/forge/index_1.21.3.html) skips Minecraft 1.21.2. Use Fabric or NeoForge for that version.

| Minecraft | Forge | Sort | Book guide | Fetch peak Y | Anvil levels | Fishing ticks |
| --- | --- | --- | --- | --- | --- | --- |
| 26.4.1 | 26.4.1-68.0.2 (beta) | Pass | Pass | 65.25 | 50 → 45 | 165 |
| 26.4 | 26.4-67.0.8 (beta) | Pass | Pass | 65.25 | 50 → 45 | 134 |
| 26.3 | 26.3-66.1.13 | Pass | Pass | 65.25 | 50 → 45 | 169 |
| 26.2 | 26.2-65.1.10 | Pass | Pass | 65.25 | 50 → 45 | 259 |
| 26.1.2 | 26.1.2-64.1.8 | Pass | Pass | 65.25 | 50 → 45 | 288 |
| 26.1.1 | 26.1.1-63.0.2 (beta) | Pass | Pass | 65.25 | 50 → 45 | 323 |
| 26.1 | 26.1-62.0.9 (beta) | Pass | Pass | 65.25 | 50 → 45 | 226 |
| 1.21.11 | 1.21.11-61.2.6 | Pass | Pass | 65.25 | 50 → 45 | 223 |
| 1.21.10 | 1.21.10-60.1.18 | Pass | Pass | 65.25 | 50 → 45 | 122 |
| 1.21.9 | 1.21.9-59.0.5 (beta) | Pass | Pass | 65.25 | 50 → 45 | 143 |
| 1.21.8 | 1.21.8-58.1.26 | Pass | Pass | 65.25 | 50 → 45 | 354 |
| 1.21.7 | 1.21.7-57.0.3 (beta) | Pass | Pass | 65.25 | 50 → 45 | 224 |
| 1.21.6 | 1.21.6-56.0.9 (beta) | Pass | Pass | 65.25 | 50 → 45 | 191 |
| 1.21.5 | 1.21.5-55.1.18 | Pass | Pass | 65.25 | 50 → 45 | 169 |
| 1.21.4 | 1.21.4-54.1.22 | Pass | Pass | 65.25 | 50 → 45 | 286 |
| 1.21.3 | 1.21.3-53.1.16 | Pass | Pass | 65.25 | 50 → 45 | 99 |
| 1.21.1 | 1.21.1-52.1.22 | Pass | Pass | 65.25 | 50 → 45 | 177 |
| 1.21 | 1.21-51.0.33 (beta) | Pass | Pass | 65.25 | 50 → 45 | 117 |
