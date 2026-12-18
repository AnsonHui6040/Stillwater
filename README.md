# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## 語言

**繁體中文（香港）**　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介紹

**Stillwater** 係一個 Fabric 客戶端 Mod。你揀好想要嘅附魔同等級，佢會列出要去邊個箱攞書、點樣合成同要用幾多級經驗。想掛機釣魚，拎住釣竿對準水面撳右鍵就得。

![附魔規劃](mod/docs/screenshots/zh_hk/planner.png)

*香港繁中實機示範。鑽石鎬揀咗四項附魔，兩本效率 IV 可以合成效率 V。星號代表推薦項目。*

## 功能

喺「選項 → 控制 → 按鍵設定」向下捲到 **Stillwater** 就可以改鍵。介面跟 Minecraft 語言切換，香港同台灣繁中分開顯示。

| 預設按鍵 | 功能 |
| :--- | :--- |
| `J` | 自動釣魚同鎖定方向 |
| `K` | 自動食嘢 |
| `Y` | 附魔規劃 |

[預設按鍵 · Stillwater](mod/docs/screenshots/zh_hk/controls.png)

### 釣魚、整理同砂輪

右鍵拋竿即開始，手動收竿就會停。坐喺停定嘅礦車或船都釣到。落車、轉乘其他載具或離開起點超過一格會停止釣魚。

開箱可以一鍵收附魔工具、整理漁獲或者按類別存入物品。存入前記得檢查背包，同類物品都可能一齊存入。砂輪預覽時撳金框可以排除要保留嘅工具，**確認除魔後無法還原**。

### 附魔規劃

1. **[附近附魔書](mod/docs/screenshots/zh_hk/nearby.png)**　開完箱記得閂返。按 **Y** 就睇到同一維度、10 格內曾經開過嘅箱。內容有變就重開，轉維度或離線後要重新記錄。
2. **[取書步驟](mod/docs/screenshots/zh_hk/pickup.png)**　揀裝備同目標等級，按「自動取書」睇清楚箱位同欄位。可以自己攞，亦可以再確認自動行去攞。要有平路，郁動或按 Esc 可以停。
3. **[鐵砧步驟](mod/docs/screenshots/zh_hk/anvil.png)**　睇清楚每步用料同等級，再去空鐵砧預覽同確認合成。取書唔會扣經驗，完成咗嘅合成就唔可以撤銷。

<details>
<summary>取書、鐵砧同常見問題</summary>

#### 自動取書

**按 `Y` 開啟「附魔規劃」。每頁底部「關閉」左邊都有「自動取書」。** 取書唔會扣經驗，亦唔會自動開始合成。

1. **記錄箱子**　先打開再關閉附近嘅箱、木桶或界伏盒。模組只會用同一維度、10 格內曾開過嘅容器記錄。重開箱可以更新，離線或轉維度後要重新記錄。
2. **揀附魔**　關閉其他介面，按 `Y`，選背包內嘅裝備或「只合書」。剔選附魔，再用 `− / +` 調整等級，亦可以按「套用推薦」。規劃會略過有詛咒嘅書，裝備範例只供估算。
3. **核對清單**　從「選附魔」按「自動取書」，查看箱子座標、格位及書名。想自己攞書，可以按清單開箱，搵金框標示嘅書。
4. **出發**　在「取書步驟」按 **「自動取書 × 數量」**。角色會沿同層平路開箱，只攞計劃欠缺嘅書，再嘗試行返起點。移動或按 `Esc` 可停止。

| 遇到嘅情況 | 點處理 |
|---|---|
| 搵唔到按鈕 | 確認面板標題有 `Stillwater 1.7.1`。如果 `Y` 開咗其他模組，到按鍵設定搵 Stillwater 分類，重新指定「附魔規劃」。 |
| 按鈕變灰 | 睇清單下方嘅提示。未揀目標就先選附魔。如果書已經喺背包，直接去鐵砧。 |
| 缺書或未有記錄 | 企近箱子，重新開箱再關閉。按 `Y` 查看仲差幾多本，補齊材料或調低目標等級。 |
| 背包滿或書喺副手 | 騰出足夠空格，將副手嘅書放入背包，再按 `Y`。 |
| 途中停止 | 確認有同層平路通往箱子。如果箱內物品有變，重新開箱更新記錄。 |

#### 鐵砧合成

已經有齊材料，可以直接合成。想自己操作就睇「鐵砧步驟」，指向每步可查看左右格、成品同費用。

