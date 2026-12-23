# File guide · 檔案索引

| Source | Responsibility |
|---|---|
| [Batch.java](../Batch.java) | Grindstone queue. Copy the exact preview stacks so a changed slot cannot be silently disenchanted. |
| [BatchAnvil.java](../BatchAnvil.java) | Execute one displayed merge tree. Wait for synchronized costs and inventory receipts between clicks. |
| [BatchAnvilPanel.java](../BatchAnvilPanel.java) | Own the preview, confirmation and tick callbacks for one open anvil. |
| [BatchClient.java](../BatchClient.java) | Fabric client entry point. Attach per-screen controls and keep the grindstone preview tied to its menu. |
| [BatchCostMixin.java](../BatchCostMixin.java) | Record only received anvil cost updates. A new revision distinguishes equal prices on consecutive steps. |
| [BatchCostSync.java](../BatchCostSync.java) | Read-only bridge from the menu mixin to the anvil executor. |
| [BatchFetch.java](../BatchFetch.java) | Travel to each recorded source and verify the slot again before taking a book. |
| [BatchFishing.java](../BatchFishing.java) | Own rod and food actions for the current player, including seat checks and manual overrides. |
| [BatchFishingPlan.java](../BatchFishingPlan.java) | Choose wait, cast, reel or stop from tick observations independently of game input. |
| [BatchHookAccessor.java](../BatchHookAccessor.java) | Read the vanilla bite flag without guessing from nearby sound events. |
| [BatchKeys.java](../BatchKeys.java) | Register J, K and Y in a single named group, preserving the saved key identifiers. |
| [BatchLibrary.java](../BatchLibrary.java) | Associate opened containers with world positions and cache copied stacks for the current world. |
| [BatchPlan.java](../BatchPlan.java) | Build a merge tree and cost estimate from selected goals and available item stacks. |
| [BatchPlannerScreen.java](../BatchPlannerScreen.java) | Render the three planner stages. Keep selected goals distinct from the snapshot used to plan a run. |
| [BatchRodUseMixin.java](../BatchRodUseMixin.java) | Wrap manual rod use after block interaction handling so opening a chest cannot toggle fishing. |
| [BatchRoute.java](../BatchRoute.java) | Find a bounded walkable route and a visible interaction point for the target container. |
| [BatchStorage.java](../BatchStorage.java) | Recheck a menu between inventory moves, tolerating hopper refills during tool collection. |
| [BatchStoragePanel.java](../BatchStoragePanel.java) | Attach take, store and sort controls to supported screens and advance one storage job at a time. |
| [BatchText.java](../BatchText.java) | Resolve Minecraft translations at display time, including the current planner binding in hints. |
| [BatchWalkMixin.java](../BatchWalkMixin.java) | Apply fetch movement through vanilla keyboard input only while an active job requests it. |
| [BatchXPlusMixin.java](../BatchXPlusMixin.java) | Avoid competing rod actions while Stillwater owns the rod. XPlus remains optional. |
| [test/Smoke.java](../test/Smoke.java) | Run the assertion suite with Minecraft registries and exercise grindstone and inventory operations. |
| [test/AnvilSmoke.java](../test/AnvilSmoke.java) | Check merge execution, server prices and failure handling. |
| [test/FetchSmoke.java](../test/FetchSmoke.java) | Exercise book collection, path selection and interrupted fetches. |
| [test/FishingSmoke.java](../test/FishingSmoke.java) | Exercise fishing decisions and recovery timing. |
| [test/LanguageSmoke.java](../test/LanguageSmoke.java) | Load all bundled translations, check binding hints and exercise fallback to English. |
| [test/LibrarySmoke.java](../test/LibrarySmoke.java) | Check cached book sources, enchantment goals and merge plans. |
| [test/PlannerScreenSmoke.java](../test/PlannerScreenSmoke.java) | Check the planner screen and action buttons using test fixtures. |

| Resource | How it fits |
|---|---|
| [fabric.mod.json](../fabric.mod.json) | Loader entry point, stable mod ID, client environment, game and API requirements, version, license, source and icon |
| [batch-grindstone.mixins.json](../batch-grindstone.mixins.json) | The five client hooks in hk.anson.grind.mixin. Required injections fail at startup if a Minecraft signature changes. XPlus hooks opt out if absent. |
| [icon.png](../assets/batch_grindstone/icon.png) | Square project icon embedded in the JAR |
| [lang/](../assets/batch_grindstone/lang/) | One UTF-8 JSON file per Minecraft locale. See the locale table in the build guide. |
| [build.py](../build.py) | Validates resources, resolves local libraries and pinned tools, compiles isolated outputs, packages the client and runs tests |
| [build.sh](../build.sh) | POSIX wrapper that forwards arguments to Python |
| [.gitignore](../.gitignore) | Keeps build outputs and downloaded tools out of the source tree |
| [README.md](../README.md) | Requirements, build commands, translation process and troubleshooting |
| [AGENTS.md](../AGENTS.md) | Handoff for automated coding assistants and maintainers |
| [LICENSE](../LICENSE) | MIT notice bundled with the Mod |
| [GALLERY.md](GALLERY.md) and [screenshots/](screenshots/) | Staged in-game examples and player instructions. Excluded from the runtime JAR. |

## 執行流程與修改邊界

1. Fabric 按 fabric.mod.json 載入 BatchClient。檔案放在同一層方便直接編譯，實際套件由 Java 的 package 宣告決定。五個注入類別屬於 hk.anson.grind.mixin。不要將普通支援類別移到這個套件。
2. BatchKeys 建立一次分類。BatchFishing 註冊 J 和 K，BatchLibrary 註冊 Y。Minecraft 按 category 和 order 排序。顯示提示時 BatchText 取得當時綁定的按鍵名稱及現行語言。若修改鍵名 ID，舊的 options.txt 會失去對應。
3. 玩家右鍵用竿由 BatchRodUseMixin 轉交 BatchFishing，魚鉤的 biting 欄位經 BatchHookAccessor 讀取。BatchFishingPlan 區分等候上鈎、等待伺服器回應和重拋。進食、座位、視角和手動中止由 BatchFishing 處理。BatchXPlusMixin 只在接管釣竿時抑制重複動作。
4. 箱子關閉時 BatchLibrary 複製內容，切換世界時清除記錄。BatchPlannerScreen 讀取附近記錄及背包，將目標交給 BatchPlan。合成樹的葉節點代表具體物品。相同附魔的兩本書不可當作同一本重用。預覽只估算用料和等級。
5. 明確確認取書後，BatchFetch 依序處理 TRAVEL、OPENING、TAKING、CLOSING。BatchRoute 檢查每步最多一格嘅高低差、起跳空間、落腳位及箱面多點視線，BatchWalkMixin 送出移動輸入。玩家介入、箱子改變、逾時或游標帶有物品就停止。取書結束後玩家自行打開鐵砧。
6. BatchAnvilPanel 再次要求預覽和確認。BatchAnvil 從 LEFT、RIGHT 進入 PRICE，依 BatchCostSync 的伺服器更新序號辨別新報價，最後等 RECEIPT。價格或物品不同時中止。已完成的步驟會消耗物品及等級，不能回滾。不要自動重送逾時的點擊。
7. 箱子操作由 BatchStoragePanel 驅動 BatchStorage。只在取工具時容許安全的漏斗補貨。背包或來源被替換時要重新核對。砂輪則由 BatchClient 的 Panel 管理 Batch 的預覽清單，保留玩家剔除的物品。經驗由遊戲發放。
