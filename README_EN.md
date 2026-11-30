# SlashBlade FTB Quests Addon

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green.svg)](https://minecraft.net)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1.0%2B-orange.svg)](https://neoforged.net/)

> **⚠️ Unofficial Addon**  
> This project is not affiliated with or endorsed by the SlashBlade: Resharped team or Feed The Beast Ltd.

An FTB Quests addon for **SlashBlade: Resharped** on NeoForge 1.21.1. It provides native **Custom Task** support for SlashBlade, allowing modpack and quest authors to create quests for specific blades **without requiring KubeJS**.

*   **Mod ID**: `slashblade_ftbq`
*   **Version**: `v1.1.0`
*   **Environment**: Client & Server
*   **Dependencies**: FTB Quests `2101.1.0+`, SlashBlade `2.2.1+`

📖 **Documentation**: [English Usage Guide](USAGE_EN.md) | [中文使用说明](docs/使用说明.md)

---

## 💡 The Problem It Solves

Many named SlashBlades share the exact same item ID: `slashblade:slashblade`. The actual blade type is stored in the component: `slashblade:blade_state.translationKey`. 

FTB Quests' standard Item Task only compares item IDs, treating all these different blades as the same item. This addon hooks directly into FTB Quests' `CustomTaskEvent` to differentiate them using the server-side native `ServerPlayer.getInventory()` and `BladeStateAccess`, avoiding the inventory proxy issues often encountered with KubeJS.

## 🚀 Quick Start

1. Create a **Custom Task** in FTB Quests.
2. Put the target blade into the task's `recipe_focus` (using the item selector is highly recommended to preserve NBT components).
3. Install this mod on both server and client.
4. The task will automatically detect and match the target blade.

*Note: The task must use `type: "custom"` and `recipe_focus`. It is not a normal Item Task.*

### Matching Rules

*   **Dedicated IDs**: Blades like `slashblade:slashblade_wood`, `_white`, `_bamboo` are matched purely by their item ID.
*   **Shared ID**: For blades using `slashblade:slashblade`, they are matched by `translationKey`.
*   **Fallback**: If `translationKey` is empty, it falls back to texture/model matching.
*   **Ignored Stats**: Dynamic stats such as kill count, proud soul, refine, and durability are completely ignored.
*   **Scan Range**: Scans main inventory and offhand (configurable).

## ⚙️ Configuration

Generated on first launch: `config/slashblade_ftbq-common.toml`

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

## 🛠️ Building from Source

If you want to compile the mod yourself, you will need **JDK 21**.

```bash
# Clone the repository
git clone https://github.com/AionJuly/slashblade_ftbq.git
cd slashblade_ftbq

# Build using Gradle
./gradlew build
```
The compiled `.jar` file will be located in `build/libs/` (e.g., `SlashBladeFTBQ-1.1.0-neoforge-1.21.1.jar`).

## 📄 License and Credits

*   **This Addon**: [MIT License](LICENSE)
*   [SlashBlade: Resharped](https://github.com/0999312/SlashBlade_Resharped): **MIT License** (Copyright (c) 2024 M Mysterious Mountain Forging-shop Group)
*   [FTB Quests](https://www.curseforge.com/minecraft/mc-mods/ftb-quests): **All Rights Reserved** (Copyright Feed The Beast Ltd). Used only as a runtime dependency; no code or assets are bundled.

> **Note**: Do not bundle the SlashBlade or FTB Quests jars into this mod's release package.

## 🤝 Contributing & Issues

If you encounter any bugs, have feature requests, or want to contribute, please feel free to open an [Issue](https://github.com/你的用户名/slashblade_ftbq/issues) or submit a Pull Request!