1. 將書同目標裝備放入背包或快捷欄。按 `Y` 選實際裝備或「只合書」，設定目標附魔。
2. 打開鐵砧，清空輸入格同游標，按「Stillwater · 自動合成（預覽）」。
3. 核對材料、成品同總費用，再按「確認合成」。費用或成品有變會停止。**已完成嘅步驟無法復原。**

#### 釣魚、整理同砂輪

- **坐低釣魚**　坐定礦車或船後，手持釣竿望向水面按右鍵，或者按 `J` 開始。離座、轉乘、離開起點超過一格都會停止。
- **釣魚**　手持釣竿對準水面，按右鍵拋竿即啟動，手動收竿會停止。預設按 `J` 切換自動釣魚，按 `K` 切換自動進食。
- **開箱**　一鍵收取附魔工具、整理箱內漁獲，或按類別存入物品。存入前留意背包內原有的弓、釣竿及附魔書也可能符合分類。
- **砂輪**　先清空砂輪和游標上的物品，再預覽。點擊金框可排除要保留的裝備。**確認後會永久移除非詛咒附魔**，請留在砂輪旁拾取經驗。

</details>

### 獨立 App

想閂住 Minecraft 釣魚，可以用獨立 App。電腦要保持開機同連線。App 支援自動換竿、儲存方向同斷線重試，唔需要裝 Mod。

## 下載

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [原始碼 ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

閂遊戲，移走舊版 Stillwater 或 batch-grindstone JAR，將新版放入遊戲實例嘅 `mods` 資料夾。保留 Fabric API，用 Fabric 開遊戲。

### 獨立 App 0.4.6

| 系統 | 下載 | 開啟檔案 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

完整解壓 ZIP 再啟動。用自己嘅 Microsoft 帳號登入，唔好分享登入碼。用同一角色入遊戲之前，先喺 App 中斷連線。

<details>
<summary>App 登入、釣點同卡鉤處理</summary>

App 在你的電腦上連接伺服器，透過本機瀏覽器面板操作。可以自動拋竿、收竿、進食、換備用釣竿，亦可設定斷線重試次數。

1. 先用 Minecraft 進入伺服器，站在安全平地面向水面。把剩餘耐久大於 5 的釣竿和麵包放在快捷欄，預留背包空間，然後退出伺服器。
2. 下載適合電腦的 ZIP，**完整解壓**後執行上表的啟動檔。電腦要保持開機、連網及不進入睡眠。
3. 在面板輸入平時使用的伺服器地址，按「登入並開始釣魚」，在 Microsoft 官方頁面完成授權。App 透過 `prismarine-auth` 使用 Nintendo Switch 裝置登入流程，授權頁可能顯示該名稱。只輸入自己剛剛要求的登入碼。
4. 想記住方向，可先選「只連線」，調整後按「儲存釣點及方向」。儲存釣點不會傳送角色。換了維度或離開原位超過一格，請回到原位或重新儲存。
5. 關閉瀏覽器分頁後仍會繼續釣魚。要用同一角色開遊戲，先按「中斷連線」。要完全退出，按「結束程式」。

**注意**　背包滿了不會自動停止。建議先試釣幾竿，確認魚鉤落水和收集裝置正常。請勿分享登入碼、面板網址或 `.stillwater` 資料夾。登入憑證只保留在程式記憶體，完全退出或授權到期後需要重新登入。

「釣點設定 → 卡鉤自動恢復」預設開啟。勾到玩家或生物時，App 會切走釣竿，等伺服器確認魚鉤消失，再按原方向重拋。連續卡鉤時依次等 3 秒、30 秒、15 分鐘、30 分鐘，之後由 3 秒重新循環。有魚上鉤亦會重設。自動重連會保留剩餘時間。請用主手拿竿，副手不要放釣竿，快捷欄留一格空位或放其他物品。無法鬆鉤時會按自動重連設定處理。手動暫停或受傷後不會自行恢復。

</details>

## 更新

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　新增獨立按鍵分類，保留舊有改鍵。九種語言嘅提示會顯示你實際設定嘅規劃鍵。更新 Mod 要自行換 JAR。

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　啟動時自動檢查更新。在線時揀「中斷連線並更新」可以保留登入同釣點。完全退出或登入過期後要重新登入。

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

[七張遊戲圖解](mod/docs/GALLERY.md) · [歷代版本](https://github.com/AnsonHui6040/Stillwater/releases)

[原始碼](mod/) · [建構教學](mod/README.md) · [檔案結構](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 適用於 Mod 原創程式碼、資源同文件。獨立 App 沿用原有條款。請只喺單人世界或允許自動化嘅伺服器使用。非 Mojang 或 Microsoft 官方產品。
