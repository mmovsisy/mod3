package com.serverforge.mythicarsenal;

import com.serverforge.mythicarsenal.command.WeaponCommand;
import com.serverforge.mythicarsenal.loot.LootInjectionHandler;
import com.serverforge.mythicarsenal.weapon.WeaponAbilityHandler;
import com.serverforge.mythicarsenal.weapon.WeaponRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Server-side-only Fabric Mod Entrypoint (26.2).
 * No client registries, client mixins, or client mods are required for players to join.
 */
public class MythicArsenalMod implements ModInitializer {
    public static final String MOD_ID = "mythic_arsenal";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        WeaponRegistry.initialize();
        WeaponAbilityHandler.register();
        WeaponCommand.register();
        LootInjectionHandler.register();

        LOGGER.info("[{}] Initialized {} server-side legendary weapons for MC {} (vanilla clients compatible).",
                MOD_ID, WeaponRegistry.all().size(), "26.2");
    }
}
