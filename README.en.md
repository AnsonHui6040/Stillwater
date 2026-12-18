<img src="assets/stillwater.png" alt="Stillwater" width="96" height="96" />

# Stillwater · Minecraft Java 26.4

[繁體中文](README.md)　·　[English](README.en.md)　·　[ภาษาไทย](README.th.md)

Use the **Fabric mod** in Minecraft to fetch enchanted books, craft at an anvil, fish and sort chests. Choose the **standalone app** to fish with Minecraft closed. Each works independently.

| Download | Platform | Open |
|---|---|---|
| [Mod 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar) | Fabric · Java Edition 26.4 | `mods/` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | Windows x64 | `Stillwater.exe` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | macOS · Apple silicon | `Stillwater.command` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | Linux x64 | `./Stillwater.sh` |

[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1) · [JAR SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)

Downloads require no GitHub sign-in. Use your own Minecraft Java account and only automate actions allowed by your server. Bedrock Edition is unsupported.

## Fabric Mod 1.7.1

**Language**　Choose a language in Minecraft under **Options → Language**, apply it and press `Y` to open the planner. The mod follows the game automatically. It includes English (US), Traditional Chinese (Hong Kong and Taiwan, with separate wording), Simplified Chinese, Thai, Japanese, Korean, Spanish (Spain) and Portuguese (Brazil). Other locales fall back to English.

**Requirements**　Minecraft Java 26.4, Java 25+, Fabric Loader 0.20.1+ and Fabric API 0.169.3+ for 26.4.

Close the game. In the `mods` folder of the instance you play, remove the previous Stillwater or `batch-grindstone` JAR and add `Stillwater-1.7.1-fabric-26.4.jar`. Keep Fabric API installed. Launch the game with Fabric. Only the client needs the mod.

### Key bindings and source

Scroll to **Stillwater** under **Options → Controls → Key Binds**. The defaults are **J** for auto-fishing and aim lock, **K** for auto-eating and **Y** for the enchantment planner. Existing bindings carry over. Planner hints follow your chosen key. MIT covers the original Mod code, resources and documentation. The standalone app retains its own terms.

[Source and build](mod/README.md) · [File guide](mod/docs/FILES.md) · [Seven in-game examples](mod/docs/GALLERY.md) · [Source ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [MIT](mod/LICENSE) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

![Stillwater · J K Y](mod/docs/screenshots/en_us/controls.png)

### Auto fetch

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

### Anvil crafting

Already have the materials? Skip fetching. For manual crafting, hover over each step on **Anvil** to see the left and right inputs, result and level cost.

1. Put books and gear in your inventory or hotbar. Press `Y`, select the actual item or **Books only**, then set your goals.
2. Open an anvil, clear both input slots and your cursor, then select **Stillwater · Auto craft preview**.
3. Check the materials, result and total level cost before selecting **Confirm**. A changed cost or result stops the run. **Completed steps cannot be undone.**

### Fishing, storage and the grindstone

- **Seated fishing**　Sit in a stationary minecart or boat, aim a rod at the water and right-click or press `J`. Dismounting, changing vehicles or moving more than one block from the start stops fishing.
- Right-click to cast and start. Reel in manually to stop. Default keys are `J` for fishing and `K` for auto-eat.
- Open a chest to take enchanted gear, sort catches or store items by category. Matching items you already carry may also be deposited.
- Preview gear at an empty grindstone. Click gold outlines to exclude items. **Confirming permanently removes non-curse enchantments.** Stay nearby to collect XP.

## Standalone app

1. Join the server in Minecraft, stand somewhere safe facing water, put a rod with more than 5 durability and bread in the hotbar, leave inventory space, then disconnect.
2. Extract the **entire ZIP** and open the launcher listed above. Keep the computer awake and online. Minecraft can stay closed.
3. Enter your usual server address in the local browser panel. Choose **Sign in & fish** and authorize your own account on Microsoft's sign-in page. The `prismarine-auth` device flow may show Nintendo Switch during sign-in. Never share the device code, panel URL or `.stillwater` folder.
4. The app casts, reels in, eats and switches to spare rods. You can set reconnect attempts and save your aim. Saving a spot does not teleport you. Check your collection setup first, as fishing continues with a full inventory.
5. Closing the browser tab keeps the app running. Select **Disconnect** before joining in Minecraft with the same account, or **Quit** to exit completely.

Fishing spot → Auto-recover snags is on by default. When the hook catches a player or mob, the app switches away from the rod, waits for the server to remove the hook and casts in the original direction. Consecutive snags trigger waits of 3 seconds, 30 seconds, 15 minutes and 30 minutes, then the cycle repeats from 3 seconds. A bite resets the cycle. Auto-reconnect preserves the remaining wait. Use a main-hand rod, keep rods out of the offhand and leave one hotbar slot empty or with a different item. If the hook stays stuck, your reconnect setting applies. Manual pauses and taking damage still stop fishing.

## Updates

If **Update now** is grey on 0.4.1–0.4.3, select **Back → Disconnect** (or **Cancel retry**), then **Update → Update now**. Pausing keeps you connected. Stay signed in.

App 0.4.4+ checks on startup. While online or paused, select **Disconnect and update**. The app verifies the download before disconnecting, keeps your sign-in and fishing spots, and waits for you to select **Connect & fish**. A full quit or expired session requires a new sign-in.

On 0.4.0, open **Update → GitHub update source**, enter `AnsonHui6040/Stillwater` and select **Save and check → Update now**. On 0.3.0, select the release's `.swupdate` once in **Update**. New installs and 0.2.0 require the full ZIP. Update the mod separately by replacing its JAR.

---

Unofficial community tool, unaffiliated with Mojang or Microsoft.
