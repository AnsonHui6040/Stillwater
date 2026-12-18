<img src="assets/stillwater.png" alt="Stillwater" width="96" height="96" />

# Stillwater · Minecraft Java 26.4

[繁體中文](README.md)　·　[English](README.en.md)　·　[ภาษาไทย](README.th.md)

想喺遊戲內自動取書、用鐵砧合成、釣魚或整理箱子，下載 **Fabric Mod**。想關掉 Minecraft 視窗繼續釣魚，下載 **獨立 App**。兩款可以分開使用。

| 下載 | 平台 | 開啟 |
|---|---|---|
| [Mod 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar) | Fabric · Java Edition 26.4 | `mods/` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | Windows x64 | `Stillwater.exe` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | macOS · Apple silicon | `Stillwater.command` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | Linux x64 | `./Stillwater.sh` |

[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1) · [JAR SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)

下載毋須登入 GitHub。請使用自己嘅 Minecraft Java 帳號，只喺伺服器允許嘅範圍內使用自動功能。唔支援基岩版。

## Fabric Mod 1.7.1

**語言**　在 Minecraft「選項 → 語言」揀好語言並套用，再按 `Y` 開啟面板。Stillwater 會跟住遊戲轉，毋須另外裝語言包。支援繁體中文（香港）、繁體中文（台灣）、簡體中文、英文（美國）、泰文、日文、韓文、西班牙文（西班牙）同葡萄牙文（巴西）。香港版用「魚竿、三文魚」，台灣版用「釣竿、鮭魚」。未支援嘅語言會顯示英文。

**安裝要求**　Minecraft Java 26.4、Java 25 或以上、Fabric Loader 0.20.1 或以上、適用於 26.4 嘅 Fabric API 0.169.3 或以上。

關閉遊戲，喺你使用嘅遊戲實例 `mods` 資料夾移走舊版 Stillwater 或 `batch-grindstone`，放入 `Stillwater-1.7.1-fabric-26.4.jar`。保留 Fabric API，再用 Fabric 啟動遊戲。只需安裝喺客戶端。

### 按鍵設定與開源檔案

到「選項 → 控制 → 按鍵設定」，向下捲到 **Stillwater**。預設 **J** 開關自動釣魚及鎖定方向、**K** 開關自動進食、**Y** 開啟附魔規劃。舊版改過嘅按鍵會保留，附魔提示亦會跟住改。MIT 授權只涵蓋 Mod 自有程式碼、資源同文件。獨立 App 維持原有條款。

[原始碼與建構](mod/README.md) · [檔案索引](mod/docs/FILES.md) · [七張遊戲截圖與解說](mod/docs/GALLERY.md) · [下載原始碼](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [MIT](mod/LICENSE) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

![Stillwater · J K Y](mod/docs/screenshots/zh_hk/controls.png)

### 自動取書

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

### 鐵砧合成

已經有齊材料，可以直接合成。想自己操作就睇「鐵砧步驟」，指向每步可查看左右格、成品同費用。

1. 將書同目標裝備放入背包或快捷欄。按 `Y` 選實際裝備或「只合書」，設定目標附魔。
2. 打開鐵砧，清空輸入格同游標，按「Stillwater · 自動合成（預覽）」。
3. 核對材料、成品同總費用，再按「確認合成」。費用或成品有變會停止。**已完成嘅步驟無法復原。**

### 釣魚、整理同砂輪

- **坐低釣魚**　坐定礦車或船後，手持釣竿望向水面按右鍵，或者按 `J` 開始。離座、轉乘、離開起點超過一格都會停止。
- **釣魚**　手持釣竿對準水面，按右鍵拋竿即啟動，手動收竿會停止。預設按 `J` 切換自動釣魚，按 `K` 切換自動進食。
- **開箱**　一鍵收取附魔工具、整理箱內漁獲，或按類別存入物品。存入前留意背包內原有的弓、釣竿及附魔書也可能符合分類。
- **砂輪**　先清空砂輪和游標上的物品，再預覽。點擊金框可排除要保留的裝備。**確認後會永久移除非詛咒附魔**，請留在砂輪旁拾取經驗。

## 獨立 App · 關掉 Minecraft 也能釣魚

App 在你的電腦上連接伺服器，透過本機瀏覽器面板操作。可以自動拋竿、收竿、進食、換備用釣竿，亦可設定斷線重試次數。

1. 先用 Minecraft 進入伺服器，站在安全平地面向水面。把剩餘耐久大於 5 的釣竿和麵包放在快捷欄，預留背包空間，然後退出伺服器。
2. 下載適合電腦的 ZIP，**完整解壓**後執行上表的啟動檔。電腦要保持開機、連網及不進入睡眠。
3. 在面板輸入平時使用的伺服器地址，按「登入並開始釣魚」，在 Microsoft 官方頁面完成授權。App 透過 `prismarine-auth` 使用 Nintendo Switch 裝置登入流程，授權頁可能顯示該名稱。只輸入自己剛剛要求的登入碼。
4. 想記住方向，可先選「只連線」，調整後按「儲存釣點及方向」。儲存釣點不會傳送角色。換了維度或離開原位超過一格，請回到原位或重新儲存。
5. 關閉瀏覽器分頁後仍會繼續釣魚。要用同一角色開遊戲，先按「中斷連線」。要完全退出，按「結束程式」。

**注意**　背包滿了不會自動停止。建議先試釣幾竿，確認魚鉤落水和收集裝置正常。請勿分享登入碼、面板網址或 `.stillwater` 資料夾。登入憑證只保留在程式記憶體，完全退出或授權到期後需要重新登入。

「釣點設定 → 卡鉤自動恢復」預設開啟。勾到玩家或生物時，App 會切走釣竿，等伺服器確認魚鉤消失，再按原方向重拋。連續卡鉤時依次等 3 秒、30 秒、15 分鐘、30 分鐘，之後由 3 秒重新循環。有魚上鉤亦會重設。自動重連會保留剩餘時間。請用主手拿竿，副手不要放釣竿，快捷欄留一格空位或放其他物品。無法鬆鉤時會按自動重連設定處理。手動暫停或受傷後不會自行恢復。

## 更新

- **由 0.4.1 至 0.4.3 升級**　「立即更新」變灰時，按「返回」→「中斷連線」（或「取消重連」）→「更新」→「立即更新」。暫停釣魚仍然在線，不用登出。
- **App 0.4.4 或以上**　開啟面板會自動檢查。釣魚中或暫停時可按「中斷連線並更新」。驗證更新包後才會中斷遊戲，保留登入及釣點。完成後按「連線並開始釣魚」。
- **App 0.4.0 顯示「暫時無法檢查更新」**　展開「更新 → GitHub 更新來源」，填入 `AnsonHui6040/Stillwater`，按「儲存並檢查 → 立即更新」。
- **App 0.3.0**　從[下載頁](https://github.com/AnsonHui6040/Stillwater/releases/latest)取得一次 `.swupdate`，在「更新 → 選擇更新包」安裝。首次安裝或使用 0.2.0，請下載完整 ZIP。
- **Mod**　須另外更換 JAR。App 更新不會修改遊戲的 `mods` 資料夾。

---

非官方工具，與 Mojang 或 Microsoft 無關。
