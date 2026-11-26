package com.serverforge.mythicarsenal.mixin;

import net.minecraft.core.Holder;
import net.minecraft.server.commands.EnchantCommand;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Collection;

/**
 * Allows /enchant to combine conflicting enchantments (e.g., Mending + Infinity) on the server.
 */
@Mixin(EnchantCommand.class)
public abstract class EnchantCommandMixin {
    @Redirect(
            method = "enchant",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;isEnchantmentCompatible(Ljava/util/Collection;Lnet/minecraft/core/Holder;)Z"
            ),
            require = 0
    )
    private static boolean mythic_arsenal_commandAllowConflicts(Collection<Holder<Enchantment>> existing, Holder<Enchantment> candidate) {
        return !existing.contains(candidate);
    }
}
