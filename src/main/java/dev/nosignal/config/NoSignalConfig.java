package dev.nosignal.config;

import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class NoSignalConfig {
    private static final ModConfigSpec.Builder B = new ModConfigSpec.Builder();
    public static final ModConfigSpec.BooleanValue ENABLED, TV_ENABLED, BACKROOMS_ECHO, ALLOW_CREATIVE, ALLOW_SPECTATOR;
    public static final ModConfigSpec.IntValue INTERVAL, PLAYER_COOLDOWN, TV_WEIGHT, SOUND_WEIGHT, FAKE_CHAT_WEIGHT, WATCHER_WEIGHT, TV_LIFETIME;
    public static final ModConfigSpec.ConfigValue<String> BROKEN_ENTITY_IDS;
    public static final ModConfigSpec SPEC;
    static {
        B.push("general");
        ENABLED=B.define("enabled",true);
        INTERVAL=B.defineInRange("event_interval_ticks",6000,200,72000);
        PLAYER_COOLDOWN=B.defineInRange("per_player_cooldown_ticks",12000,200,240000);
        ALLOW_CREATIVE=B.define("allow_creative",false);
        ALLOW_SPECTATOR=B.define("allow_spectator",false);
        B.pop();
        B.push("events");
        TV_ENABLED=B.define("signal_tv.enabled",true);
        TV_WEIGHT=B.defineInRange("signal_tv.weight",4,0,100);
        TV_LIFETIME=B.defineInRange("signal_tv.lifetime_ticks",2400,200,12000);
        BACKROOMS_ECHO=B.define("backrooms_echo.enabled",true);
        SOUND_WEIGHT=B.defineInRange("distant_sound.weight",5,0,100);
        FAKE_CHAT_WEIGHT=B.defineInRange("fake_chat.weight",2,0,100);
        WATCHER_WEIGHT=B.defineInRange("distant_watcher.weight",3,0,100);
        B.pop();
        B.push("integration");
        BROKEN_ENTITY_IDS=B.define("approach_entity_ids","thebrokenscript:circuit,thebrokenscript:REPLACE_WITH_SECOND_ENTITY");
        B.pop();
        SPEC=B.build();
    }
    private NoSignalConfig() {}
    public static void register(ModContainer c) { c.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON,SPEC); }
}
