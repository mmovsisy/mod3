package com.serverforge.mythicarsenal.weapon;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.Optional;

public final class WeaponAbilityHandler {
    private WeaponAbilityHandler() {}

    public static void register() {
        // Passive On-Hit Triggers (Server-Side Only)
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)) {
                return InteractionResult.PASS;
            }
            if (!(entity instanceof LivingEntity target)) {
                return InteractionResult.PASS;
            }

            ItemStack stack = player.getItemInHand(hand);
            Optional<LegendaryWeapon> maybeWeapon = WeaponRegistry.fromStack(stack);
            if (maybeWeapon.isEmpty()) {
                return InteractionResult.PASS;
            }

            LegendaryWeapon weapon = maybeWeapon.get();
            if (serverLevel.getRandom().nextInt(100) < weapon.passiveChancePercent()) {
                triggerPassive(serverLevel, (ServerPlayer) player, target, weapon);
            }
            return InteractionResult.PASS;
        });

        // Active Right-Click Abilities (Server-Side Only)
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (level.isClientSide() || !(level instanceof ServerLevel serverLevel)) {
                return InteractionResult.PASS;
            }

            Optional<LegendaryWeapon> maybeWeapon = WeaponRegistry.fromStack(stack);
            if (maybeWeapon.isEmpty()) {
                return InteractionResult.PASS;
            }

            LegendaryWeapon weapon = maybeWeapon.get();
            if (player.getCooldowns().isOnCooldown(stack)) {
                return InteractionResult.PASS;
            }

            triggerActive(serverLevel, (ServerPlayer) player, weapon);
            player.getCooldowns().addCooldown(stack, weapon.activeCooldownSeconds() * 20);
            return InteractionResult.SUCCESS;
        });
    }

    private static void triggerPassive(
            ServerLevel level,
            ServerPlayer attacker,
            LivingEntity target,
            LegendaryWeapon weapon
    ) {
        float power = (float) weapon.passivePower();
        level.sendParticles(weapon.particle(),
                target.getX(), target.getY(0.5), target.getZ(),
                18, 0.35, 0.4, 0.35, 0.08);

        switch (weapon.passiveType()) {
            case "lightning_crit" -> {
                EntityType<?> lightningType = BuiltInRegistries.ENTITY_TYPE.getValue(
                        Identifier.withDefaultNamespace("lightning_bolt"));
                if (lightningType != null
                        && lightningType.create(level, EntitySpawnReason.TRIGGERED) instanceof LightningBolt bolt) {
                    bolt.snapTo(target.getX(), target.getY(), target.getZ());
                    bolt.setVisualOnly(true);
                    level.addFreshEntity(bolt);
                }
                target.hurtServer(level, level.damageSources().lightningBolt(), power);
            }
            case "lifesteal" -> {
                attacker.heal(power);
                if (weapon.sound() != null) {
                    level.playSound(null, attacker.blockPosition(), weapon.sound(), SoundSource.PLAYERS, 0.6f, 1.3f);
                }
            }
            case "hydro_pull" -> {
                Vec3 pull = attacker.position().subtract(target.position()).normalize().scale(0.75);
                target.push(pull.x, 0.25, pull.z);
                target.hurtMarked = true;
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
            }
            case "armor_shred" -> {
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 1));
                target.hurtServer(level, level.damageSources().playerAttack(attacker), power);
            }
            case "solar_ignite" -> {
                target.igniteForSeconds(5.0f);
                target.hurtServer(level, level.damageSources().onFire(), power * 0.5f);
            }
            case "void_pierce" -> {
                target.hurtServer(level, level.damageSources().magic(), power);
            }
            case "frost_nova" -> {
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 80, 2));
                target.setTicksFrozen(140);
            }
            default -> {
                target.hurtServer(level, level.damageSources().playerAttack(attacker), power);
            }
        }
    }

    private static void triggerActive(
            ServerLevel level,
            ServerPlayer player,
            LegendaryWeapon weapon
    ) {
        float power = (float) weapon.activePower();
        if (weapon.sound() != null) {
            level.playSound(null, player.blockPosition(), weapon.sound(), SoundSource.PLAYERS, 1.0f, 1.0f);
        }
        level.sendParticles(weapon.particle(),
                player.getX(), player.getY(0.5), player.getZ(),
                40, 1.5, 0.6, 1.5, 0.12);

        Vec3 look = player.getLookAngle();
        AABB aoeBox = player.getBoundingBox().inflate(6.0);
        List<LivingEntity> nearby = level.getEntitiesOfClass(
                LivingEntity.class, aoeBox, entity -> entity != player && entity.isAlive());

        switch (weapon.activeType()) {
            case "thunder_leap", "riptide_surge" -> {
                player.push(look.x * 1.45, 0.55, look.z * 1.45);
                player.hurtMarked = true;
                for (LivingEntity target : nearby) {
                    target.hurtServer(level, level.damageSources().playerAttack(player), power);
                }
            }
            case "shadow_step" -> {
                Vec3 dest = player.position().add(look.normalize().scale(7.0));
                player.teleportTo(dest.x, dest.y + 0.25, dest.z);
            }
            case "seismic_slam" -> {
                for (LivingEntity target : nearby) {
                    target.push(0, 0.85, 0);
                    target.hurtMarked = true;
                    target.hurtServer(level, level.damageSources().playerAttack(player), power);
                }
            }
            default -> {
                for (LivingEntity target : nearby) {
                    target.hurtServer(level, level.damageSources().magic(), power);
                    if ("solar_flare".equals(weapon.activeType())) {
                        target.igniteForSeconds(5.0f);
                    } else if ("blood_nova".equals(weapon.activeType())) {
                        target.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1));
                        player.heal(2.0f);
                    }
                }
            }
        }

        player.sendOverlayMessage(
                Component.literal("[" + weapon.activeName() + "] activated!")
                        .withStyle(weapon.rarity().getFormatting()));
    }
}
