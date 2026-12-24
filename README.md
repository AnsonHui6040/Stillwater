# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 語言

**繁體中文（香港）**　·　[繁體中文（台灣）](README.zh-TW.md)　·　[简体中文](README.zh-CN.md)  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介紹

**Stillwater 係 Minecraft Java 版嘅自動釣魚 Mod。** 拎住釣竿對準水面，撳一下右鍵就得。魚一上鈎，Mod 會自動收竿再拋，唔使長撳，亦唔使再撳 J。

![釣竿對準水面 → 右鍵一下 → 等魚上鈎 → 自動收竿 → 自動重拋](mod/docs/flows/zh_hk-fishing.png)

## 功能

| 預設按鍵 | 功能 |
| :--- | :--- |
| 右鍵 | 拋竿即開始，手動收竿就停 |
| `J` | 開關自動釣魚，開始時鎖定方向 |
| `K` | 開關自動食嘢，每次開始釣魚預設開啟 |
| `Y` | 開啟附魔規劃 |

喺「選項 → 控制 → 按鍵設定」向下捲到 **Stillwater** 就可以改鍵。介面跟 Minecraft 語言切換，香港同台灣繁中分開顯示。 [預設按鍵 · Stillwater](mod/docs/screenshots/zh_hk/controls.png)

釣竿耐久要多過 5。快捷欄放支後備竿，麵包放快捷欄或副手。坐喺停定嘅船或礦車都釣到。離開起點超過一格、轉車或落車會停。勾到生物時，先收竿，再對準空曠水面拋竿。

![自動釣魚](mod/docs/screenshots/fishing.png)

### 漁獲點整理？

| 開箱後撳右邊嘅掣 | 功能 |
| :--- | :--- |
| `整理全箱` (1.7.4) | 合併相同物品，漁獲排先，其他物品按種類排，空格放最後。改名物品都會移動。 |
| `存入漁獲` → `魚類` / `寶物` | 揀類別，將背包同類物品存入箱 |
| `收附魔工具` | 將箱內附魔工具、武器同釣竿收落背包 |

開空砂輪，清空游標。撳金框可以排除要保留嘅工具。

`預覽批量除魔` → `確認除魔 N 件`  
**確認會永久移除非詛咒附魔。留喺砂輪附近收經驗。**

### 附魔規劃

![開箱再閂箱 → Y → 自己攞書 / 確認自動取書 → 鐵砧預覽](mod/docs/flows/zh_hk-enchanting.png)

[附魔書 Wiki · 43 種附魔同取得方法](mod/docs/BOOKS.md)　1.7.4 可將滑鼠放喺附魔名或缺書提示睇來源。

停低釣魚，落車，預留背包空位。開完箱再閂返，規劃器只會記低同一維度、10 格內開過嘅箱。重開就更新。 [附近附魔書](mod/docs/screenshots/zh_hk/nearby.png)

*示範數字會跟你嘅物品改變。*

1. **`Y` → [選附魔](mod/docs/screenshots/zh_hk/planner.png) → `套用推薦`**  
   揀裝備、剔選附魔，用 − / + 調等級，亦可以用推薦組合。
2. **[取書](mod/docs/screenshots/zh_hk/pickup.png) → `自動取書 × 5`**<br>
   先睇座標同欄位，跟金框自己攞，或者再撳有數量嘅掣自動攞。郁動或按 Esc 可以取消。
3. **[鐵砧步驟](mod/docs/screenshots/zh_hk/anvil.png) → `Stillwater · 自動合成（預覽）` → `確認合成 · 29 級`**  
   取書唔扣經驗。開空鐵砧，核對材料、結果同等級先確認。完成咗嘅步驟唔可以復原。

<details>
<summary>取書、鐵砧同常見問題</summary>

| 遇到嘅情況 | 點處理 |
|---|---|
| 搵唔到按鈕 | 確認面板標題有 `Stillwater 1.7.4`。如果 `Y` 開咗其他模組，到按鍵設定搵 Stillwater 分類，重新指定「附魔規劃」。 |
| 按鈕變灰 | 睇清單下方嘅提示。未揀目標就先選附魔。如果書已經喺背包，直接去鐵砧。 |
| 缺書或未有記錄 | 企近箱子，重新開箱再關閉。按 `Y` 查看仲差幾多本，補齊材料或調低目標等級。 |
| 背包滿或書喺副手 | 騰出足夠空格，將副手嘅書放入背包，再按 `Y`。 |
| 途中停止 | 確認有安全路線通往箱子。如果箱內物品有變，重新開箱更新記錄。 |

</details>

### 獨立 App

想閂住 Minecraft 釣魚，可以用獨立 App。電腦要保持開機同連線。App 支援自動換竿、儲存方向同斷線重試，唔需要裝 Mod。

## 下載

### Fabric Mod 1.7.4 Universal

**[Stillwater 1.7.4 · Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-SHA256.txt) · [原始碼 ZIP](https://github.com/AnsonHui6040/Stillwater/archive/refs/tags/mod-v1.7.4.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting) · [1.7.3](VERSIONS.md)

Minecraft Java **1.21–26.4.1** · Fabric Loader **0.20.1+** · [Fabric API](https://modrinth.com/mod/fabric-api/versions)

19 個版本共用一個通用 JAR。Fabric API 要配合你嘅 Minecraft 版本。桌面版仍然可以自動偵測伺服器版本。

閂遊戲，移走舊版 Stillwater 或 batch-grindstone JAR，將新版放入遊戲實例嘅 `mods` 資料夾。保留 Fabric API，用 Fabric 開遊戲。

### 獨立 App 0.5.0

| 系統 | 下載 | 開啟檔案 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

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

**[Mod 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　將滑鼠放喺附魔名或缺書提示，就可以睇取得方法。「整理全箱」會整理埋改名物品同非漁獲，空格排到最後。

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　選附魔、取書、睇鐵砧步驟分成三步。自動取書會試箱邊嘅縫隙，每步最多上落一格。

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　啟動時自動檢查更新。在線時揀「中斷連線並更新」可以保留登入同釣點。完全退出或登入過期後要重新登入。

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

MIT 適用於 Mod 原創程式碼、資源同文件。獨立 App 沿用原有條款。請只喺單人世界或允許自動化嘅伺服器使用。非 Mojang 或 Microsoft 官方產品。
