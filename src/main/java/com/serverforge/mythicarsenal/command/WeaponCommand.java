package com.serverforge.mythicarsenal.command;

import com.serverforge.mythicarsenal.weapon.LegendaryWeapon;
import com.serverforge.mythicarsenal.weapon.WeaponRegistry;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

import java.util.Optional;

public final class WeaponCommand {
    private WeaponCommand() {}

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("givelegendary")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                    .then(Commands.argument("target", EntityArgument.player())
                            .then(Commands.argument("weapon_id", StringArgumentType.word())
                                    .suggests((ctx, builder) -> SharedSuggestionProvider.suggest(
                                            WeaponRegistry.all().stream().map(LegendaryWeapon::id),
                                            builder))
                                    .executes(ctx -> {
                                        ServerPlayer target = EntityArgument.getPlayer(ctx, "target");
                                        String weaponId = StringArgumentType.getString(ctx, "weapon_id");
                                        Optional<LegendaryWeapon> weapon = WeaponRegistry.get(weaponId);

                                        if (weapon.isEmpty()) {
                                            ctx.getSource().sendFailure(Component.literal("Unknown legendary weapon: " + weaponId));
                                            return 0;
                                        }

                                        target.getInventory().add(
                                                WeaponRegistry.createStack(weapon.get(), ctx.getSource().registryAccess()));
                                        ctx.getSource().sendSuccess(() ->
                                                Component.literal("Granted ")
                                                        .append(Component.literal(weapon.get().displayName())
                                                                .withStyle(weapon.get().rarity().getFormatting()))
                                                        .append(Component.literal(" to " + target.getName().getString())),
                                                true);
                                        return 1;
                                    }))));

            dispatcher.register(Commands.literal("legendarylist")
                    .executes(ctx -> {
                        ctx.getSource().sendSuccess(() -> Component.literal("Available Server-Side Legendary Weapons:")
                                .withStyle(ChatFormatting.GOLD), false);
                        for (LegendaryWeapon weapon : WeaponRegistry.all()) {
                            ctx.getSource().sendSuccess(() -> Component.literal(" - " + weapon.id() + " (")
                                    .append(Component.literal(weapon.displayName()).withStyle(weapon.rarity().getFormatting()))
                                    .append(Component.literal(")")), false);
                        }
                        return WeaponRegistry.all().size();
                    }));
        });
    }
}
