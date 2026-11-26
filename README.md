# Mythic Arsenal

Server-side-only Fabric mod for **Minecraft 26.2** (Java 25 · Unobfuscated Mojang Names).
Players can connect with completely **vanilla Minecraft clients**—no client mod installation required.

## Key Server-Side Capabilities
1. **Zero Client Mod Required**: Legendary weapons anchor onto vanilla base items and sync identity via `DataComponents.CUSTOM_DATA`.
2. **Custom Item Models (`DataComponents.ITEM_MODEL`)**: Each weapon can specify a custom model ID (e.g., `mythic_arsenal:stormbreaker`). Drop your PNG textures into `resourcepack/assets/<namespace>/textures/item/<name>.png` and zip `resourcepack/` as your server resource pack.
3. **Unrestricted Enchanting**:
   - Conflict bypass (Enabled): Combine **Mending + Infinity**, Sharpness + Smite + Bane, Protection variants, and Multishot + Piercing freely.
   - Item restriction bypass (Enabled): Apply any enchantment onto weapons in Anvils or via `/enchant`.
   - Anvil "Too Expensive!" cap removal (Enabled).

## Included Legendary Weapons (6)
- **Stormbreaker** (`stormbreaker`) — *Mythic* `minecraft:netherite_axe` · Model: `mythic_arsenal:stormbreaker` · 14.5 DMG · Active: Skyfall Surge (8s CD)
- **Vampiric Crescent** (`vampiric_crescent`) — *Legendary* `minecraft:netherite_sword` · Model: `mythic_arsenal:vampiric_crescent` · 12 DMG · Active: Crimson Eclipse (10s CD)
- **Abyssal Riptide** (`abyssal_riptide`) — *Mythic* `minecraft:trident` · Model: `mythic_arsenal:abyssal_riptide` · 12.5 DMG · Active: Tidal Propulsion (6s CD)
- **Earthshatter Maul** (`earthshatter_maul`) — *Legendary* `minecraft:mace` · Model: `mythic_arsenal:earthshatter_maul` · 15 DMG · Active: Tectonic Slam (12s CD)
- **Solaris Flarebow** (`solaris_flarebow`) — *Legendary* `minecraft:bow` · Model: `mythic_arsenal:solaris_flarebow` · 10.5 DMG · Active: Corona Burst (9s CD)
- **Voidpiercer Arbalest** (`voidpiercer_arbalest`) — *Mythic* `minecraft:crossbow` · Model: `mythic_arsenal:voidpiercer_arbalest` · 11.5 DMG · Active: Blink Step (7s CD)

## How to Get the Compiled `.jar`

### Option A: Zero-Install Cloud Build (GitHub Actions)
1. Create a GitHub repository (public or private) and upload the contents of this folder (including `.github/workflows/build-jar.yml`).
2. GitHub Actions will automatically compile the mod with **Java 25** and **Gradle 9.5.1**.
3. Open the **Actions** tab on GitHub and download the `mythic_arsenal-1.0.0-mc26.2` artifact containing `mythic_arsenal-1.0.0.jar`.

### Option B: Local Build
1. Ensure **Java 25** and **Gradle 9.5.1** are installed.
2. Run the helper script (or `gradle build` directly):
   ```bash
   chmod +x build-jar.sh && ./build-jar.sh
   ```
   *(Windows: double-click or run `build-jar.bat`)*
3. Drop `build/libs/mythic_arsenal-1.0.0.jar` into your Fabric 26.2 server's `mods/` folder alongside **Fabric API 0.155.2+26.2**.
4. Operator commands:
   - `/givelegendary <player> <weapon_id>`
   - `/legendarylist`
