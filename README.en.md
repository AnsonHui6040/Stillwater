# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## Language

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
**English**　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## Introduction

**Stillwater** is a client-side Fabric mod. Pick a tool and the enchantments you want. See which chests hold the books, how to combine them and how many levels each step costs. For automatic fishing, aim a rod at the water and right-click.

![Enchantment planner](mod/docs/screenshots/en_us/planner.png)

*The planner shows four goals for a diamond pickaxe. Two Efficiency IV books can make Efficiency V. Stars mark recommended enchantments.*

## Features

Reassign the keys under **Options → Controls → Key Binds → Stillwater**. The interface follows the language you select in Minecraft.

| Default keys | Action |
| :--- | :--- |
| `J` | Auto-fish and lock aim |
| `K` | Auto-eat |
| `Y` | Enchantment planner |

[Default keys · Stillwater](mod/docs/screenshots/en_us/controls.png)

### Fishing, storage and the grindstone

Right-click to cast and start. Reel in manually to stop. Fishing also works in a stationary boat or minecart. Dismounting, switching vehicles or moving more than one block from the starting point stops it.

Open a chest to take enchanted tools, sort catches or deposit by category. Check your bag for matching items before depositing. In the grindstone preview, click gold outlines to exclude items. **Confirming permanently removes non-curse enchantments.**

### Enchantment planner

1. **[Nearby](mod/docs/screenshots/en_us/nearby.png)**　Open and close a chest, barrel or shulker box. Press **Y** to see recorded books within ten blocks in the same dimension. Reopen a container to refresh it. Leaving the world or changing dimensions clears the records.
2. **[Get books](mod/docs/screenshots/en_us/pickup.png)**　Select gear and target levels. Choose **Auto fetch** to review coordinates and slots. Collect books manually or confirm again to walk a flat route. Move or press Esc to cancel.
3. **[Anvil](mod/docs/screenshots/en_us/anvil.png)**　Check the ingredients and level cost for each step. Fetching costs no XP. Open an empty anvil to preview and confirm crafting separately. Completed steps cannot be undone.

<details>
<summary>Detailed walkthrough and troubleshooting</summary>

#### Auto fetch

**Press `Y` to open the enchantment planner. Auto fetch sits immediately left of Close at the bottom of every page.** Fetching books costs no XP. Anvil crafting starts only when you confirm it separately.

1. **Record containers.** Open and close nearby chests, barrels or shulker boxes. The planner uses last-seen contents within 10 blocks in the same dimension. Reopen a container to refresh it. Leaving the world or changing dimensions clears the records.
2. **Choose a goal.** Close other screens, press `Y` and select your gear or **Books only**. Pick enchantments and adjust levels with `− / +`, or select **Use picks**. The planner skips cursed books. Example gear is for estimates only.
3. **Review the list.** From **Enchants**, press **Auto fetch** to see coordinates, slots and book names. To take books manually, open the listed containers and look for gold outlines.
4. **Start walking.** On **Get books**, press **Auto fetch × count**. Your character walks on level ground, opens the containers, takes only the missing books and tries to return to the start. Move or press `Esc` to stop.

| What you see | What to do |
|---|---|
| No button | Check that the title shows `Stillwater 1.7.1`. If `Y` opens another mod, scroll to the Stillwater category in Key Binds and reassign the enchantment planner. |
| Grey button | Read the message below the list. Select a goal first. If all books are in your inventory, go straight to the anvil. |
| Missing books or no records | Move closer, open and close the containers, then press `Y`. Check the listed shortages, supply the missing books or lower the target level. |
| Full inventory or offhand book | Free up enough slots, move offhand books into your inventory and reopen the planner. |
| Fetch stops on the way | Check for a level path to each container. Reopen any container whose contents changed. |

#### Anvil crafting

Already have the materials? Skip fetching. For manual crafting, hover over each step on **Anvil** to see the left and right inputs, result and level cost.

1. Put books and gear in your inventory or hotbar. Press `Y`, select the actual item or **Books only**, then set your goals.
2. Open an anvil, clear both input slots and your cursor, then select **Stillwater · Auto craft preview**.
3. Check the materials, result and total level cost before selecting **Confirm**. A changed cost or result stops the run. **Completed steps cannot be undone.**

