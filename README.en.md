# Stillwater · Minecraft Java 26.4

[繁體中文](README.md)　·　**English**　·　[ภาษาไทย](README.th.md)

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/latest) · [Mod 1.6.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.6.0)**

**Auto-fishing for Minecraft Java.** Choose the standalone app to fish with Minecraft closed, or the Fabric mod for in-game fishing, chest sorting, batch disenchanting and automatic anvil crafting.

| Download | Platform | Open |
|---|---|---|
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | Windows x64 | `Stillwater.exe` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | macOS · Apple silicon | `Stillwater.command` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | Linux x64 | `./Stillwater.sh` |
| [Mod 1.6.0 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.6.0/Stillwater-1.6.0-fabric-26.4.jar) | Fabric · Java Edition 26.4 | `mods/` |

No GitHub sign-in is needed to download. Use your own Minecraft Java account and **only play on servers that allow automated fishing**. Bedrock Edition is unsupported.

### Standalone app

1. Join the server in Minecraft, stand somewhere safe facing water, put a rod with more than 5 durability and bread in the hotbar, leave inventory space, then disconnect.
2. Extract the **entire ZIP** and open the launcher listed above. Keep the computer awake and online. Minecraft can stay closed.
3. Enter your usual server address in the local browser panel. Choose **Sign in & fish** and authorize your own account on Microsoft's sign-in page. The `prismarine-auth` device flow may show Nintendo Switch during sign-in. Never share the device code, panel URL or `.stillwater` folder.
4. The app casts, reels in, eats and switches to spare rods. You can set reconnect attempts and save your aim. Saving a spot does not teleport you. Check your collection setup first, as fishing continues with a full inventory.
5. Closing the browser tab keeps the app running. Select **Disconnect** before joining in Minecraft with the same account, or **Quit** to exit completely.

Fishing spot → Auto-recover snags is on by default. When the hook catches a player or mob, the app switches away from the rod, waits for the server to remove the hook and casts in the original direction. Consecutive snags trigger waits of 3 seconds, 30 seconds, 15 minutes and 30 minutes, then the cycle repeats from 3 seconds. A bite resets the cycle. Auto-reconnect preserves the remaining wait. Use a main-hand rod, keep rods out of the offhand and leave one hotbar slot empty or with a different item. If the hook stays stuck, your reconnect setting applies. Manual pauses and taking damage still stop fishing.

### In-game Fabric mod

Use Minecraft Java 26.4, Java 25+, Fabric Loader 0.20.1+ and Fabric API 0.169.3+ for 26.4. Close the game, remove any older Stillwater or `batch-grindstone` JAR, put the new JAR in the instance's `mods` folder and launch Fabric. Keep Fabric API installed.

- **Enchantment planner (Y)**　Open and close nearby chests, barrels or shulker boxes. Press `Y` to select gear or Books only. Pick enchantments and adjust levels with `− / +`, or use the recommended picks. The planner skips cursed books. Example gear is for estimates only.
- **Auto fetch**　Select **Get books → Auto fetch**. The button appears when all required books are accounted for and some are in containers. Your character walks on level ground, opens the containers, takes only the missing books and tries to return to the start. Move or press `Esc` to stop. A blocked route, a full inventory or changed books stop the run. The guide uses containers opened within 10 blocks in the same dimension. Open and close each container once to record it, and repeat to refresh. Leaving the world or changing dimensions clears the records. You can still take gold-outlined books manually. Fetching never starts the anvil or spends XP.
- **Auto craft at an anvil**　Follow the Anvil steps manually or run Auto craft separately. Put the books and gear in your bag or hotbar. In `Y`, select your actual item or Books only. Clear the anvil and cursor. Select **Auto craft preview**, check the inputs, result and total level cost, then confirm. You can stop between steps. Completed steps cannot be undone. Only use automation where allowed.
- **Seated fishing**　Sit in a stationary minecart or boat, aim a rod at the water and right-click or press `J`. Dismounting, changing vehicles or moving more than one block from the start stops fishing.
- Right-click to cast and start. Reel in manually to stop. Default keys are `J` for fishing and `K` for auto-eat.
- Open a chest to take enchanted gear, sort catches or store items by category. Matching items you already carry may also be deposited.
- Preview gear at an empty grindstone. Click gold outlines to exclude items. **Confirming permanently removes non-curse enchantments.** Stay nearby to collect XP.

### Updates

If **Update now** is grey on 0.4.1–0.4.3, select **Back → Disconnect** (or **Cancel retry**), then **Update → Update now**. Pausing keeps you connected. Stay signed in.

App 0.4.4+ checks on startup. While online or paused, select **Disconnect and update**. The app verifies the download before disconnecting, keeps your sign-in and fishing spots, and waits for you to select **Connect & fish**. A full quit or expired session requires a new sign-in.

On 0.4.0, open **Update → GitHub update source**, enter `AnsonHui6040/Stillwater` and select **Save and check → Update now**. On 0.3.0, select the release's `.swupdate` once in **Update**. New installs and 0.2.0 require the full ZIP. Update the mod separately by replacing its JAR.

---

Unofficial community tool, unaffiliated with Mojang or Microsoft.
