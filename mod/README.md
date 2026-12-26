# Stillwater 1.9 · Fabric, NeoForge and Forge

[Downloads](../VERSIONS.md) · [Multiplayer results](docs/TESTS-1.9.md) · [Forge adapter](forge/README.md) · [NeoForge adapter](neoforge/README.md)

Client-side mod for Minecraft Java Edition 1.21–26.4.1. Right-click a fishing rod to start, or use **J** to toggle fishing and lock aim. **K** toggles eating and **Y** opens the enchantment planner. Rebind them together under **Options → Controls → Key Binds → Stillwater**.

[Fishing flow](docs/flows/en_us-fishing.png) · [Enchanting flow](docs/flows/en_us-enchanting.png) · [遊戲截圖與操作 · Screenshots](docs/GALLERY.md) · [檔案及流程 · Source map](docs/FILES.md) · [AI handoff](AGENTS.md) · [MIT](LICENSE)

## Enchanted books and chest sorting

Hover over an enchantment or a missing book in the planner to see its sources. [附魔書取得指南 · 43 種附魔](docs/BOOKS.md)

**Sort all** merges matching stacks and groups every item inside the open container. Named items can move. Empty slots end up at the back. **Store loot** keeps its fishing filters and leaves the hotbar alone.

## Universal build · 通用版建構

Use Java 25, Python 3.11 or later, curl and the clean Fabric installation described below. From this directory run

~~~sh
python3 versions/combine.py --build "$HOME/.minecraft"
~~~

Distribute **only** `versions/dist/Stillwater-1.9-universal.jar`. Install one copy in the client's `mods` folder. Remove any previous Stillwater or batch-grindstone JAR. Choose the correct loader for the game version. Only Fabric needs Fabric API. Minecraft 1.21.2 is available on Fabric and NeoForge. Use Java 21 for Minecraft 1.21.x and Java 25 for 26.x.

The build prepares Fabric first, then compiles Forge and NeoForge against the named Minecraft classes. The three intermediate artifacts are local build inputs. To recheck and combine existing inputs, run `python3 versions/combine.py` without arguments. The packager compares every shared resource, rejects duplicate code and checks the resulting archive against the verified inputs.

### How the single JAR selects a loader

Fabric selects one nested runtime. Forge and NeoForge use separate metadata, entry points and versioned classes at the root of the archive. The NeoForge build places its classes under `hk.anson.neo` so the Forge classes can retain their original names. Some older NeoForge builds read the Forge mixin manifest entry. The Forge selector returns no mixins unless Forge is present. A new game version requires explicit adapter entries, a rebuild and fresh multiplayer tests.

## Fabric development build

### All 19 releases

Use Java 25, Python 3.10+, curl and a clean Fabric Loader 0.20.1 install for 26.4. On Linux run the following command from this directory for a single target. Omit the final version to build all 19. The build uses the local Fabric libraries and downloads pinned client dependencies from Mojang, Fabric Maven and Maven Central. Keep cache files local. A single-target build populates the development cache only. The full build writes the Fabric input JAR in `versions/dist/universal` and verifies all embedded targets.

~~~sh
python3 versions/all.py "$HOME/.minecraft" 1.21.1
~~~

The version adapters apply to the 26.4 base source. For Minecraft 1.21.x the build translates between named and intermediary classes with Tiny Remapper. [Historical downloads](../VERSIONS.md).

### Fabric input JAR

Run a full build from the mod directory. Keep every supported target in the registry. Published single-version downloads remain available for existing users.

~~~sh
python3 versions/all.py "$HOME/.minecraft"
~~~

The outer mod owns the shared resources and requires one runtime. Fabric Loader resolves the nested runtime with the matching Minecraft dependency before client entrypoints and mixins load. Each runtime retains its original Java and Fabric API requirements. The bundle works offline and only covers releases listed in `versions/targets.json`. Adding another release requires a rebuild and testing.

### 26.4 base and smoke tests

Use a clean Minecraft installation. Launch 26.4 with Fabric Loader 0.20.1 once to populate the vanilla client, Fabric and game libraries. Supply the aggregate Fabric API 0.169.3+26.4 JAR separately. No existing Stillwater installation or server is required. For playing, use only one copy of Stillwater in the client mods folder and leave Fabric API installed.

