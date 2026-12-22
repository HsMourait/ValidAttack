package com.hsmourait.valid_attack;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(ValidAttack.MODID)
public class ValidAttack {
    public static final String MODID = "valid_attack";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ValidAttack() {
        // Register our mod's ForgeConfigSpec so that FML can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC);

        // 1.19.2's @Mod has no dist parameter, so the client-only entry points are guarded
        // explicitly to keep client classes off the dedicated server.
        if (FMLEnvironment.dist == Dist.CLIENT) {
            Client.init();
        }
    }

    public static class Client {
        public static void init() {
            // Registers the custom config screen so Mods -> ValidAttack -> Config opens it.
            ModLoadingContext.get().registerExtensionPoint(
                    ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory(ValidAttackConfigScreen::new));
        }
    }
}
