# 拔刀剑 FTB 任务附属 / SlashBlade FTB Quests Addon
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green.svg)](https://minecraft.net)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1.0%2B-orange.svg)](https://neoforged.net/)

# ⚠️ 非官方附属
本项目不是 SlashBlade: Resharped 或 FTB Quests 的官方项目，也未获得其官方背书。

为 FTB Quests 的 Custom Task 提供拔刀剑（SlashBlade）判定支持。专为整合包作者设计，不需要 KubeJS，也不依赖玩家库存的第三方包装。

Mod ID: slashblade_ftbq

版本: v1.1.0

环境: 服务端 / 客户端均可 (Server & Client)

依赖: FTB Quests 2101.1.0+, SlashBlade 2.2.1+

# 💡 解决的问题
拔刀剑的大量命名刀共用 slashblade:slashblade 这个物品 ID，真正的刀种数据存储在 slashblade:blade_state.translationKey 中。

FTBQ 的普通 Item Task 即使配置了 components，也极易把所有刀当成同一个物品处理。

本模组直接监听 FTBQ 的 CustomTaskEvent，使用服务端原生的 ServerPlayer.getInventory() 和 BladeStateAccess 进行判定，

有效避免了使用 KubeJS 库存代理时可能出现的各种问题。

# 🚀 使用方法
在 FTBQ 中创建一个 Custom Task；

将目标拔刀剑放入任务的 recipe_focus 槽位中；

安装本模组；

任务将自动获得检测逻辑。

匹配规则
独立物品 ID：如 slashblade:slashblade_wood、_white、_bamboo 等，按物品 ID 匹配；

共用物品 ID：对于共用 slashblade:slashblade 的刀，按 translationKey 匹配；

兜底方案：当 translationKey 为空时，可回退到贴图/模型进行匹配；

可选功能：支持扫描副手；支持在提交任务时消耗拔刀剑；

忽略属性：不比较杀敌数、耀魂、强化、耐久等动态状态。

注：本模组只处理 recipe_focus 中带有拔刀剑 blade_state 的 Custom Task，不会影响或覆盖其他自定义任务。

# ⚙️ 配置说明
首次启动游戏后，将生成配置文件：`config/slashblade_ftbq-common.toml`

主要选项如下：

```toml
[general]
check_interval = 20
scan_offhand = true
consume_blade = false

[matching]
match_translation_key = true
texture_fallback = true

[debug]
debug_logging = false
```



# 🛠️ 从源码构建
如果你是开发者，或者想自行编译，请按照以下步骤操作：

环境要求：JDK 21

```bash
#克隆仓库
git clone https://github.com/AionJuly/SlashBlade-FTBQ.git
cd SlashBlade-FTBQ

#使用 Gradle 构建
./gradlew build
```
编译完成后，你可以在 build/libs/ 目录下找到构建产物：
SlashBladeFTBQ-1.1.0-neoforge-1.21.1.jar

# 📄 许可证与致谢
本模组：MIT License

SlashBlade: Resharped：MIT License (Copyright (c) 2024 M Mysterious Mountain Forging-shop Group)

FTB Quests：All Rights Reserved (Copyright Feed The Beast Ltd)。本项目仅将其作为运行时依赖，不打包其代码或素材。

注意：发布时请不要将 SlashBlade 或 FTB Quests 的 jar 一起打包进本模组的发布包中!

# 🤝 贡献与反馈
欢迎提交 Issue 反馈 Bug 或提出功能建议。
如果你想贡献代码，请随时提交 Pull Request。
