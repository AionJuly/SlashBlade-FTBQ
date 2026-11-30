# SlashBlade FTB Quests Addon - Usage & Mechanics

> **Unofficial Addon.** This document is for modpack and quest authors.
> It provides native **Custom Task** support for SlashBlade within FTB Quests.

## 1. Requirements

* **Minecraft**: 1.21.1
* **NeoForge**: 21.1.0+
* **FTB Quests**: 2101.1.0+
* **SlashBlade: Resharped**: 2.2.1+
* **Environment**: Client & Server; Quest logic runs server-side.
* **File**: `SlashBladeFTBQ-1.1.0-neoforge-1.21.1.jar` (Drop into `mods` folder. No KubeJS required).

## 2. Quick Start: Creating a Task

In the FTB Quests edit mode:
1. Right-click a quest node, select Edit, and add a task.
2. Set the task type to **Custom** (If not available in the list, edit the SNBT directly).
3. **You must use the `recipe_focus` field** (Not the standard `item` field).
4. Wait for the automatic check interval, or press the task button to check manually.

### 2.1 Task Structure Example

Below is a minimal task structure. **Note: Some `blade_state` fields are omitted here for brevity.**
> 💡 **Best Practice**: Use the FTBQ item selector to pick a real blade and place it into `recipe_focus`. This ensures all NBT components are preserved. Do not hand-write a simplified version!

```snbt
tasks: [{
    id: "0123456789ABCDEF" // Task ID must be unique
    type: "custom"
    recipe_focus: {
        count: 1
        id: "slashblade:slashblade"
        components: {
            "slashblade:blade_state": {
                translationKey: "item.slashblade.fox_white"
            }
        }
    }
}]
```

> ⚠️ **Note**: Do NOT configure `match_components` (used for normal Item Tasks) on this Custom Task. Also, do NOT add `max_progress` (it defaults to 1).

## 3. Configuring the Target Blade

Depending on the blade you want to match, there are two methods:

**Method A: Dedicated Item ID (e.g., Wooden, White, Bamboo)**
```snbt
recipe_focus: {
    count: 1
    id: "slashblade:slashblade_wood"
}
```

**Method B: Shared ID + translationKey (Most named blades)**
```snbt
recipe_focus: {
    count: 1
    id: "slashblade:slashblade"
    components: {
        "slashblade:blade_state": {
            translationKey: "item.slashblade.fox_white"
        }
    }
}
```
*If the FTBQ item selector drops the components, simply add the `translationKey` directly in the SNBT.*

## 4. Matching Rules

The mod scans the player's main inventory (and offhand) based on the following rules:

1. **ID Must Match**: The item ID must perfectly match the ID in `recipe_focus`.
2. **Dedicated IDs**: For items like `slashblade:slashblade_wood`, only the item ID is compared. Kill count, proud soul, refine, and damage are ignored.
3. **Shared IDs**: For `slashblade:slashblade`, identity is resolved in this order:
   * `blade_state.translationKey` (if enabled)
   * `blade_state.texture`
   * `blade_state.model`
4. **Empty Identity**: If the target blade lacks a `translationKey`, the task will accept **any** blade with the same ID (useful for "Any SlashBlade" tasks).
5. **Scan Range**: Scans main inventory (36 slots) + offhand (1 slot). **Does NOT scan** Sophisticated Backpacks, Curios, maid inventories, chests, or other containers.

## 5. Configuration

Generated on first launch: `config/slashblade_ftbq-common.toml`

| Option | Default | Description |
| :--- | :--- | :--- |
| `check_interval` | `20` | Check interval in ticks (20 = 1 sec). Range 1~200. |
| `scan_offhand` | `true` | Whether to scan the offhand slot. |
| `consume_blade` | `false` | Whether to consume the matched blade upon task completion. |
| `match_translation_key` | `true` | Match by `translationKey`. Keep enabled normally. |
| `texture_fallback` | `true` | Fallback to texture/model if `translationKey` is empty. |
| `debug_logging` | `false` | Outputs matching logs for debugging. Keep disabled in normal play. |

## 6. Troubleshooting (FAQ)

**Q: The task progress doesn't increase at all.**
* Check if the task type is `type: "custom"`.
* Check if the target field is `recipe_focus`.
* Ensure the `id` in `recipe_focus` exactly matches the player's item.
* Is the blade in the player's main inventory or offhand? (Items in chests/backpacks won't count).

**Q: The task treats all blades as the same item.**
* Reason: The target is `slashblade:slashblade`, but the `translationKey` is empty.
* Solution: Add the exact `translationKey` to the target `recipe_focus`.

**Q: A used blade (with refines/kills) doesn't match.**
* This shouldn't happen under normal circumstances, as dynamic stats are ignored. If it does, check if the blade is broken or if the player's `translationKey` is empty.

**Q: The blade is not consumed in consume mode.**
* Ensure `consume_blade=true`, and the blade is in the inventory/offhand.
* If team progress is shared, the task might have been completed by another player, thus not consuming yours.

**Q: How to debug with `debug_logging` enabled?**
* Search for `SlashBladeFTBQ` in the logs. You will see lines like `[SlashBladeFTBQ] task=... focus=... key=... found=...`. Compare if `key` and `focus` match.
