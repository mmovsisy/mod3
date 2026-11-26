package com.serverforge.mythicarsenal.loot;

import com.serverforge.mythicarsenal.weapon.LegendaryWeapon;
import com.serverforge.mythicarsenal.weapon.WeaponRegistry;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetComponentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public final class LootInjectionHandler {
    private LootInjectionHandler() {}

    public static void register() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (!source.isBuiltin()) return;
            String tableId = key.identifier().toString();
            for (LegendaryWeapon weapon : WeaponRegistry.all()) {
                if (weapon.lootTableId().equals(tableId)) {
                    ItemStack template = WeaponRegistry.createStack(weapon, registries);
                    var poolEntry = LootItem.lootTableItem(weapon.baseItem())
                            .apply(SetComponentsFunction.setComponent(
                                    DataComponents.CUSTOM_DATA,
                                    template.get(DataComponents.CUSTOM_DATA)))
                            .apply(SetComponentsFunction.setComponent(
                                    DataComponents.CUSTOM_NAME,
                                    template.get(DataComponents.CUSTOM_NAME)));
                    if (template.has(DataComponents.ITEM_MODEL)) {
                        poolEntry.apply(SetComponentsFunction.setComponent(
                                DataComponents.ITEM_MODEL,
                                template.get(DataComponents.ITEM_MODEL)));
                    }
                    LootPool.Builder pool = LootPool.lootPool()
                            .setRolls(ConstantValue.exactly(1.0f))
                            .when(LootItemRandomChanceCondition.randomChance(weapon.lootWeightPercent() / 100.0f))
                            .add(poolEntry);
                    tableBuilder.withPool(pool);
                }
            }
        });
    }
}
