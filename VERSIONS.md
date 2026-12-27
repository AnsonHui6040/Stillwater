# Stillwater 下載中心 · Downloads

[繁體中文](README.md) · [English](README.en.md) · [所有版本與更新記錄 / Release history](https://github.com/AnsonHui6040/Stillwater/releases)

## GitHub 正式版 · Stable releases

| Minecraft Java | Universal JAR | CurseForge |
| --- | --- | --- |
| 1.21–26.4.1 · 19 | [Fabric 1.7.4](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) | [Release · 主檔 / Main file](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) |
| 1.21–26.4.1 · 19 | [NeoForge 1.8.0](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) | [Beta](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10601133) |
| 1.21、1.21.1、1.21.3–1.21.11、26.1–26.4.1 · 18 | [Forge 1.8.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) | [Beta](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10603668) |

請只安裝一個與載入器相符的 JAR。只有 Fabric 需要另裝 [Fabric API](https://modrinth.com/mod/fabric-api/versions)。Minecraft 1.21.2 請使用 Fabric 或 NeoForge。

Install one JAR for your loader. Only Fabric requires Fabric API. Use Fabric or NeoForge for Minecraft 1.21.2.

## Stillwater 1.9 Universal · Fabric / NeoForge / Forge

`Pre-release` · [CurseForge Beta](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10618602) · **[Stillwater 1.9 Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.9.0/Stillwater-1.9-universal.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.9.0/Stillwater-1.9-SHA256.txt) · [56 / 56 · Tests](mod/docs/TESTS-1.9.md) · [附魔書 Wiki / Book guide](mod/docs/BOOKS.md)

三款載入器共用一個檔案。關閉遊戲，移除舊版 Stillwater 或 batch-grindstone，將 1.9 JAR 放入客戶端的 `mods` 資料夾。啟動時會自動識別載入器及遊戲版本。只有 Fabric 需要安裝與遊戲版本相符的 Fabric API。Minecraft 1.21.2 請使用 Fabric 或 NeoForge。

One JAR detects your loader and Minecraft version at startup. Close the game, remove older Stillwater or batch-grindstone files and place the 1.9 JAR in the client’s `mods` folder. Only Fabric needs the matching Fabric API. For Minecraft 1.21.2, use Fabric or NeoForge.

- [Fabric Loader 0.20.1+](https://fabricmc.net/use/installer/) + [Fabric API](https://modrinth.com/mod/fabric-api/versions) · 19
- [NeoForge](https://neoforged.net/) · 19
- [Forge](https://files.minecraftforge.net/) · 18
- Minecraft 1.21–1.21.11 → Java 21 · Minecraft 26.1–26.4.1 → Java 25

[各載入器獨立版本 / Loader-specific downloads](#loader-downloads)

## Desktop 0.5.0

獨立桌面版只提供釣魚功能，無須安裝 Fabric。請完整解壓縮 ZIP，然後執行啟動檔案。

For standalone fishing, extract the entire ZIP and run the launcher. The desktop app runs independently of either mod loader.

| 系統 / Platform | 下載 / Download | 啟動檔案 / Launcher |
| --- | --- | --- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt) · [Release notes](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)

`.swupdate` 僅供桌面版更新使用。首次安裝請選擇上方的 ZIP。GitHub 的 Source code 壓縮檔僅供開發用途。

Use `.swupdate` only for an existing desktop installation. GitHub’s source archives are for developers.

<a id="loader-downloads"></a>

<details>
<summary>各載入器獨立版本 / Loader-specific downloads</summary>

## Forge 1.8.1 Universal

**[下載 Forge 通用版 / Download Forge JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [18 個版本的測試記錄 / Tested loaders](mod/docs/TESTS-1.8.1.md)

Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

請將 Forge 通用 JAR 放入客戶端的 `mods` 資料夾。只安裝一個 Stillwater 版本。Minecraft 1.21.2 請選用 Fabric 或 NeoForge。無須安裝 Fabric API。

Place only the Forge Universal JAR in your client’s `mods` folder. For Minecraft 1.21.2, use Fabric or NeoForge. No Fabric API is required.

## NeoForge 1.8.0 Universal

**[下載 NeoForge 通用版 / Download NeoForge JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [19 個版本的測試記錄 / Tested loaders](mod/docs/TESTS-1.8.0.md)

在客戶端安裝與遊戲版本相符的 NeoForge，將 JAR 放入 `mods` 資料夾。無須安裝 Fabric API。支援自動釣魚、整理、取書及附魔。部分遊戲版本使用 NeoForge 測試版，請先參閱測試記錄。

Install [NeoForge](https://neoforged.net/) for your Minecraft version and place the JAR in the client’s `mods` folder. No Fabric API is required. The test report lists the exact loader builds, including betas. Use automation only where permitted.

## Fabric 1.7.4 Universal

**[下載通用模組 / Download Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

在遊戲內自動釣魚、整理箱子、規劃附魔及取書。19 個版本共用一個 JAR。請移除舊版 Stillwater，將通用版放入客戶端的 `mods` 資料夾。

For in-game fishing, sorting, enchantment planning and book retrieval, install one Universal JAR in the client’s `mods` folder. Remove previous Stillwater JARs first.

- **Minecraft Java** 1.21–1.21.11 (Java 21) · 26.1, 26.1.1, 26.1.2, 26.2, 26.3, 26.4, 26.4.1 (Java 25)
- **Fabric Loader 0.20.1+** · [Fabric API 需與遊戲版本相符 / Match your Minecraft version](https://modrinth.com/mod/fabric-api/versions)
- [附魔書 Wiki](mod/docs/BOOKS.md) · [多人測試 / Multiplayer tests](mod/docs/TESTS-1.7.4.md) · [Release notes](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)

</details>

<details>
<summary>歷史下載 · Fabric 1.7.3 · 19 個分版 / Previous builds</summary>

[繁體中文](README.md) · [English](README.en.md) · [Source](mod/README.md) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-SHA256.txt)

僅供需要舊版的玩家使用。請選擇與遊戲版本完全相符的單一檔案，切勿與通用版同時安裝。

Choose one client JAR for the exact Minecraft release. Remove older copies of Stillwater. Install Fabric Loader 0.20.1 or later and the matching [Fabric API](https://modrinth.com/mod/fabric-api/versions). Tests use Java 25.

| Minecraft Java | Stillwater | Fabric API | Java |
|---|---|---|---|
| 1.21 | [JAR · 1.21](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.jar) | 0.102.0+1.21 | 21+ |
| 1.21.1 | [JAR · 1.21.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.1.jar) | 0.116.19+1.21.1 | 21+ |
| 1.21.2 | [JAR · 1.21.2](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.2.jar) | 0.106.1+1.21.2 | 21+ |
| 1.21.3 | [JAR · 1.21.3](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.3.jar) | 0.114.1+1.21.3 | 21+ |
| 1.21.4 | [JAR · 1.21.4](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.4.jar) | 0.119.4+1.21.4 | 21+ |
| 1.21.5 | [JAR · 1.21.5](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.5.jar) | 0.128.2+1.21.5 | 21+ |
| 1.21.6 | [JAR · 1.21.6](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.6.jar) | 0.128.2+1.21.6 | 21+ |
| 1.21.7 | [JAR · 1.21.7](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.7.jar) | 0.129.0+1.21.7 | 21+ |
| 1.21.8 | [JAR · 1.21.8](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.8.jar) | 0.136.1+1.21.8 | 21+ |
| 1.21.9 | [JAR · 1.21.9](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.9.jar) | 0.134.1+1.21.9 | 21+ |
| 1.21.10 | [JAR · 1.21.10](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.10.jar) | 0.138.4+1.21.10 | 21+ |
| 1.21.11 | [JAR · 1.21.11](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-1.21.11.jar) | 0.141.7+1.21.11 | 21+ |
| 26.1 | [JAR · 26.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.1.jar) | 0.145.1+26.1 | 25+ |
| 26.1.1 | [JAR · 26.1.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.1.1.jar) | 0.145.4+26.1.1 | 25+ |
| 26.1.2 | [JAR · 26.1.2](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.1.2.jar) | 0.155.5+26.1.2 | 25+ |
| 26.2 | [JAR · 26.2](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.2.jar) | 0.161.2+26.2 | 25+ |
| 26.3 | [JAR · 26.3](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.3.jar) | 0.170.0+26.3 | 25+ |
| 26.4 | [JAR · 26.4](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.4.jar) | 0.169.3+26.4 | 25+ |
| 26.4.1 | [JAR · 26.4.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.3/Stillwater-1.7.3-fabric-26.4.1.jar) | 0.170.1+26.4.1 | 25+ |

</details>
