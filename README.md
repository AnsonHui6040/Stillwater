# Stillwater · Minecraft Java 26.4

**[下載最新版 · Download · ดาวน์โหลด](https://github.com/AnsonHui6040/Stillwater/releases/latest)**　｜　[繁體中文](#繁體中文)　·　[English](#english)　·　[ภาษาไทย](#ภาษาไทย)

**Stillwater 是 Minecraft Java 版的自動釣魚工具。** 想關掉遊戲視窗繼續釣魚，選獨立 App。想在遊戲中釣魚、整理漁獲或用砂輪批量除魔，選 Fabric Mod。兩款可以分開使用。

**Auto-fishing for Minecraft Java.** Choose the standalone app to fish with Minecraft closed, or the Fabric mod for in-game fishing, chest sorting and batch disenchanting.

**เครื่องมือตกปลาอัตโนมัติสำหรับ Minecraft Java** เลือกแอปแยกเพื่อตกปลาโดยไม่ต้องเปิดเกม หรือเลือกม็อด Fabric เพื่อตกปลา จัดหีบ และลบมนตร์หลายชิ้นในเกม

| 下載 · Download · ดาวน์โหลด | 平台 · Platform | 開啟 · Open |
|---|---|---|
| [App 0.4.4 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.4/Stillwater-0.4.4-Windows-x64.zip) | Windows x64 | `Stillwater.exe` |
| [App 0.4.4 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.4/Stillwater-0.4.4-macOS-arm64.zip) | macOS · Apple silicon | `Stillwater.command` |
| [App 0.4.4 · ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.4/Stillwater-0.4.4-Linux-x64.zip) | Linux x64 | `./Stillwater.sh` |
| [Mod 1.3.0 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.4/Stillwater-1.3.0-fabric-26.4.jar) | Fabric · Java Edition 26.4 | `mods/` |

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

### Fabric Mod · 在遊戲內使用

安裝 Minecraft Java 26.4、Java 25 或以上、Fabric Loader 0.20.1 或以上，以及適用於 26.4 的 Fabric API 0.169.3 或以上。關閉遊戲，移除舊版 Stillwater 或 `batch-grindstone`，將新 JAR 放入遊戲實例的 `mods` 資料夾，保留 Fabric API，再用 Fabric 啟動。

- **釣魚**　手持釣竿對準水面，按右鍵拋竿即啟動，手動收竿會停止。預設按 `J` 切換自動釣魚，按 `K` 切換自動進食。
- **開箱**　一鍵收取附魔工具、整理箱內漁獲，或按類別存入物品。存入前留意背包內原有的弓、釣竿及附魔書也可能符合分類。
- **砂輪**　先清空砂輪和游標上的物品，再預覽。點擊金框可排除要保留的裝備。**確認後會永久移除非詛咒附魔**，請留在砂輪旁拾取經驗。

### 更新

- **由 0.4.1 至 0.4.3 升級**　「立即更新」變灰時，按「返回」→「中斷連線」（或「取消重連」）→「更新」→「立即更新」。暫停釣魚仍然在線，不用登出。
- **App 0.4.4 或以上**　開啟面板會自動檢查。釣魚中或暫停時可按「中斷連線並更新」。驗證更新包後才會中斷遊戲，保留登入及釣點。完成後按「連線並開始釣魚」。
- **App 0.4.0 顯示「暫時無法檢查更新」**　展開「更新 → GitHub 更新來源」，填入 `AnsonHui6040/Stillwater`，按「儲存並檢查 → 立即更新」。
- **App 0.3.0**　從[下載頁](https://github.com/AnsonHui6040/Stillwater/releases/latest)取得一次 `.swupdate`，在「更新 → 選擇更新包」安裝。首次安裝或使用 0.2.0，請下載完整 ZIP。
- **Mod**　須另外更換 JAR。App 更新不會修改遊戲的 `mods` 資料夾。

## English

No GitHub sign-in is needed to download. Use your own Minecraft Java account and **only play on servers that allow automated fishing**. Bedrock Edition is unsupported.

### Standalone app

1. Join the server in Minecraft, stand somewhere safe facing water, put a rod with more than 5 durability and bread in the hotbar, leave inventory space, then disconnect.
2. Extract the **entire ZIP** and open the launcher listed above. Keep the computer awake and online. Minecraft can stay closed.
3. Enter your usual server address in the local browser panel. Choose **Sign in & fish** and authorize your own account on Microsoft's sign-in page. The `prismarine-auth` device flow may show Nintendo Switch during sign-in. Never share the device code, panel URL or `.stillwater` folder.
4. The app casts, reels in, eats and switches to spare rods. You can set reconnect attempts and save your aim. Saving a spot does not teleport you. Check your collection setup first, as fishing continues with a full inventory.
5. Closing the browser tab keeps the app running. Select **Disconnect** before joining in Minecraft with the same account, or **Quit** to exit completely.

### In-game Fabric mod

Use Minecraft Java 26.4, Java 25+, Fabric Loader 0.20.1+ and Fabric API 0.169.3+ for 26.4. Close the game, remove any older Stillwater or `batch-grindstone` JAR, put the new JAR in the instance's `mods` folder and launch Fabric. Keep Fabric API installed.

- Right-click to cast and start. Reel in manually to stop. Default keys are `J` for fishing and `K` for auto-eat.
- Open a chest to take enchanted gear, sort catches or store items by category. Matching items you already carry may also be deposited.
- Preview gear at an empty grindstone. Click gold outlines to exclude items. **Confirming permanently removes non-curse enchantments.** Stay nearby to collect XP.

### Updates

If **Update now** is grey on 0.4.1–0.4.3, select **Back → Disconnect** (or **Cancel retry**), then **Update → Update now**. Pausing keeps you connected. Stay signed in.

App 0.4.4+ checks on startup. While online or paused, select **Disconnect and update**. The app verifies the download before disconnecting, keeps your sign-in and fishing spots, and waits for you to select **Connect & fish**. A full quit or expired session requires a new sign-in.

On 0.4.0, open **Update → GitHub update source**, enter `AnsonHui6040/Stillwater` and select **Save and check → Update now**. On 0.3.0, select the release's `.swupdate` once in **Update**. New installs and 0.2.0 require the full ZIP. Update the mod separately by replacing its JAR.

## ภาษาไทย

ดาวน์โหลดได้โดยไม่ต้องลงชื่อเข้าใช้ GitHub ใช้บัญชี Minecraft Java ของตัวเองและ **ใช้เฉพาะเซิร์ฟเวอร์ที่อนุญาตให้ตกปลาอัตโนมัติ** ไม่รองรับ Bedrock Edition

### แอปแยก

1. เข้าเซิร์ฟเวอร์ใน Minecraft ยืนในจุดปลอดภัยหันหน้าไปทางน้ำ ใส่เบ็ดที่มีความทนทานเหลือมากกว่า 5 และขนมปังในแถบลัด เว้นที่ในกระเป๋าแล้วออกจากเซิร์ฟเวอร์
2. แตกไฟล์ ZIP ทั้งหมดแล้วเปิดไฟล์ตามตารางด้านบน ปิดเกมได้ แต่ต้องเปิดคอมพิวเตอร์ไว้ เชื่อมต่ออินเทอร์เน็ต และไม่ให้เครื่องเข้าสู่โหมดสลีป
3. ใส่ที่อยู่เซิร์ฟเวอร์ในแผงควบคุมบนเบราว์เซอร์ เลือก **เข้าสู่ระบบและตกปลา** แล้วยืนยันบัญชีของคุณบนหน้าลงชื่อเข้าใช้ของ Microsoft หน้าลงชื่อเข้าใช้อาจแสดงชื่อ Nintendo Switch เนื่องจากแอปใช้ขั้นตอนการเข้าสู่ระบบของ `prismarine-auth` อย่าแชร์รหัส ลิงก์แผงควบคุม หรือโฟลเดอร์ `.stillwater`
4. แอปจะเหวี่ยงเบ็ด ดึงเบ็ด กินอาหาร และเปลี่ยนไปใช้เบ็ดสำรอง ตั้งจำนวนครั้งที่จะเชื่อมต่อใหม่และบันทึกทิศทางได้ การบันทึกจุดจะไม่ย้ายตัวละคร แอปยังตกปลาต่อเมื่อกระเป๋าเต็ม
5. ปิดแท็บแล้วแอปยังทำงานอยู่ เลือก **ตัดการเชื่อมต่อ** ก่อนเข้าเกมด้วยบัญชีเดิม หรือ **ปิดโปรแกรม** เพื่อออกทั้งหมด

### ม็อด Fabric ในเกม

ใช้ Minecraft Java 26.4, Java 25 ขึ้นไป, Fabric Loader 0.20.1 ขึ้นไป และ Fabric API 0.169.3 ขึ้นไปสำหรับ 26.4 ปิดเกม นำไฟล์ Stillwater หรือ `batch-grindstone` รุ่นเก่าออก ใส่ JAR ใหม่ในโฟลเดอร์ `mods` ของเกม เก็บ Fabric API ไว้แล้วเปิดเกมผ่าน Fabric

- คลิกขวาเพื่อเหวี่ยงเบ็ดและเริ่มตกปลา ดึงเบ็ดเองเพื่อหยุด กด `J` เพื่อสลับการตกปลาอัตโนมัติ หรือ `K` เพื่อสลับการกินอาหารอัตโนมัติ
- เปิดหีบเพื่อเก็บอุปกรณ์ที่มีมนตร์ จัดของที่ตกได้ หรือฝากของตามหมวดหมู่ ของเดิมในกระเป๋าที่ตรงหมวดอาจถูกฝากด้วย
- ตรวจรายการที่หินลับมีดก่อนยืนยัน คลิกกรอบสีทองเพื่อเอาของที่ต้องการเก็บออกจากรายการ **เมื่อยืนยันแล้ว มนตร์ที่ไม่ใช่คำสาปจะถูกลบถาวร** อยู่ใกล้ ๆ เพื่อรับค่าประสบการณ์

### การอัปเดต

หากปุ่มอัปเดตในรุ่น 0.4.1–0.4.3 เป็นสีเทา ให้กลับไปเลือก **ตัดการเชื่อมต่อ** หรือยกเลิกการเชื่อมต่อใหม่ แล้วเลือก **อัปเดต → อัปเดตทันที** การพักตกปลายังคงเชื่อมต่ออยู่ ไม่ต้องออกจากบัญชี

ตั้งแต่ 0.4.4 เลือก **ตัดการเชื่อมต่อและอัปเดต** ได้ขณะตกปลาหรือพัก โปรแกรมจะตรวจสอบไฟล์ก่อนตัดการเชื่อมต่อ และเก็บสถานะการเข้าสู่ระบบกับจุดตกปลาไว้ เมื่ออัปเดตเสร็จให้เชื่อมต่อเพื่อตกปลาอีกครั้ง หากปิดโปรแกรมหรือเซสชันหมดอายุต้องลงชื่อเข้าใช้ใหม่

รุ่น 0.4.0 เลือก **อัปเดต → แหล่งอัปเดต GitHub** กรอก `AnsonHui6040/Stillwater` แล้วเลือก **บันทึกและตรวจสอบ → อัปเดตทันที** รุ่น 0.3.0 เลือกไฟล์ `.swupdate` ในเมนูอัปเดตครั้งเดียว ติดตั้งครั้งแรกหรือใช้รุ่น 0.2.0 ให้ดาวน์โหลด ZIP แบบเต็ม อัปเดตม็อดแยกโดยเปลี่ยนไฟล์ JAR

---

非官方工具，與 Mojang 或 Microsoft 無關。 · Unofficial community tool, unaffiliated with Mojang or Microsoft. · เครื่องมือจากชุมชนที่ไม่เกี่ยวข้องกับ Mojang หรือ Microsoft
