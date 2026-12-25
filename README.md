# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 語言

**繁體中文（香港）**　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介紹

**Stillwater 是 Minecraft Java 版的自動釣魚模組。** 手持釣竿對準水面，按一下右鍵即可開始。魚上鉤後，模組會自動收竿並再次拋竿。另提供全箱整理、附魔規劃及自動取書功能。

| 最新正式版 | 下載 |
| --- | --- |
| **Forge 1.8.1** · 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1 · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar)** · [Forge](https://files.minecraftforge.net/) |
| **NeoForge 1.8.0** · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar)** · [NeoForge](https://neoforged.net/) |
| **Fabric 1.7.4** · 遊戲內釣魚、整理及附魔 | **[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [Fabric API](https://modrinth.com/mod/fabric-api/versions) |
| **Desktop 0.5.0** · 獨立釣魚程式 | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

![釣竿對準水面 → 右鍵一下 → 等魚上鈎 → 自動收竿 → 自動重拋](mod/docs/flows/zh_hk-fishing.png)

## 功能

| 預設按鍵 | 功能 |
| :--- | :--- |
| 右鍵 | 拋竿時開始自動釣魚，手動收竿時停止 |
| `J` | 開關自動釣魚，開始時鎖定方向 |
| `K` | 切換自動進食，每次開始釣魚時預設開啟 |
| `Y` | 開啟附魔規劃 |

可在「選項 → 控制 → 按鍵設定 → Stillwater」重新指定按鍵。介面依照遊戲語言顯示，分別支援香港及台灣繁體中文。 [預設按鍵 · Stillwater](mod/docs/screenshots/zh_hk/controls.png)

釣竿的剩餘耐久度須高於 5。建議在快捷欄放置備用釣竿，並在快捷欄或副手備妥食物。玩家可在靜止的船或礦車上釣魚。離開起點超過一格、更換或離開載具均會停止釣魚。若魚鉤勾住生物，請先收竿，再向開闊水面拋竿。

![自動釣魚](mod/docs/screenshots/fishing.png)

### 箱內物品整理與經驗回收

| 箱子介面右側按鈕 | 功能 |
| :--- | :--- |
| `整理全箱` | 合併可堆疊的物品，優先排列漁獲，其餘物品按種類排列，空格集中於最後。已命名的物品亦會移動。 |
| `存入漁獲` → `魚類` / `寶物` | 將背包內符合所選類別的物品存入箱子，包括釣魚前已有的物品。 |
| `收附魔工具` | 將箱內的附魔工具、武器及釣竿移至背包。 |

開啟空置的砂輪，確認游標未持有物品。預覽時可按金框排除需要保留附魔的裝備。

`預覽批量除魔` → `確認除魔 N 件`  
**確認後將永久移除非詛咒附魔。請留在砂輪附近收集經驗。**

### 附魔規劃

![記錄容器 → Y → 手動取書 / 確認自動取書 → 鐵砧預覽](mod/docs/flows/zh_hk-enchanting.png)

[附魔書 Wiki · 43 種附魔的取得方法](mod/docs/BOOKS.md)　將游標移至附魔名稱或缺書提示，即可查看來源。

停止釣魚並離開載具，預留背包空間。依次開啟及關閉容器以記錄內容。規劃器只會使用同一維度內、距離不超過 10 格的已記錄容器。重新開啟容器即可更新記錄。 [附近附魔書](mod/docs/screenshots/zh_hk/nearby.png)

*下列數量及等級僅供示範，實際數值視乎物品而定。*

1. **`Y` → [選附魔](mod/docs/screenshots/zh_hk/planner.png) → `套用推薦`**  
   選擇裝備及附魔，使用 − / + 調整等級，或直接套用推薦組合。
2. **[取書](mod/docs/screenshots/zh_hk/pickup.png) → `自動取書 × 5`**<br>
   核對座標及欄位後，可按金框提示自行取書，或按顯示數量的按鈕自動取書。移動角色或按 Esc 即可取消。
3. **[鐵砧步驟](mod/docs/screenshots/zh_hk/anvil.png) → `Stillwater · 自動合成（預覽）` → `確認合成 · 29 級`**  
   取書不消耗經驗等級。請開啟空置的鐵砧，核對材料、結果及所需等級後再確認。已完成的步驟無法撤銷。

<details>
<summary>取書與鐵砧常見問題</summary>

| 情況 | 處理方法 |
|---|---|
| 找不到按鈕 | 確認面板標題顯示 `Stillwater 1.7.4` (Fabric) / `Stillwater 1.8.0` (NeoForge) / `Stillwater 1.8.1` (Forge)。若 `Y` 與其他模組衝突，請在按鍵設定的 Stillwater 分類重新指定「附魔規劃」。 |
| 按鈕無法使用 | 查看清單下方的提示，確認已選擇附魔目標。若所需書籍均在背包內，可直接使用鐵砧。 |
| 缺書或沒有記錄 | 靠近箱子，重新開啟並關閉。按 `Y` 查看尚欠的數量，補齊材料或調低目標等級。 |
| 背包已滿或書籍位於副手 | 預留空間，將副手的書籍移至背包，再按 `Y`。 |
| 途中停止 | 確認有安全路線通往箱子。如果箱內物品有變，重新開箱更新記錄。 |

</details>

### 獨立桌面版

桌面版可在 Minecraft 客戶端關閉時連接伺服器釣魚，支援自動換竿、儲存方向及斷線重試。使用期間電腦須保持開機及連線，無須安裝模組。

## 下載

### Forge 1.8.1 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-SHA256.txt) · [Minecraft × Forge](mod/docs/TESTS-1.8.1.md)

請將 Forge 通用 JAR 放入客戶端的 `mods` 資料夾。只安裝一個 Stillwater 版本。Minecraft 1.21.2 請選用 Fabric 或 NeoForge。

### NeoForge 1.8.0 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-SHA256.txt) · [Minecraft × NeoForge](mod/docs/TESTS-1.8.0.md)

請依據模組載入器選擇一個 Stillwater 檔案。使用 NeoForge 時，請將通用 JAR 放入客戶端的 `mods` 資料夾，無須安裝 Fabric API。部分遊戲版本使用測試版載入器，詳見測試記錄。

### Fabric 1.7.4 Universal

[Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10577565) · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

19 個遊戲版本共用一個 JAR。請安裝與遊戲版本相符的 Fabric API。Minecraft 1.21.x 使用 Java 21，26.x 使用 Java 25。

關閉遊戲，移除舊版 Stillwater 或 batch-grindstone JAR，將通用版放入該遊戲實例的 `mods` 資料夾。保留 Fabric API，使用 Fabric 啟動遊戲。

### 獨立桌面版 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| 系統 | 下載 | 開啟檔案 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

請完整解壓縮 ZIP 後再啟動，以本人的 Microsoft 帳戶登入。請勿分享登入碼。使用同一角色進入遊戲前，請先中斷桌面版連線。

<details>
<summary>桌面版登入、釣點設定與卡鉤處理</summary>

App 在你的電腦上連接伺服器，透過本機瀏覽器面板操作。可以自動拋竿、收竿、進食、換備用釣竿，亦可設定斷線重試次數。

1. 先用 Minecraft 進入伺服器，站在安全平地面向水面。把剩餘耐久大於 5 的釣竿和麵包放在快捷欄，預留背包空間，然後退出伺服器。
2. 下載適合電腦的 ZIP，**完整解壓**後執行上表的啟動檔。電腦要保持開機、連網及不進入睡眠。
3. 在面板輸入平時使用的伺服器地址，按「登入並開始釣魚」，在 Microsoft 官方頁面完成授權。App 透過 `prismarine-auth` 使用 Nintendo Switch 裝置登入流程，授權頁可能顯示該名稱。只輸入自己剛剛要求的登入碼。
4. 如需儲存方向，可先選「只連線」，調整後按「儲存釣點及方向」。儲存釣點不會傳送角色。換了維度或離開原位超過一格，請回到原位或重新儲存。
5. 關閉瀏覽器分頁後仍會繼續釣魚。要用同一角色開遊戲，先按「中斷連線」。要完全退出，按「結束程式」。

**注意**　背包滿了不會自動停止。建議先試釣幾竿，確認魚鉤落水和收集裝置正常。請勿分享登入碼、面板網址或 `.stillwater` 資料夾。登入憑證只保留在程式記憶體，完全退出或授權到期後需要重新登入。

「釣點設定 → 卡鉤自動恢復」預設開啟。勾到玩家或生物時，桌面版會暫時切換至其他欄位，等伺服器確認魚鉤消失，再按原方向重拋。連續卡鉤時依次等 3 秒、30 秒、15 分鐘、30 分鐘，之後由 3 秒重新循環。有魚上鉤亦會重設。自動重連會保留剩餘時間。請用主手拿竿，副手不要放釣竿，快捷欄留一格空位或放其他物品。無法鬆鉤時會按自動重連設定處理。手動暫停或受傷後不會自行恢復。

</details>

## 更新

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　附魔規劃器可顯示附魔書的取得方法。「整理全箱」涵蓋所有物品，包括已命名的物品，並將空格集中於最後。

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　附魔規劃分為選擇附魔、取書及檢視鐵砧步驟。自動取書支援透過縫隙開箱，並可逐格上落。

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　啟動時自動檢查更新。連線期間選擇「中斷連線並更新」可保留登入狀態及釣點。完全退出或授權到期後須重新登入。

<details>
<summary>舊版更新教學</summary>

- **由 0.4.1 至 0.4.3 升級**　「立即更新」變灰時，按「返回」→「中斷連線」（或「取消重連」）→「更新」→「立即更新」。暫停釣魚仍然在線，不用登出。
- **App 0.4.4 或以上**　開啟面板會自動檢查。釣魚中或暫停時可按「中斷連線並更新」。驗證更新包後才會中斷遊戲，保留登入及釣點。完成後按「連線並開始釣魚」。
- **App 0.4.0 顯示「暫時無法檢查更新」**　展開「更新 → GitHub 更新來源」，填入 `AnsonHui6040/Stillwater`，按「儲存並檢查 → 立即更新」。
- **App 0.3.0**　從[下載頁](https://github.com/AnsonHui6040/Stillwater/releases/latest)取得一次 `.swupdate`，在「更新 → 選擇更新包」安裝。首次安裝或使用 0.2.0，請下載完整 ZIP。
- **Mod**　須另外更換 JAR。App 更新不會修改遊戲的 `mods` 資料夾。

</details>

## 索引

[語言](#語言) · [介紹](#介紹) · [功能](#功能) · [下載](#下載) · [更新](#更新)

[自動釣魚](mod/docs/flows/zh_hk-fishing.png) · [附魔規劃](mod/docs/flows/zh_hk-enchanting.png) · [遊戲圖解](mod/docs/GALLERY.md) · [歷代版本](https://github.com/AnsonHui6040/Stillwater/releases)

[原始碼](mod/) · [建構教學](mod/README.md) · [檔案結構](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 授權適用於模組的原創程式碼、資源及文件。獨立桌面版沿用原有條款。自動操作僅限於單人世界或允許此功能的伺服器使用。Stillwater 並非 Mojang 或 Microsoft 的官方產品。
