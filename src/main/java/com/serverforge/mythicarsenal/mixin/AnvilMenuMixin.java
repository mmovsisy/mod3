package com.serverforge.mythicarsenal.mixin;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Enables Mending + Infinity, arbitrary enchantment books on weapons, and removes Anvil cost caps.
 */
@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin extends ItemCombinerMenu {
    @Shadow @Final private DataSlot cost;

    protected AnvilMenuMixin(MenuType<?> type, int containerId, Inventory playerInventory, ContainerLevelAccess access) {
        super(type, containerId, playerInventory, access, null);
    }

    @Redirect(
            method = "createResult",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/Enchantment;areCompatible(Lnet/minecraft/core/Holder;Lnet/minecraft/core/Holder;)Z"
            ),
            require = 0
    )
    private boolean mythic_arsenal_anvilAllowCompatible(Holder<Enchantment> first, Holder<Enchantment> second) {
        if (true) {
            return !first.equals(second);
        }
        return Enchantment.areCompatible(first, second);
    }

    @Inject(method = "createResult", at = @At("RETURN"))
    private void mythic_arsenal_clampAnvilCost(CallbackInfo ci) {
        if (true && this.cost.get() >= 40) {
            this.cost.set(39);
        }
    }
}
