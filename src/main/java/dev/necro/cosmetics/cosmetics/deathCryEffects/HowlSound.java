/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.deathCryEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class HowlSound
extends DeathCryEffect {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzI3NjhjYmQ1MjFjYjE4NWIyNzY3MmNlNDMwZmM0ODUwZDc1OTVjNmU4Nzc4ZTA3MjcxYzk1NzllZDFmNWFmYjUifX19";

    @Override
    public String getDisplayName() {
        return "Howl";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Howl Death Cry", "&7when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzI3NjhjYmQ1MjFjYjE4NWIyNzY3MmNlNDMwZmM0ODUwZDc1OTVjNmU4Nzc4ZTA3MjcxYzk1NzllZDFmNWFmYjUifX19");
    }

    @Override
    public int getPrice() {
        return 75000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 24;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.WOLF_HOWL, 1.0f, 1.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.WOLF_HOWL, 1.0f, 1.0f);
    }
}

