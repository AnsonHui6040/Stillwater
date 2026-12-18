# <img src="assets/stillwater.png" alt="" width="48" height="48" /> Stillwater · Minecraft Java 26.4

## 语言

[繁體中文（香港）](README.md)　·　[繁體中文（台灣）](README.zh-TW.md)　·　**简体中文**  
[English](README.en.md)　·　[日本語](README.ja.md)　·　[한국어](README.ko.md)  
[ภาษาไทย](README.th.md)　·　[Español](README.es.md)　·　[Português (Brasil)](README.pt-BR.md)

## 介绍

**Stillwater** 是一款 Minecraft Java 版 Fabric 客户端模组。选好装备和附魔等级，就能查看书在哪个箱子里、合成顺序以及需要多少级经验。拿着钓鱼竿对准水面右击即可自动钓鱼。

![附魔规划](mod/docs/screenshots/zh_cn/planner.png)

*简体中文游戏画面。钻石镐选了四项附魔，两本效率 IV 可以合成效率 V。星号表示推荐项。*

## 功能

在“选项 → 控制 → 按键绑定”里找到 **Stillwater** 分组即可改键。界面跟随游戏语言切换。

| 默认按键 | 功能 |
| :--- | :--- |
| `J` | 自动钓鱼并锁定视角 |
| `K` | 自动进食 |
| `Y` | 附魔规划 |

[默认按键 · Stillwater](mod/docs/screenshots/zh_cn/controls.png)

### 钓鱼、收纳与砂轮

右击抛竿开始，手动收竿停止。坐在静止的矿车或船上也能钓鱼。下车、更换载具或离开起点超过一格会停止钓鱼。

开箱后可以一键拿取附魔工具、整理渔获或分类存入。存入前先检查背包里的同类物品。砂轮预览时点击金框可排除工具，**确认后会永久移除非诅咒附魔**。

### 附魔规划

1. **[附近书本](mod/docs/screenshots/zh_cn/nearby.png)**　开关一次箱子、木桶或潜影盒，再按 **Y** 查看同一维度内 10 格范围的记录。重新开箱可刷新内容，退出世界或切换维度会清除记录。
2. **[取书步骤](mod/docs/screenshots/zh_cn/pickup.png)**　选择装备和目标等级，点击“自动取书”查看坐标和槽位。可以手动取书，也可以再次确认让角色沿平路取书。移动或按 Esc 可取消。
3. **[铁砧步骤](mod/docs/screenshots/zh_cn/anvil.png)**　检查每一步的材料和等级消耗。取书不消耗经验，需要另外打开空铁砧预览并确认合成。已完成的步骤无法撤销。

### 独立应用

想关闭游戏继续钓鱼，可以单独运行应用。电脑需要保持开机和联网。支持自动换竿、保存方向和断线重连。

## 下载

### Fabric Mod 1.7.1

**[Stillwater 1.7.1 · JAR](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-fabric-26.4.jar)** · [SHA-256](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-SHA256.txt) · [源码 ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/mod-v1.7.1/Stillwater-1.7.1-source.zip) · [CurseForge](https://www.curseforge.com/minecraft/mc-mods/stillwater-fishing-enchanting)

Minecraft Java **26.4** · Java **25+** · Fabric Loader **0.20.1+** · Fabric API **0.169.3+** (26.4)

关闭游戏，移除游戏实例 `mods` 文件夹中的旧版 Stillwater 或 batch-grindstone JAR，放入新版并保留 Fabric API。通过 Fabric 启动游戏。

### 独立应用 0.4.6

| 系统 | 下载 | 启动文件 |
| :--- | :--- | :--- |
| Windows x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Windows-x64.zip) | `Stillwater.exe` |
| macOS · Apple silicon | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-macOS-arm64.zip) | `Stillwater.command` |
| Linux x64 | [ZIP](https://github.com/AnsonHui6040/Stillwater/releases/download/v0.4.6/Stillwater-0.4.6-Linux-x64.zip) | `./Stillwater.sh` |

完整解压 ZIP 后运行启动文件。使用自己的 Microsoft 账号登录，不要分享登录码。用同一个角色进入游戏前，先在应用中断开连接。

## 更新

**[Mod 1.7.1](https://github.com/AnsonHui6040/Stillwater/releases/tag/mod-v1.7.1)**　新增独立按键分组，保留自定义按键。九种语言的提示都会显示当前设置的规划键。请手动替换 JAR 更新模组。

**[App 0.4.6](https://github.com/AnsonHui6040/Stillwater/releases/tag/v0.4.6)**　启动时自动检查更新。在线时选择“断开连接并更新”可保留登录状态和钓点。完全退出或授权过期后需要重新登录。

## 索引

[语言](#语言) · [介绍](#介绍) · [功能](#功能) · [下载](#下载) · [更新](#更新)

[七张游戏图解](mod/docs/GALLERY.md) · [历史版本](https://github.com/AnsonHui6040/Stillwater/releases)

[源代码](mod/) · [构建指南](mod/README.md) · [文件结构](mod/docs/FILES.md) · [AGENTS.md](mod/AGENTS.md) · [MIT](mod/LICENSE)

---

MIT 许可适用于模组原创代码、资源和文档。独立应用沿用原有条款。仅在单人世界或允许自动化的服务器上使用。非 Mojang 或 Microsoft 官方产品。
