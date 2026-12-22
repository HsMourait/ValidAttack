package com.hsmourait.valid_attack;

import net.fabricmc.api.ClientModInitializer;

public final class ValidAttackClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.load();
        AutoAttackHandler.register();
    }
}
