package com.serverforge.mythicarsenal.weapon;

import net.minecraft.ChatFormatting;

public enum WeaponRarity {
    EPIC("Epic", ChatFormatting.LIGHT_PURPLE),
    LEGENDARY("Legendary", ChatFormatting.GOLD),
    MYTHIC("Mythic", ChatFormatting.AQUA);

    private final String displayName;
    private final ChatFormatting formatting;

    WeaponRarity(String displayName, ChatFormatting formatting) {
        this.displayName = displayName;
        this.formatting = formatting;
    }

    public String getDisplayName() {
        return displayName;
    }

    public ChatFormatting getFormatting() {
        return formatting;
    }
}
