package com.serverforge.mythicarsenal.mixin;

import com.serverforge.mythicarsenal.weapon.LegendaryWeapon;
import com.serverforge.mythicarsenal.weapon.WeaponRegistry;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {
    /**
     * Ensures server-side legendary relics preserve their configured attack recovery speed.
     */
    @Inject(method = "getCurrentItemAttackStrengthDelay", at = @At("RETURN"), cancellable = true)
    private void mythic_arsenal_adjustAttackRecovery(CallbackInfoReturnable<Float> cir) {
        Player self = (Player) (Object) this;
        ItemStack held = self.getMainHandItem();
        Optional<LegendaryWeapon> weapon = WeaponRegistry.fromStack(held);
        if (weapon.isPresent()) {
            float ticks = (float) Math.max(4.0, 20.0 / weapon.get().attackSpeed());
            cir.setReturnValue(ticks);
        }
    }
}
