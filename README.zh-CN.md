# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 1.21–26.4.1

## 语言

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　**简体中文**  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介绍

**Stillwater 是 Minecraft Java 版的自动钓鱼模组。** 拿着钓鱼竿对准水面，单击右键。鱼上钩后会自动收竿并再次抛竿，无须按住鼠标或再按 J。

| GitHub · 最新正式版 | 下载 |
| --- | --- |
| **Universal JAR** · 游戏内钓鱼、整理和附魔 | [Forge 1.8.1](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.1/Stillwater-1.8.1-forge-universal.jar) (1.21.2 ✗) · [NeoForge 1.8.0](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.8.0/Stillwater-1.8.0-neoforge-universal.jar) · [Fabric 1.7.4](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.4/Stillwater-1.7.4-fabric-universal.jar) |
| **Desktop 0.5.0** · 独立钓鱼程序 | [Windows x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) · [macOS Apple silicon](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) · [Linux x64](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) |

`Pre-release` · **[Stillwater 1.9 Universal](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.9.0/Stillwater-1.9-universal.jar)** · Fabric / NeoForge / Forge · [CurseForge Beta](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting/files/10618602)

![钓鱼竿对准水面 → 单击右键 → 等待鱼上钩 → 自动收竿 → 自动抛竿](mod/docs/flows/zh_cn-fishing.png)

## 功能

| 默认按键 | 功能 |
| :--- | :--- |
| 鼠标右键 | 抛竿开始，手动收竿停止 |
| `J` | 切换自动钓鱼，开始时锁定视角 |
| `K` | 切换自动进食，每次钓鱼默认开启 |
| `Y` | 打开附魔规划 |

在“选项 → 控制 → 按键绑定”里找到 **Stillwater** 分组即可改键。界面跟随游戏语言切换。 [默认按键 · Stillwater](mod/docs/screenshots/zh_cn/controls.png)

钓鱼竿剩余耐久度要大于 5。备用竿放快捷栏，面包放快捷栏或副手。在静止的矿车或船里也能钓鱼。移动超过一格、下车或更换载具会停止。钩到生物后请收竿，再对准水面抛竿。

![自动钓鱼](mod/docs/screenshots/fishing.png)

### 整理渔获

| 打开箱子后点击右侧按钮 | 功能 |
| :--- | :--- |
| `整理全箱` | 合并相同物品，渔获优先，其他物品按种类排列，空格放最后。已命名物品也会移动。 |
| `存入渔获` → `鱼类` / `宝物` | 选择类别，将背包中的同类物品存入箱子 |
| `取出附魔工具` | 取出箱内的附魔工具、武器和钓鱼竿 |

清空砂轮和光标，点击金框可排除要保留的工具。

`预览批量祛魔` → `确认祛魔 N 件`  
**确认后会永久移除非诅咒附魔。留在附近收取经验。**

### 附魔规划

![开箱后关闭 → Y → 手动取书 / 确认自动取书 → 铁砧预览](mod/docs/flows/zh_cn-enchanting.png)

先停止钓鱼、离开载具并腾出背包空间。打开再关闭箱子。只列出同一维度 10 格内打开过的箱子，重新开箱可刷新。 [附近书本](mod/docs/screenshots/zh_cn/nearby.png)

*示例数字随物品而变。*

1. **`Y` → [选取附魔](mod/docs/screenshots/zh_cn/planner.png) → `应用推荐`**  
   选择装备，勾选附魔，用 − / + 调整等级，或使用推荐组合。
2. **[取书](mod/docs/screenshots/zh_cn/pickup.png) → `自动取书 × 5`**<br>
   查看坐标和槽位，按金框手动拿取，或再次点击带数量的按钮自动取书。移动或按 Esc 取消。
3. **[铁砧步骤](mod/docs/screenshots/zh_cn/anvil.png) → `Stillwater · 自动合成预览` → `确认合成 · 29 级`**  
   取书不消耗经验。打开空铁砧，检查材料、结果和等级后再确认。已完成的步骤无法撤销。

### 独立应用

想关闭游戏继续钓鱼，可以单独运行应用。电脑需要保持开机和联网。支持自动换竿、保存方向和断线重连。

## 下载

### Stillwater 1.9 Universal

`Pre-release` · **[Stillwater 1.9 Universal JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.9.0/Stillwater-1.9-universal.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.9.0/Stillwater-1.9-SHA256.txt) · [56 / 56 · Tests](mod/docs/TESTS-1.9.md)

三种加载器共用一个文件。关闭游戏，移除旧版 Stillwater 或 batch-grindstone，将 1.9 JAR 放入客户端的 `mods` 文件夹。启动时会自动识别加载器和游戏版本。只有 Fabric 需要安装对应的 Fabric API。Minecraft 1.21.2 请使用 Fabric 或 NeoForge。

- [Fabric Loader 0.20.1+](https://fabricmc.net/use/installer/) + [Fabric API](https://modrinth.com/mod/fabric-api/versions) · 19
- [NeoForge](https://neoforged.net/) · 19
- [Forge](https://files.minecraftforge.net/) · 18
- Minecraft 1.21–1.21.11 → Java 21 · Minecraft 26.1–26.4.1 → Java 25

### 独立应用 0.5.0

[SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-SHA256.txt)

| 系统 | 下载 | 启动文件 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.5.0/Stillwater-0.5.0-Linux-x64.zip) | `./Stillwater.sh` |

完整解压 ZIP 后运行启动文件。使用自己的 Microsoft 账号登录，不要分享登录码。用同一个角色进入游戏前，先在应用中断开连接。

## 更新

**[Stillwater 1.9 Universal](mod/docs/TESTS-1.9.md)** · Fabric + NeoForge + Forge · 1 JAR

**[Forge 1.8.1 Universal](mod/docs/TESTS-1.8.1.md)** · Minecraft Java 1.21 · 1.21.1 · 1.21.3–1.21.11 · 26.1–26.4.1

**[NeoForge 1.8.0 Universal](mod/docs/TESTS-1.8.0.md)** · Minecraft Java 1.21–26.4.1

**[Fabric 1.7.4 Universal](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.4)**　将鼠标悬停在附魔名或缺书提示上查看获取方法。“整理全箱”会整理所有物品，包括已命名物品，空格集中在最后。

**[Mod 1.7.3](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.3)**　附魔规划简化为三步。自动取书可从缝隙开箱，每步最多上下一格。

**[App 0.5.0](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.5.0)**　启动时自动检查更新。在线时选择“断开连接并更新”可保留登录状态和钓点。完全退出或授权过期后需要重新登录。

## 索引

[语言](#语言) · [介绍](#介绍) · [功能](#功能) · [下载](#下载) · [更新](#更新)

[自动钓鱼](mod/docs/flows/zh_cn-fishing.png) · [附魔规划](mod/docs/flows/zh_cn-enchanting.png) · [游戏图解](mod/docs/GALLERY.md) · [历史版本](https://github.com/AnsonHui6040/Stillwater/releases)

[源代码](mod/) · [构建指南](mod/README.md) · [文件结构](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 许可适用于模组原创代码、资源和文档。独立应用沿用原有条款。仅在单人世界或允许自动化的服务器上使用。非 Mojang 或 Microsoft 官方产品。
