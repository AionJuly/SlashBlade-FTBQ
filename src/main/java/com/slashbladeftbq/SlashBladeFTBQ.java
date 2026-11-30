package com.shidewuyu.slashbladeftbq;

import dev.architectury.event.EventResult;
import dev.ftb.mods.ftbquests.events.CustomTaskEvent;
import dev.ftb.mods.ftbquests.quest.task.CustomTask;
import mods.flammpfeil.slashblade.capability.slashblade.BladeStateAccess;
import mods.flammpfeil.slashblade.capability.slashblade.ISlashBladeState;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

/**
 * Native FTB Quests support for SlashBlade custom tasks.
 *
 * The pack must define a Custom Task with a SlashBlade item as recipe_focus.
 * This mod then installs a server-side check that scans the real
 * ServerPlayer inventory and compares blade_state.translationKey (or the
 * item ID for dedicated _wood/_white/_bamboo variants).
 */
@Mod(SlashBladeFTBQ.MOD_ID)
public final class SlashBladeFTBQ {
    public static final String MOD_ID = "slashblade_ftbq";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public SlashBladeFTBQ(ModContainer container) {
        container.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, Config.SPEC);

        CustomTaskEvent.EVENT.register(event -> {
            hook(event.getTask());
            return EventResult.pass();
        });

        LOGGER.info("[SlashBladeFTBQ] native custom-task support registered");
    }

    private static void hook(CustomTask task) {
        ItemStack focus = task.getRecipeFocus();
        if (focus.isEmpty() || BladeStateAccess.of(focus).isEmpty()) {
            // Not a SlashBlade task; leave any other custom-task logic alone.
            return;
        }

        task.setEnableButton(true);
        task.setCheckTimer(Config.CHECK_INTERVAL.get());
        task.setCheck((data, player) -> check(task, data, player));
    }

    private static void check(CustomTask task, CustomTask.Data data, net.minecraft.server.level.ServerPlayer player) {
        if (data.getProgress() >= task.getMaxProgress()) {
            return;
        }

        ItemStack focus = task.getRecipeFocus();
        Optional<ISlashBladeState> focusState = BladeStateAccess.of(focus);
        if (focus.isEmpty() || focusState.isEmpty()) {
            return;
        }

        ResourceLocation focusId = BuiltInRegistries.ITEM.getKey(focus.getItem());
        String targetKey = identity(focus, focusState.get());
        long found = 0;

        Inventory inventory = player.getInventory();
        for (ItemStack stack : inventory.items) {
            if (matches(stack, focusId, targetKey)) {
                found += stack.getCount();
            }
        }

        if (Config.SCAN_OFFHAND.get()) {
            for (ItemStack stack : inventory.offhand) {
                if (matches(stack, focusId, targetKey)) {
                    found += stack.getCount();
                }
            }
        }

        if (found <= 0) {
            return;
        }

        if (Config.DEBUG_LOGGING.get()) {
            LOGGER.info("[SlashBladeFTBQ] task={} focus={} key={} found={}",
                    task.getId(), focusId, targetKey, found);
        }

        long needed = task.getMaxProgress() - data.getProgress();
        data.setProgress(Math.min(data.getProgress() + found, task.getMaxProgress()));

        if (Config.CONSUME_BLADE.get()) {
            consume(inventory, focusId, targetKey, needed);
        }
    }

    private static boolean matches(ItemStack stack, ResourceLocation focusId, String targetKey) {
        if (stack.isEmpty()) {
            return false;
        }

        ResourceLocation stackId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!focusId.equals(stackId)) {
            return false;
        }

        // Dedicated item IDs are sufficient by themselves.
        if (focusId.getPath().startsWith("slashblade_")) {
            return true;
        }

        String stackIdentity = BladeStateAccess.of(stack)
                .map(state -> identity(stack, state))
                .orElse("");

        if (!targetKey.isEmpty()) {
            return targetKey.equals(stackIdentity);
        }

        // Generic slashblade:slashblade with no identity matches any blade
        // of that item ID.
        return true;
    }

    private static String identity(ItemStack stack, ISlashBladeState state) {
        if (Config.MATCH_TRANSLATION_KEY.get()) {
            String key = state.getTranslationKey();
            if (key != null && !key.isEmpty()) {
                return key;
            }
        }

        if (Config.TEXTURE_FALLBACK.get()) {
            Optional<ResourceLocation> texture = state.getTexture();
            if (texture.isPresent()) {
                return texture.get().toString();
            }

            Optional<ResourceLocation> model = state.getModel();
            if (model.isPresent()) {
                return model.get().toString();
            }
        }

        return "";
    }

    private static void consume(Inventory inventory, ResourceLocation focusId, String targetKey, long needed) {
        long remaining = needed;

        for (ItemStack stack : inventory.items) {
            if (remaining <= 0) {
                break;
            }
            if (!matches(stack, focusId, targetKey)) {
                continue;
            }
            int take = (int) Math.min(remaining, stack.getCount());
            stack.shrink(take);
            remaining -= take;
        }

        if (remaining > 0 && Config.SCAN_OFFHAND.get()) {
            for (ItemStack stack : inventory.offhand) {
                if (remaining <= 0) {
                    break;
                }
                if (!matches(stack, focusId, targetKey)) {
                    continue;
                }
                int take = (int) Math.min(remaining, stack.getCount());
                stack.shrink(take);
                remaining -= take;
            }
        }

        inventory.setChanged();
    }
}
