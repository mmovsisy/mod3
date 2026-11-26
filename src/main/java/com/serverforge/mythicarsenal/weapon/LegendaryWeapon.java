package com.serverforge.mythicarsenal.weapon;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;

import java.util.Map;

public record LegendaryWeapon(
        String id,
        String displayName,
        Item baseItem,
        WeaponRarity rarity,
        double attackDamage,
        double attackSpeed,
        int customModelData,
        String itemModelId,
        boolean glint,
        boolean unbreakable,
        Map<String, Integer> enchantments,
        String loreSummary,
        String passiveType,
        String passiveName,
        String passiveDescription,
        int passiveChancePercent,
        double passivePower,
        String activeType,
        String activeName,
        String activeDescription,
        int activeCooldownSeconds,
        double activePower,
        ParticleOptions particle,
        SoundEvent sound,
        String lootTableId,
        int lootWeightPercent
) {
}
