package com.shidewuyu.slashbladeftbq;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.IntValue CHECK_INTERVAL;
    public static final ModConfigSpec.BooleanValue SCAN_OFFHAND;
    public static final ModConfigSpec.BooleanValue CONSUME_BLADE;
    public static final ModConfigSpec.BooleanValue MATCH_TRANSLATION_KEY;
    public static final ModConfigSpec.BooleanValue TEXTURE_FALLBACK;
    public static final ModConfigSpec.BooleanValue DEBUG_LOGGING;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.push("general");
        CHECK_INTERVAL = builder
                .comment("How often custom tasks scan the player inventory, in ticks.")
                .defineInRange("check_interval", 20, 1, 200);
        SCAN_OFFHAND = builder
                .comment("Also scan the offhand slot.")
                .define("scan_offhand", true);
        CONSUME_BLADE = builder
                .comment("Consume one matching blade when a task completes.")
                .define("consume_blade", false);
        builder.pop();

        builder.push("matching");
        MATCH_TRANSLATION_KEY = builder
                .comment("Match shared slashblade:slashblade tasks by blade_state.translationKey.")
                .define("match_translation_key", true);
        TEXTURE_FALLBACK = builder
                .comment("When translationKey is empty, fall back to the blade texture/model.")
                .define("texture_fallback", true);
        builder.pop();

        builder.push("debug");
        DEBUG_LOGGING = builder
                .comment("Log matched task IDs and blade keys.")
                .define("debug_logging", false);
        builder.pop();

        SPEC = builder.build();
    }

    private Config() {
    }
}
