package com.hsmourait.valid_attack;

import java.util.List;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ConfigTracker;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = ValidAttack.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    public static final ForgeConfigSpec.BooleanValue INTERCEPT_CLICK = BUILDER
            .comment("Cancel attack clicks when the attack strength bar is not full.")
            .translation("valid_attack.configuration.interceptClick")
            .define("interceptClick", true);

    public static final ForgeConfigSpec.BooleanValue AUTO_ATTACK_HOLD = BUILDER
            .comment("Auto-attack while holding down the attack key and the strength bar is full.")
            .translation("valid_attack.configuration.autoAttackHold")
            .define("autoAttackHold", true);

    public static final ForgeConfigSpec.BooleanValue REQUIRE_TARGET = BUILDER
            .comment("Only attack when there is a valid living entity target (used by aim assist or crosshair).")
            .translation("valid_attack.configuration.requireTarget")
            .define("requireTarget", false);

    public static final ForgeConfigSpec.BooleanValue AIM_ASSIST = BUILDER
            .comment("Scan a 120° cone in front of the player and attack the nearest entity. " +
                     "When enabled together with requireTarget, the check covers the entire cone " +
                     "instead of only the crosshair line.")
            .translation("valid_attack.configuration.aimAssist")
            .define("aimAssist", false);

    // Same defineList semantics as the 1.21.1 NeoForge build: Forge's defineList does not allow an
    // empty list, so an empty aimAssistBlacklist is corrected back to the default on load.
    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> AIM_ASSIST_BLACKLIST = BUILDER
            .comment("Entity IDs that aim assist will ignore (e.g. minecraft:villager). " +
                     "Use the entity's registry name, separated by spaces if multiple entries are needed.")
            .translation("valid_attack.configuration.aimAssistBlacklist")
            .defineList("aimAssistBlacklist", List.of("minecraft:villager", "minecraft:iron_golem"),
                    s -> s instanceof String);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    private static ModConfig clientConfig;

    @SubscribeEvent
    public static void onLoad(final ModConfigEvent.Loading configEvent) {
        ValidAttack.LOGGER.info("Config loaded: interceptClick={}, autoAttackHold={}, requireTarget={}, aimAssist={}",
                INTERCEPT_CLICK.get(), AUTO_ATTACK_HOLD.get(), REQUIRE_TARGET.get(), AIM_ASSIST.get());
    }

    @SubscribeEvent
    public static void onFileChange(final ModConfigEvent.Reloading configEvent) {
        ValidAttack.LOGGER.info("Config reloaded: interceptClick={}, autoAttackHold={}, requireTarget={}, aimAssist={}",
                INTERCEPT_CLICK.get(), AUTO_ATTACK_HOLD.get(), REQUIRE_TARGET.get(), AIM_ASSIST.get());
    }

    /** Writes the current spec values back to valid_attack-client.toml so they survive restarts. */
    public static void save() {
        if (clientConfig == null) {
            clientConfig = ConfigTracker.INSTANCE.configSets().get(ModConfig.Type.CLIENT).stream()
                    .filter(c -> c.getSpec() == SPEC)
                    .findFirst()
                    .orElse(null);
        }
        if (clientConfig != null) clientConfig.save();
    }

    public static void setInterceptClick(boolean value) {
        INTERCEPT_CLICK.set(value);
    }

    public static void setAutoAttackHold(boolean value) {
        AUTO_ATTACK_HOLD.set(value);
    }

    public static void setRequireTarget(boolean value) {
        REQUIRE_TARGET.set(value);
    }

    public static void setAimAssist(boolean value) {
        AIM_ASSIST.set(value);
    }

    public static void setAimAssistBlacklist(List<String> values) {
        AIM_ASSIST_BLACKLIST.set(List.copyOf(values));
    }
}
