package com.hsmourait.valid_attack.mixin;

import com.hsmourait.valid_attack.AutoAttackHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public final class MinecraftAttackMixin {
    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    private void validAttack$interceptAttack(CallbackInfoReturnable<Boolean> callback) {
        Minecraft client = (Minecraft) (Object) this;
        if (AutoAttackHandler.shouldCancelVanillaAttack(client)) {
            callback.setReturnValue(false);
        }
    }
}
