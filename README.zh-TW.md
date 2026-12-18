# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## 語言

[繁體中文（香港）](README.md)　·　**繁體中文（台灣）**　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介紹

**Stillwater** 是 Minecraft Java 版的 Fabric 用戶端模組。選好裝備和附魔等級，就能查看書本放在哪裡、合成順序和所需經驗等級。拿起釣竿對準水面按右鍵，即可自動釣魚。

![附魔規劃](mod/docs/screenshots/zh_tw/planner.png)

*台灣繁中遊戲畫面。這把鑽石鎬選了四項附魔，兩本效率 IV 能合成效率 V。星號標示推薦項目。*

## 功能

在「選項 → 控制 → 按鍵設定」找到 **Stillwater** 分類即可重新指定按鍵。介面跟隨遊戲語言，台灣與香港繁中各有獨立翻譯。

| 預設按鍵 | 功能 |
| :--- | :--- |
| `J` | 自動釣魚與鎖定方向 |
| `K` | 自動進食 |
| `Y` | 附魔規劃 |

[預設按鍵 · Stillwater](mod/docs/screenshots/zh_tw/controls.png)

### 釣魚、收納與砂輪

按右鍵拋竿開始，手動收竿停止。可以坐在靜止的礦車或船上釣魚。下車、更換載具或離開起點超過一格會停止釣魚。

開箱後可一鍵拿取附魔工具、整理漁獲或分類存入。存入前先確認背包內的同類物品。砂輪預覽時點選金框可排除工具，**確認後會永久移除非詛咒附魔**。

### 附魔規劃

1. **[附近書本](mod/docs/screenshots/zh_tw/nearby.png)**　先開啟並關閉儲物箱、木桶或界伏盒。按 **Y** 查看同一維度、10 格內的紀錄。重新開箱可更新內容，離線或更換維度會清除紀錄。
2. **[取書步驟](mod/docs/screenshots/zh_tw/pickup.png)**　選擇裝備和目標等級，按「自動取書」查看座標與欄位。可手動取書，或再次確認讓角色走平路取書。移動或按 Esc 可取消。
3. **[鐵砧步驟](mod/docs/screenshots/zh_tw/anvil.png)**　逐步檢查材料與經驗等級。取書不會消耗經驗，請另外開啟空的鐵砧預覽並確認合成。已完成的步驟無法復原。

### 獨立應用程式

想關閉遊戲繼續釣魚，可單獨使用應用程式。電腦必須保持開機與連線，支援自動換竿、儲存方向和斷線重連。

## 下載

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [原始碼 ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

關閉遊戲，在遊戲實例的 `mods` 資料夾移除舊版 Stillwater 或 batch-grindstone JAR，放入新版並保留 Fabric API。使用 Fabric 啟動遊戲。

### 獨立應用程式 0.4.6

| 作業系統 | 下載 | 啟動檔 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

將 ZIP 完整解壓縮後執行啟動檔。使用自己的 Microsoft 帳號登入，請勿分享登入碼。以同一個角色進入遊戲前，請先中斷應用程式的連線。

## 更新

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　新增獨立按鍵分類並保留自訂按鍵。九種語言的提示都會顯示實際設定的規劃鍵。請手動替換 JAR 更新模組。

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　啟動時自動檢查更新。上線時選擇「中斷連線並更新」可保留登入狀態和釣點。完全結束或授權過期後須重新登入。

## 索引

[語言](#語言) · [介紹](#介紹) · [功能](#功能) · [下載](#下載) · [更新](#更新)

[七張遊戲圖解](mod/docs/GALLERY.md) · [版本紀錄](https://github.com/AnsonHui6040/Stillwater/releases)

[原始碼](mod/) · [建置指南](mod/README.md) · [檔案結構](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 授權涵蓋模組原創程式碼、資源與文件。獨立應用程式沿用原有條款。僅限單人世界或允許自動化的伺服器使用。非 Mojang 或 Microsoft 官方產品。
