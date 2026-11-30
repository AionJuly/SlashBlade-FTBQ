## Title 
SlashBlade FTB Quests Addon

## Summary 
An unofficial FTB Quests addon for SlashBlade: Resharped. It lets Custom Tasks distinguish blades that share the same item ID by matching their server-side blade_state translation key.

## Description 

**Unofficial addon — not affiliated with or endorsed by the SlashBlade: Resharped team or Feed The Beast Ltd.**

An FTB Quests addon for **SlashBlade: Resharped** on NeoForge 1.21.1.

Many SlashBlade blades share the same item ID, `slashblade:slashblade`. FTB Quests normally treats them as the same item. This addon gives **Custom Tasks** a native, server-side way to tell them apart.

### Features
- Native FTB Quests Custom Task support.
- Distinguishes blades that share `slashblade:slashblade` by `blade_state.translationKey`.
- Supports dedicated item IDs such as `slashblade:slashblade_wood`, `_white`, `_bamboo`, and `_silverbamboo`.
- Ignores kill count, proud soul, refine, damage, enchantments, broken/sealed state, and runtime data.
- Scans the main inventory and, optionally, the offhand.
- Optional item consumption when a task completes.
- No KubeJS or FTB XMod Compat required.

### How to use
1. Install the addon on the server and client.
2. Create a **Custom Task** in FTB Quests.
3. Put the target blade into the task's `recipe_focus` (using the item selector is highly recommended to preserve complete NBT components).
4. Wait for the check interval, or press the task button to check immediately.

*Note: The task must use `type: "custom"` and `recipe_focus`. It is not a normal Item Task.*

### Matching rules
- The item ID must match `recipe_focus`.
- Dedicated `slashblade_*` IDs match by item ID.
- Shared `slashblade:slashblade` tasks match by `blade_state.translationKey`, then texture/model fallback.
- Mutable stats (kill count, refine, etc.) are ignored.
- Offhand scanning can be enabled or disabled in the config.

### Configuration
The first launch creates `config/slashblade_ftbq-common.toml`:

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

### Limitations
- Scans only the main inventory and offhand.
- Does not scan backpacks, Curios, maid inventories, containers, or item frames.
- Does not add items, recipes, or quests.
- Does not compare mutable blade stats.

### Requirements
- Minecraft 1.21.1
- NeoForge 21.1.0+
- FTB Quests 2101.1.0+
- SlashBlade: Resharped 2.2.1+

### License and credits
- This addon: MIT License.
- SlashBlade: Resharped: MIT License, Copyright (c) 2024 M Mysterious Mountain Forging-shop Group.
- FTB Quests: All Rights Reserved, Copyright Feed The Beast Ltd.
- This addon does not bundle the SlashBlade or FTB Quests jars, source code, models, textures, or other assets.
