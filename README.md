# Stillwater · Minecraft Java 26.4

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/latest) · [Mod 1.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.5.0)**　｜　[繁體中文](README.md)　·　[English](README.en.md)　·　[ภาษาไทย](README.th.md)

**Stillwater 是 Minecraft Java 版的自動釣魚工具。** 想關掉遊戲視窗繼續釣魚，選獨立 App。想在遊戲中釣魚、整理漁獲、批量除魔或用鐵砧自動合成，選 Fabric Mod。兩款可以分開使用。

| 下載 | 平台 | 開啟 |
|---|---|---|
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | Windows x64 | `Stillwater.exe` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | macOS · Apple silicon | `Stillwater.command` |
| [App 0.4.6 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | Linux x64 | `./Stillwater.sh` |
| [Mod 1.5.0 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.5.0/Stillwater-1.5.0-fabric-26.4.jar) | Fabric · Java Edition 26.4 | `mods/` |

## 繁體中文

下載毋須登入 GitHub。每人使用自己的 Minecraft Java 版帳號。**只限在允許自動釣魚的伺服器使用。** 不支援基岩版。

### 獨立 App · 關掉 Minecraft 也能釣魚

App 在你的電腦上連接伺服器，透過本機瀏覽器面板操作。可以自動拋竿、收竿、進食、換備用釣竿，亦可設定斷線重試次數。

1. 先用 Minecraft 進入伺服器，站在安全平地面向水面。把剩餘耐久大於 5 的釣竿和麵包放在快捷欄，預留背包空間，然後退出伺服器。
2. 下載適合電腦的 ZIP，**完整解壓**後執行上表的啟動檔。電腦要保持開機、連網及不進入睡眠。
3. 在面板輸入平時使用的伺服器地址，按「登入並開始釣魚」，在 Microsoft 官方頁面完成授權。App 透過 `prismarine-auth` 使用 Nintendo Switch 裝置登入流程，授權頁可能顯示該名稱。只輸入自己剛剛要求的登入碼。
4. 想記住方向，可先選「只連線」，調整後按「儲存釣點及方向」。儲存釣點不會傳送角色。換了維度或離開原位超過一格，請回到原位或重新儲存。
5. 關閉瀏覽器分頁後仍會繼續釣魚。要用同一角色開遊戲，先按「中斷連線」。要完全退出，按「結束程式」。

**注意**　背包滿了不會自動停止。建議先試釣幾竿，確認魚鉤落水和收集裝置正常。請勿分享登入碼、面板網址或 `.stillwater` 資料夾。登入憑證只保留在程式記憶體，完全退出或授權到期後需要重新登入。

「釣點設定 → 卡鉤自動恢復」預設開啟。勾到玩家或生物時，App 會切走釣竿，等伺服器確認魚鉤消失，再按原方向重拋。連續卡鉤時依次等 3 秒、30 秒、15 分鐘、30 分鐘，之後由 3 秒重新循環。有魚上鉤亦會重設。自動重連會保留剩餘時間。請用主手拿竿，副手不要放釣竿，快捷欄留一格空位或放其他物品。無法鬆鉤時會按自動重連設定處理。手動暫停或受傷後不會自行恢復。

### Fabric Mod · 在遊戲內使用

安裝 Minecraft Java 26.4、Java 25 或以上、Fabric Loader 0.20.1 或以上，以及適用於 26.4 的 Fabric API 0.169.3 或以上。關閉遊戲，移除舊版 Stillwater 或 `batch-grindstone`，將新 JAR 放入遊戲實例的 `mods` 資料夾，保留 Fabric API，再用 Fabric 啟動。

- **附魔規劃（Y）**　打開再關閉附近嘅箱、木桶或界伏盒。按 `Y` 選裝備或「只合書」，剔選附魔，再用 `− / +` 調整目標等級。亦可以按「套用推薦」。規劃會略過詛咒書，裝備範例只供估算。
- **取書步驟**　按箱座標、行列同格位搵書，開箱後手動攞金框標示嘅書。只會用同一維度 10 格內曾經打開嘅容器記錄。重開箱再關閉可更新，離線或轉維度會清除記錄。查看清單唔會扣經驗。
- **鐵砧自動合成**　可以照「鐵砧步驟」手動合成，亦可以獨立使用自動合成。將書同目標裝備放喺背包或快捷欄，按 `Y` 選實際裝備或「只合書」。清空鐵砧同游標，按「自動合成（預覽）」核對材料、成品同總費用，再按「確認合成」。途中可以停止，已完成嘅步驟無法復原。只喺允許自動操作嘅伺服器使用。
- **坐低釣魚**　坐定礦車或船後，手持釣竿望向水面按右鍵，或者按 `J` 開始。離座、轉乘、離開起點超過一格都會停止。
- **釣魚**　手持釣竿對準水面，按右鍵拋竿即啟動，手動收竿會停止。預設按 `J` 切換自動釣魚，按 `K` 切換自動進食。
- **開箱**　一鍵收取附魔工具、整理箱內漁獲，或按類別存入物品。存入前留意背包內原有的弓、釣竿及附魔書也可能符合分類。
- **砂輪**　先清空砂輪和游標上的物品，再預覽。點擊金框可排除要保留的裝備。**確認後會永久移除非詛咒附魔**，請留在砂輪旁拾取經驗。

### 更新

- **由 0.4.1 至 0.4.3 升級**　「立即更新」變灰時，按「返回」→「中斷連線」（或「取消重連」）→「更新」→「立即更新」。暫停釣魚仍然在線，不用登出。
- **App 0.4.4 或以上**　開啟面板會自動檢查。釣魚中或暫停時可按「中斷連線並更新」。驗證更新包後才會中斷遊戲，保留登入及釣點。完成後按「連線並開始釣魚」。
- **App 0.4.0 顯示「暫時無法檢查更新」**　展開「更新 → GitHub 更新來源」，填入 `AnsonHui6040/Stillwater`，按「儲存並檢查 → 立即更新」。
- **App 0.3.0**　從[下載頁](https://github.com/AnsonHui6040/Stillwater/releases/latest)取得一次 `.swupdate`，在「更新 → 選擇更新包」安裝。首次安裝或使用 0.2.0，請下載完整 ZIP。
- **Mod**　須另外更換 JAR。App 更新不會修改遊戲的 `mods` 資料夾。

---

非官方工具，與 Mojang 或 Microsoft 無關。
