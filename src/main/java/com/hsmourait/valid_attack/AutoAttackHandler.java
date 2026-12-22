package com.hsmourait.valid_attack;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public final class AutoAttackHandler {
    private static boolean wasKeyDown;

    private AutoAttackHandler() {}

    public static void register() {
        ClientPreAttackCallback.EVENT.register(AutoAttackHandler::onPreAttack);
        ClientTickEvents.START_CLIENT_TICK.register(AutoAttackHandler::onClientTick);
    }

    private static boolean onPreAttack(Minecraft client, LocalPlayer player, int clickCount) {
        boolean keyDown = client.options.keyAttack.isDown();
        boolean isHeld = keyDown && wasKeyDown;
        wasKeyDown = keyDown;
        if (player == null || !keyDown) return false;

        if (Config.autoAttackHold() && isHeld) {
            if (player.getAttackStrengthScale(0.0f) >= 1.0f) {
                performAttack(client, player);
                return true;
            }
            if (Config.interceptClick()) return true;
        }
        return Config.interceptClick() && player.getAttackStrengthScale(0.0f) < 1.0f;
    }

    private static void onClientTick(Minecraft client) {
        if (!client.options.keyAttack.isDown()) wasKeyDown = false;
    }

    private static void performAttack(Minecraft client, LocalPlayer player) {
        Entity target = null;
        if (Config.aimAssist()) {
            target = findTargetInCone(player);
        } else if (client.hitResult instanceof EntityHitResult entityHit) {
            target = entityHit.getEntity();
        }

        if (Config.requireTarget() && !(target instanceof LivingEntity)) return;
        if (target != null && client.gameMode != null) {
            player.resetAttackStrengthTicker();
            client.gameMode.attack(player, target);
            player.swing(InteractionHand.MAIN_HAND);
        }
    }

    private static LivingEntity findTargetInCone(LocalPlayer player) {
        if (player == null || player.level() == null) return null;
        double range = player.entityInteractionRange();
        Vec3 eyePos = player.getEyePosition(1.0f);
        Vec3 lookVec = player.getLookAngle().normalize();
        List<String> blacklist = Config.aimAssistBlacklist();
        AABB searchBox = player.getBoundingBox().inflate(range, range, range);
        Predicate<Entity> filter = entity -> entity instanceof LivingEntity living
                && living.isAlive()
                && living != player
                && !living.isRemoved()
                && (blacklist.isEmpty() || !blacklist.contains(
                    BuiltInRegistries.ENTITY_TYPE.getKey(living.getType()).toString()));

        List<LivingEntity> candidates = player.level().getEntitiesOfClass(LivingEntity.class, searchBox, filter);
        if (candidates.isEmpty()) return null;
        return candidates.stream()
                .filter(entity -> {
                    Vec3 toTarget = entity.position().subtract(eyePos).normalize();
                    return lookVec.dot(toTarget) >= 0.5;
                })
                .min(Comparator.comparingDouble(entity -> entity.distanceToSqr(player)))
                .orElse(null);
    }
}
