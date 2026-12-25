# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## Language

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
**English**　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## Introduction

**Stillwater is an auto-fishing mod for Minecraft Java.** Aim your rod at the water and right-click once. When a fish bites, Stillwater reels it in and casts again. You can release the mouse straight away. No extra key press is needed.

| Latest releases | Downloads |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · In-game fishing, sorting and enchanting | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · In-game fishing, sorting and enchanting | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · In-game fishing, sorting and enchanting | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · Standalone fishing | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![Aim at water → Right-click once → Wait for a bite → Auto-reel → Auto-recast](mod/docs/flows/en_us-fishing.png)

## Features

| Default keys | Action |
| :--- | :--- |
| Right-click | Cast to start. Reel in manually to stop |
| `J` | Toggle auto-fishing and lock your aim when starting |
| `K` | Toggle auto-eat. It starts on for each fishing session |
| `Y` | Open the enchantment planner |

Reassign the keys under **Options → Controls → Key Binds → Stillwater**. The interface follows the language you select in Minecraft. [Default keys · Stillwater](mod/docs/screenshots/en_us/controls.png)

Use a rod with more than 5 durability left. Put a spare rod in your hotbar and bread in your hotbar or offhand. A stationary boat or minecart works too. Moving over one block, dismounting or switching vehicles stops fishing. If you hook a mob, reel in and cast toward clear water.

![Auto-fishing](mod/docs/screenshots/fishing.png)

### Manage your catch

| Buttons to the right of an open chest | Action |
| :--- | :--- |
| `Sort all` (1.7.4) | Merge matching stacks. Catches first, other items by type, gaps last. Named items move too. |
| `Store loot` → `Fish` / `Treasure` | Choose a category to deposit matching items from your bag |
| `Take gear` | Move enchanted tools, weapons and rods into your inventory |

Clear the grindstone and your cursor. Click a gold outline in the preview to spare that item.

`Preview disenchanting` → `Disenchant N`  
**Confirming permanently removes non-curse enchantments. Stay nearby to collect XP.**

### Enchantment planner

![Open, then close → Y → Take books / Confirm auto fetch → Anvil preview](mod/docs/flows/en_us-enchanting.png)

Stop fishing, dismount and free up inventory space. Open and close nearby chests to record books. Only previously opened containers within ten blocks in the same dimension appear. Reopen one to refresh it. [Nearby](mod/docs/screenshots/en_us/nearby.png)

*Counts and costs below are examples.*

1. **`Y` → [Enchants](mod/docs/screenshots/en_us/planner.png) → `Use picks`**  
   Choose gear, tick enchantments and set levels with − / +, or apply the recommended set.
2. **[Get books](mod/docs/screenshots/en_us/pickup.png) → `Auto fetch × 5`**<br>
   Review coordinates and slots. Take gold-outlined books yourself or click the button with the book count to start auto fetch. Move or press Esc to cancel.
3. **[Anvil](mod/docs/screenshots/en_us/anvil.png) → `Stillwater · Auto craft preview` → `Confirm · 29 Lv`**  
   Fetching costs no XP. Open an empty anvil and check the materials, result and cost before confirming. Completed steps cannot be undone.

<details>
<summary>Detailed walkthrough and troubleshooting</summary>

| What you see | What to do |
|---|---|
| No button | Check that the title shows `Stillwater 1.7.4` (Fabric) / `Stillwater 1.8.0` (NeoForge) / `Stillwater 1.8.1` (Forge). If `Y` opens another mod, scroll to the Stillwater category in Key Binds and reassign the enchantment planner. |
| Grey button | Read the message below the list. Select a goal first. If all books are in your inventory, go straight to the anvil. |
| Missing books or no records | Move closer, open and close the containers, then press `Y`. Check the listed shortages, supply the missing books or lower the target level. |
| Full inventory or offhand book | Free up enough slots, move offhand books into your inventory and reopen the planner. |
| Fetch stops on the way | Check for a safe path to each container. Reopen any container whose contents changed. |

</details>

### Standalone app

To fish with Minecraft closed, run the app on a computer that stays awake and online. It can switch rods, save your aim and reconnect after a disconnect. It works independently of the mod.

## Downloads

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

Place only the Forge Universal JAR in your client’s `mods` folder. For Minecraft 1.21.2, use Fabric or NeoForge.

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

Choose one Stillwater JAR for your loader. With NeoForge, place the Universal JAR in your client’s `mods` folder. Fabric API is unnecessary. Check the tested loader versions below, including beta builds.

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

One Universal JAR covers all 19 versions. Install Fabric API for your game version. The desktop app can still detect the server version automatically.

Close Minecraft. Remove the old Stillwater or batch-grindstone JAR from your instance’s `mods` folder. Add the new JAR, keep Fabric API installed and launch with Fabric.

### Standalone app 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| System | Downloads | Open |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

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

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　Hover over an enchantment or a missing book in the planner to see where to find it. Sort all now stacks and groups every item in the chest, including named items.

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　The planner now has three stages. Auto fetch can reach visible chest edges through gaps and climb or descend one block at a time.

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　The app checks at startup. Choose **Disconnect and update** while connected to preserve your session and fishing spots. A full quit or expired session requires another sign-in.

<details>
<summary>Updating older versions</summary>

If **Update now** is grey on 0.4.1–0.4.3, select **Back → Disconnect** (or **Cancel retry**), then **Update → Update now**. Pausing keeps you connected. Stay signed in.

App 0.4.4+ checks on startup. While online or paused, select **Disconnect and update**. The app verifies the download before disconnecting, keeps your sign-in and fishing spots, and waits for you to select **Connect & fish**. A full quit or expired session requires a new sign-in.

On 0.4.0, open **Update → GitHub update source**, enter `AnsonHui6040/Stillwater` and select **Save and check → Update now**. On 0.3.0, select the release's `.swupdate` once in **Update**. New installs and 0.2.0 require the full ZIP. Update the mod separately by replacing its JAR.

</details>

## Index

[Language](#language) · [Introduction](#introduction) · [Features](#features) · [Downloads](#downloads) · [Updates](#updates)

[Auto-fishing](mod/docs/flows/en_us-fishing.png) · [Enchantment planner](mod/docs/flows/en_us-enchanting.png) · [In-game guide](mod/docs/GALLERY.md) · [All releases](https://github.com/AnsonHui6040/Stillwater/releases)

[Source](mod/) · [Build guide](mod/README.md) · [File guide](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT covers the original mod code, resources and documentation. The app retains its own terms. Use automation only in single-player or where servers permit it. Unofficial project, unaffiliated with Mojang or Microsoft.