- Python 3.10+ and Java 25 on PATH. JAVA may point to the Java executable.
- Run from this directory. The Minecraft root must contain versions/26.4/26.4.jar and libraries/net/fabricmc/fabric-loader/0.20.1/fabric-loader-0.20.1.jar. In CurseForge this is normally the Install directory alongside Instances.
- Replace both sample paths with your own. Use a clean library directory to avoid mixing versions. No game assets, libraries, credentials or test worlds are distributed here.

~~~sh
python3 build.py --minecraft "$HOME/.minecraft" --fabric-api "$HOME/Downloads/fabric-api-0.169.3+26.4.jar" --fetch-tools --test
~~~

Windows PowerShell

~~~powershell
py -3 build.py --minecraft "$env:APPDATA\.minecraft" --fabric-api "$HOME\Downloads\fabric-api-0.169.3+26.4.jar" --fetch-tools --test
~~~

**Local smoke-test output only**　build/Stillwater-1.9-fabric-26.4.jar. Choose a different destination with `--out`. On POSIX, `./build.sh` forwards the same arguments. A build never installs the mod. Omit `--test` for compile and resource checks only.

**Offline builds**　The first `--fetch-tools` downloads Eclipse ECJ 3.43.0 from Maven Central and, for tests, Mockito Core 5.18.0, Byte Buddy and its agent 1.17.7, and Objenesis 3.3. SHA-256 values and filenames are pinned in build.py. For subsequent builds omit the flag. Alternatively set ECJ to the compiler JAR and TEST_DEPS to a directory holding the four test JARs. An unexpected hash stops the build. Use trusted game files and libraries.

**Packaging**　ECJ reads game classes directly, with annotation processing disabled. The script extracts nested Fabric libraries in a temporary directory. It targets Java 21 bytecode for the mixin compatibility level while Minecraft 26.4 requires Java 25. It writes fixed timestamps and includes the Mod classes, license, two metadata files, icon and language JSON. Tests compile separately and execute against that JAR with assertions enabled. A failed test leaves any previous output untouched.

**繁中建構提示**　先用 Fabric 0.20.1 開一次 26.4。第一個路徑要指向包含 versions 和 libraries 的遊戲根目錄，第二個路徑要指向 Fabric API 完整 JAR。首次使用上面的建構指令會下載並驗證工具。看到九種語言與各組測試通過後，在 build 資料夾取得 JAR。請先用獨立實例測試，再替換使用中的舊版。出現缺少類別時，先核對 Loader、遊戲版本及 API 的路徑。

## Translation workflow · 語言

Minecraft reloads the language resources when the player applies a new language. The nine locale files live in [assets/batch_grindstone/lang](assets/batch_grindstone/lang). Missing locales fall back to English.

| File | Locale | File | Locale | File | Locale |
|---|---|---|---|---|---|
| en_us.json | English (US) | zh_hk.json | 繁體中文（香港） | zh_tw.json | 繁體中文（台灣） |
| zh_cn.json | 简体中文（中国） | th_th.json | ไทย | ja_jp.json | 日本語 |
| ko_kr.json | 한국어 | es_es.json | Español (España) | pt_br.json | Português (Brasil) |

Use en_us as the key set. Keep every %s in argument order and preserve tooltip line breaks. The category key is `key.category.batch_grindstone.stillwater`. The five prompts in BatchText take the current planner key automatically. Update all nine files, build.py and test/LanguageSmoke.java when adding a locale. This version validates 165 entries per locale.

## Verification

Run the full command above. Check for storage and hopper tests, fishing recovery, source tracking, route checks, anvil costs, planner UI, each locale, fallback and the grindstone. Minecraft and Mockito may print native access and test resource warnings. Check the process exit status. A smoke test uses artificial inventories and simulated replies. For release testing, open a separate world, rebind Y, switch languages and inspect the prompts. Try a changed chest and a cancelled preview before testing any operation that consumes gear.

## Scope

[MIT](LICENSE) applies to the original Stillwater Mod code, original resources and documentation in this directory. Keep the copyright and permission notice with copies or substantial portions. The separate Stillwater launcher has its own distribution terms. Minecraft, third-party dependencies and the game imagery shown in screenshots remain with their respective owners. Unofficial project, unaffiliated with Mojang or Microsoft. Use automation only where permitted.
