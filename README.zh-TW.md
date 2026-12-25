# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 語言

[繁體中文（香港）](README.md)　·　**繁體中文（台灣）**　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介紹

**Stillwater 是 Minecraft Java 版的自動釣魚模組。** 拿著釣竿對準水面，按一下右鍵。魚上鉤後會自動收竿並再次拋竿，不用按住滑鼠，也不用再按 J。

| 最新正式版 | 下載 |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · 獨立釣魚程式 | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![釣竿對準水面 → 按一下右鍵 → 等待魚上鉤 → 自動收竿 → 自動拋竿](mod/docs/flows/zh_tw-fishing.png)

## 功能

| 預設按鍵 | 功能 |
| :--- | :--- |
| 滑鼠右鍵 | 拋竿開始，手動收竿停止 |
| `J` | 切換自動釣魚，開始時鎖定方向 |
| `K` | 切換自動進食，每次釣魚預設開啟 |
| `Y` | 開啟附魔規劃 |

在「選項 → 控制 → 按鍵設定」找到 **Stillwater** 分類即可重新指定按鍵。介面跟隨遊戲語言，台灣與香港繁中各有獨立翻譯。 [預設按鍵 · Stillwater](mod/docs/screenshots/zh_tw/controls.png)

釣竿剩餘耐久度須大於 5。備用釣竿放快捷列，麵包放快捷列或副手。可坐在靜止的礦車或船上釣魚。移動超過一格、下車或更換載具會停止。若鉤到生物，請收竿並重新對準水面。

![自動釣魚](mod/docs/screenshots/fishing.png)

### 整理漁獲

| 開箱後點選右側按鈕 | 功能 |
| :--- | :--- |
| `整理全箱` (1.7.4) | 合併相同物品，漁獲優先，其他物品依種類排列，空格置後。已命名物品也會移動。 |
| `存入漁獲` → `魚類` / `寶物` | 選擇類別，存入背包中符合的物品 |
| `取出附魔工具` | 拿取箱內的附魔工具、武器和釣竿 |

清空砂輪與游標，點選金框可排除要保留的工具。

`預覽批次除魔` → `確認除魔 N 件`  
**確認後會永久移除非詛咒附魔。留在附近收取經驗。**

### 附魔規劃

![開箱後關閉 → Y → 手動取書 / 確認自動取書 → 鐵砧預覽](mod/docs/flows/zh_tw-enchanting.png)

先停止釣魚、離開載具並騰出背包空間。開啟再關閉儲物箱。只會列出同一維度 10 格內開過的箱子，重新開箱可更新。 [附近書本](mod/docs/screenshots/zh_tw/nearby.png)

*範例數字依實際物品而異。*

1. **`Y` → [選取附魔](mod/docs/screenshots/zh_tw/planner.png) → `套用推薦`**  
   選裝備、勾選附魔，用 − / + 調整等級，或套用推薦組合。
2. **[取書](mod/docs/screenshots/zh_tw/pickup.png) → `自動取書 × 5`**<br>
   查看座標與欄位，依金框手動拿取，或再按有數量的按鈕自動取書。移動或按 Esc 取消。
3. **[鐵砧步驟](mod/docs/screenshots/zh_tw/anvil.png) → `Stillwater · 自動合成預覽` → `確認合成 · 29 級`**  
   取書不消耗經驗。開啟空的鐵砧，核對材料、結果與等級後再確認。完成的步驟無法復原。

### 獨立應用程式

想關閉遊戲繼續釣魚，可單獨使用應用程式。電腦必須保持開機與連線，支援自動換竿、儲存方向和斷線重連。

## 下載

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

請將 Forge 通用 JAR 放入用戶端的 `mods` 資料夾。只安裝一個 Stillwater 版本。Minecraft 1.21.2 請選用 Fabric 或 NeoForge。

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

請依模組載入器選擇一個 Stillwater 檔案。使用 NeoForge 時，請將通用 JAR 放入用戶端的 `mods` 資料夾，無須安裝 Fabric API。部分遊戲版本使用測試版載入器，詳見測試紀錄。

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

19 個版本共用一個通用 JAR。請安裝符合 Minecraft 版本的 Fabric API。桌面版仍可自動偵測伺服器版本。

關閉遊戲，在遊戲實例的 `mods` 資料夾移除舊版 Stillwater 或 batch-grindstone JAR，放入新版並保留 Fabric API。使用 Fabric 啟動遊戲。

### 獨立應用程式 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| 作業系統 | 下載 | 啟動檔 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

將 ZIP 完整解壓縮後執行啟動檔。使用自己的 Microsoft 帳號登入，請勿分享登入碼。以同一個角色進入遊戲前，請先中斷應用程式的連線。

## 更新

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　將滑鼠移到附魔名稱或缺書提示上查看取得方法。「整理全箱」會整理所有物品，包含已命名物品，空格集中在最後。

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　附魔規劃簡化為三步。自動取書可從縫隙開箱，每步最多上下一格。

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　啟動時自動檢查更新。上線時選擇「中斷連線並更新」可保留登入狀態和釣點。完全結束或授權過期後須重新登入。

## 索引

[語言](#語言) · [介紹](#介紹) · [功能](#功能) · [下載](#下載) · [更新](#更新)

[自動釣魚](mod/docs/flows/zh_tw-fishing.png) · [附魔規劃](mod/docs/flows/zh_tw-enchanting.png) · [遊戲圖解](mod/docs/GALLERY.md) · [版本紀錄](https://github.com/AnsonHui6040/Stillwater/releases)

[原始碼](mod/) · [建置指南](mod/README.md) · [檔案結構](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 授權涵蓋模組原創程式碼、資源與文件。獨立應用程式沿用原有條款。僅限單人世界或允許自動化的伺服器使用。非 Mojang 或 Microsoft 官方產品。
