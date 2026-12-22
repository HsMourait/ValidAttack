package com.hsmourait.valid_attack;

import org.slf4j.Logger;

import com.hsmourait.valid_attack.client.ValidAttackConfigScreen;
import com.mojang.logging.LogUtils;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;


// Forge 1.20.1's @Mod has no dist parameter, so client-only work is guarded with FMLEnvironment.dist.
@Mod(ValidAttack.MODID)
public class ValidAttack {
    public static final String MODID = "valid_attack";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ValidAttack() {
        // Register our mod's ModConfigSpec so that FML creates and loads valid_attack-client.toml for us.
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, Config.SPEC);

        // Guarded by an explicit dist check so the client-only Screen class is never loaded on a dedicated server.
        if (FMLEnvironment.dist == Dist.CLIENT) {
            Client.init();
        }
    }

    public static class Client {
        public static void init() {
            // Forge 1.20.1 has no built-in config UI, so register our own screen for ESC -> Mods -> ValidAttack -> Config.
            ModLoadingContext.get().registerExtensionPoint(
                    ConfigScreenHandler.ConfigScreenFactory.class,
                    () -> new ConfigScreenHandler.ConfigScreenFactory(
                            (modsScreen) -> new ValidAttackConfigScreen(modsScreen)));
            LOGGER.info("[ValidAttack] client init complete");
        }
    }
}
