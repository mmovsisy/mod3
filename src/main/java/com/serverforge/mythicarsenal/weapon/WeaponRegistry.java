package com.serverforge.mythicarsenal.weapon;

import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class WeaponRegistry {
    public static final String NBT_WEAPON_ID = "mythic_arsenal:legendary_id";
    private static final Map<String, LegendaryWeapon> WEAPONS = new LinkedHashMap<>();

    private WeaponRegistry() {}

    public static void initialize() {
        WEAPONS.clear();
        register(new LegendaryWeapon(
                "stormbreaker",
                "Stormbreaker",
                Items.NETHERITE_AXE,
                WeaponRarity.MYTHIC,
                14.5,
                1.15,
                7001,
                "mythic_arsenal:stormbreaker",
                true,
                true,
                Map.of("sharpness", 6, "smite", 5, "looting", 4),
                "Forged inside a thunderhead; vanilla clients see crackling server-side lightning.",
                "lightning_crit",
                "Tempest Conduit",
                "Critical strikes summon a server-side lightning bolt dealing bonus shock damage.",
                35,
                6.0,
                "thunder_leap",
                "Skyfall Surge",
                "Right-click to launch forward and strike nearby hostiles with a shockwave.",
                8,
                10.0,
                ParticleTypes.ELECTRIC_SPARK,
                resolveSound("entity.lightning_bolt.thunder"),
                "minecraft:chests/trial_chambers_reward_ominous",
                12
        ));

        register(new LegendaryWeapon(
                "vampiric_crescent",
                "Vampiric Crescent",
                Items.NETHERITE_SWORD,
                WeaponRarity.LEGENDARY,
                12.0,
                1.75,
                7002,
                "mythic_arsenal:vampiric_crescent",
                true,
                true,
                Map.of("sharpness", 5, "sweeping_edge", 3, "mending", 1),
                "A blood-tempered blade that sustains its wielder on every strike.",
                "lifesteal",
                "Sanguine Leech",
                "Melee hits siphon vitality, restoring user health via server-side heal packets.",
                100,
                3.0,
                "blood_nova",
                "Crimson Eclipse",
                "Right-click to unleash a 5-block crimson ring that withers nearby enemies.",
                10,
                8.0,
                ParticleTypes.CRIMSON_SPORE,
                resolveSound("entity.wither.shoot"),
                "minecraft:chests/bastion_treasure",
                15
        ));

        register(new LegendaryWeapon(
                "abyssal_riptide",
                "Abyssal Riptide",
                Items.TRIDENT,
                WeaponRarity.MYTHIC,
                12.5,
                1.35,
                7003,
                "mythic_arsenal:abyssal_riptide",
                true,
                true,
                Map.of("loyalty", 3, "riptide", 3, "channeling", 1),
                "Commands ocean currents even in arid biomes or the Nether.",
                "hydro_pull",
                "Undertow",
                "Hits pull targets inward and apply Slowness II with splash particles.",
                50,
                4.0,
                "riptide_surge",
                "Tidal Propulsion",
                "Right-click to dash through the air regardless of weather conditions.",
                6,
                7.0,
                ParticleTypes.SOUL_FIRE_FLAME,
                resolveSound("item.trident.thunder"),
                "minecraft:chests/end_city_treasure",
                10
        ));

        register(new LegendaryWeapon(
                "earthshatter_maul",
                "Earthshatter Maul",
                Items.MACE,
                WeaponRarity.LEGENDARY,
                15.0,
                0.90,
                7004,
                "mythic_arsenal:earthshatter_maul",
                true,
                true,
                Map.of("density", 5, "breach", 4, "wind_burst", 3),
                "Crushes armor plates with kinetic force and tectonic shockwaves.",
                "armor_shred",
                "Fracture Blow",
                "Hits crack target defenses, inflicting Weakness and bonus kinetic damage.",
                45,
                5.0,
                "seismic_slam",
                "Tectonic Slam",
                "Right-click to slam the ground, launching hostiles within 6 blocks upward.",
                12,
                12.0,
                ParticleTypes.EXPLOSION,
                resolveSound("item.mace.smash_ground_heavy"),
                "minecraft:chests/ancient_city",
                14
        ));

        register(new LegendaryWeapon(
                "solaris_flarebow",
                "Solaris Flarebow",
                Items.BOW,
                WeaponRarity.LEGENDARY,
                10.5,
                1.25,
                7005,
                "mythic_arsenal:solaris_flarebow",
                true,
                true,
                Map.of("power", 5, "flame", 1, "infinity", 1, "mending", 1),
                "Draws solar embers directly from the server tick loop with Infinity + Mending.",
                "solar_ignite",
                "Sunfire Brand",
                "Attacks ignite enemies for 5 seconds and flare with flame rings.",
                60,
                4.0,
                "solar_flare",
                "Corona Burst",
                "Right-click to detonate a fiery solar wave around the archer.",
                9,
                9.0,
                ParticleTypes.FLAME,
                resolveSound("entity.blaze.shoot"),
                "minecraft:chests/nether_bridge",
                18
        ));

        register(new LegendaryWeapon(
                "voidpiercer_arbalest",
                "Voidpiercer Arbalest",
                Items.CROSSBOW,
                WeaponRarity.MYTHIC,
                11.5,
                1.10,
                7006,
                "mythic_arsenal:voidpiercer_arbalest",
                true,
                true,
                Map.of("multishot", 1, "piercing", 4, "quick_charge", 3, "mending", 1),
                "Channels End-dimension fractures for instant tactical repositioning.",
                "void_pierce",
                "Rift Piercer",
                "Deals bonus magic damage that ignores standard armor absorption.",
                40,
                6.0,
                "shadow_step",
                "Blink Step",
                "Right-click to warp 8 blocks forward safely while leaving void particles.",
                7,
                6.0,
                ParticleTypes.PORTAL,
                resolveSound("entity.enderman.teleport"),
                "minecraft:chests/stronghold_corridor",
                12
        ));
    }

    private static void register(LegendaryWeapon weapon) {
        WEAPONS.put(weapon.id(), weapon);
    }

    private static SoundEvent resolveSound(String soundPath) {
        return BuiltInRegistries.SOUND_EVENT.getValue(Identifier.withDefaultNamespace(soundPath));
    }

    public static Optional<LegendaryWeapon> get(String id) {
        return Optional.ofNullable(WEAPONS.get(id));
    }

    public static Collection<LegendaryWeapon> all() {
        return WEAPONS.values();
    }

    public static ItemStack createStack(LegendaryWeapon weapon, HolderLookup.Provider registries) {
        ItemStack stack = new ItemStack(weapon.baseItem());

        // 1. Store server-side relic ID in CUSTOM_DATA
        CompoundTag customData = new CompoundTag();
        customData.putString(NBT_WEAPON_ID, weapon.id());
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(customData));

        // 2. Apply custom item model (DataComponents.ITEM_MODEL) if configured
        if (weapon.itemModelId() != null && !weapon.itemModelId().isBlank()) {
            stack.set(DataComponents.ITEM_MODEL, Identifier.parse(weapon.itemModelId()));
        }

        // 3. Display name & lore synced automatically to vanilla clients
        stack.set(DataComponents.CUSTOM_NAME,
                Component.literal(weapon.displayName())
                        .withStyle(weapon.rarity().getFormatting(), ChatFormatting.BOLD)
                        .withStyle(style -> style.withItalic(false)));

        List<Component> lore = List.of(
                Component.literal(weapon.rarity().getDisplayName() + " Server Relic")
                        .withStyle(weapon.rarity().getFormatting())
                        .withStyle(s -> s.withItalic(false)),
                Component.literal(weapon.loreSummary())
                        .withStyle(ChatFormatting.GRAY)
                        .withStyle(s -> s.withItalic(true)),
                Component.empty(),
                Component.literal("Passive: " + weapon.passiveName() + " (" + weapon.passiveChancePercent() + "%)")
                        .withStyle(ChatFormatting.GOLD)
                        .withStyle(s -> s.withItalic(false)),
                Component.literal("  " + weapon.passiveDescription())
                        .withStyle(ChatFormatting.DARK_GRAY)
                        .withStyle(s -> s.withItalic(false)),
                Component.literal("Active [Right-Click]: " + weapon.activeName() + " (" + weapon.activeCooldownSeconds() + "s CD)")
                        .withStyle(ChatFormatting.AQUA)
                        .withStyle(s -> s.withItalic(false)),
                Component.literal("  " + weapon.activeDescription())
                        .withStyle(ChatFormatting.DARK_GRAY)
                        .withStyle(s -> s.withItalic(false))
        );
        stack.set(DataComponents.LORE, new ItemLore(lore));

        // 4. Custom attack damage & attack speed attributes
        double speedOffset = weapon.attackSpeed() - 4.0;
        ItemAttributeModifiers modifiers = ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath("mythic_arsenal", "legendary_damage"),
                                weapon.attackDamage() - 1.0,
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath("mythic_arsenal", "legendary_speed"),
                                speedOffset,
                                AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers);

        if (weapon.glint()) {
            stack.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        }
        if (weapon.unbreakable()) {
            stack.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);
        }

        // 5. Apply any configured enchantments (unrestricted, including Mending + Infinity)
        if (registries != null && weapon.enchantments() != null && !weapon.enchantments().isEmpty()) {
            var enchRegistry = registries.lookupOrThrow(Registries.ENCHANTMENT);
            for (Map.Entry<String, Integer> entry : weapon.enchantments().entrySet()) {
                ResourceKey<Enchantment> key = ResourceKey.create(
                        Registries.ENCHANTMENT, Identifier.parse(entry.getKey().contains(":")
                                ? entry.getKey()
                                : "minecraft:" + entry.getKey()));
                enchRegistry.get(key).ifPresent(holder -> stack.enchant(holder, entry.getValue()));
            }
        }

        return stack;
    }

    public static Optional<LegendaryWeapon> fromStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) return Optional.empty();
        CustomData customData = stack.get(DataComponents.CUSTOM_DATA);
        if (customData == null) return Optional.empty();
        CompoundTag tag = customData.copyTag();
        return tag.getString(NBT_WEAPON_ID).flatMap(WeaponRegistry::get);
    }
}