#### Fishing, storage and the grindstone

- **Seated fishing**　Sit in a stationary minecart or boat, aim a rod at the water and right-click or press `J`. Dismounting, changing vehicles or moving more than one block from the start stops fishing.
- Right-click to cast and start. Reel in manually to stop. Default keys are `J` for fishing and `K` for auto-eat.
- Open a chest to take enchanted gear, sort catches or store items by category. Matching items you already carry may also be deposited.
- Preview gear at an empty grindstone. Click gold outlines to exclude items. **Confirming permanently removes non-curse enchantments.** Stay nearby to collect XP.

</details>

### Standalone app

To fish with Minecraft closed, run the app on a computer that stays awake and online. It can switch rods, save your aim and reconnect after a disconnect. It works independently of the mod.

## Downloads

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [Source ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

Close Minecraft. Remove the old Stillwater or batch-grindstone JAR from your instance’s `mods` folder. Add the new JAR, keep Fabric API installed and launch with Fabric.

### Standalone app 0.4.6

| System | Downloads | Open |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

Extract the entire ZIP and run the file for your system. Sign in with your own Microsoft account and keep the device code private. Disconnect the app before joining Minecraft with the same account.

<details>
<summary>Sign-in, fishing spots and snag recovery</summary>

1. Join the server in Minecraft, stand somewhere safe facing water, put a rod with more than 5 durability and bread in the hotbar, leave inventory space, then disconnect.
2. Extract the **entire ZIP** and open the launcher in the table above. Keep the computer awake and online. Minecraft can stay closed.
3. Enter your usual server address in the local browser panel. Choose **Sign in & fish** and authorize your own account on Microsoft's sign-in page. The `prismarine-auth` device flow may show Nintendo Switch during sign-in. Never share the device code, panel URL or `.stillwater` folder.
4. The app casts, reels in, eats and switches to spare rods. You can set reconnect attempts and save your aim. Saving a spot does not teleport you. Check your collection setup first, as fishing continues with a full inventory.
5. Closing the browser tab keeps the app running. Select **Disconnect** before joining in Minecraft with the same account, or **Quit** to exit completely.

Fishing spot → Auto-recover snags is on by default. When the hook catches a player or mob, the app switches away from the rod, waits for the server to remove the hook and casts in the original direction. Consecutive snags trigger waits of 3 seconds, 30 seconds, 15 minutes and 30 minutes, then the cycle repeats from 3 seconds. A bite resets the cycle. Auto-reconnect preserves the remaining wait. Use a main-hand rod, keep rods out of the offhand and leave one hotbar slot empty or with a different item. If the hook stays stuck, your reconnect setting applies. Manual pauses and taking damage still stop fishing.

</details>

## Updates

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　A dedicated Stillwater category keeps existing bindings. Planner hints show your assigned key in all nine locales. Replace the JAR to update the mod.

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　The app checks at startup. Choose **Disconnect and update** while connected to preserve your session and fishing spots. A full quit or expired session requires another sign-in.

<details>
<summary>Updating older versions</summary>

If **Update now** is grey on 0.4.1–0.4.3, select **Back → Disconnect** (or **Cancel retry**), then **Update → Update now**. Pausing keeps you connected. Stay signed in.

App 0.4.4+ checks on startup. While online or paused, select **Disconnect and update**. The app verifies the download before disconnecting, keeps your sign-in and fishing spots, and waits for you to select **Connect & fish**. A full quit or expired session requires a new sign-in.

On 0.4.0, open **Update → GitHub update source**, enter `AnsonHui6040/Stillwater` and select **Save and check → Update now**. On 0.3.0, select the release's `.swupdate` once in **Update**. New installs and 0.2.0 require the full ZIP. Update the mod separately by replacing its JAR.

</details>

## Index

[Language](#language) · [Introduction](#introduction) · [Features](#features) · [Downloads](#downloads) · [Updates](#updates)

[Seven in-game examples](mod/docs/GALLERY.md) · [All releases](https://github.com/AnsonHui6040/Stillwater/releases)

[Source](mod/) · [Build guide](mod/README.md) · [File guide](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT covers the original mod code, resources and documentation. The app retains its own terms. Use automation only in single-player or where servers permit it. Unofficial project, unaffiliated with Mojang or Microsoft.
