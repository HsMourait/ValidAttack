package com.hsmourait.valid_attack;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = ValidAttack.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ValidAttackClient {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ValidAttack.LOGGER.info("HELLO FROM CLIENT SETUP");
        ValidAttack.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
