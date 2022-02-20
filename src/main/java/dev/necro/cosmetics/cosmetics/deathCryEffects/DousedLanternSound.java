/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.deathCryEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.util.ItemBuilder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class DousedLanternSound
extends DeathCryEffect {
    @Override
    public String getDisplayName() {
        return "Doused Lantern";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Plop Death Cry", "&7when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.WATER_BUCKET).build();
    }

    @Override
    public int getPrice() {
        return 10000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 20;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.FIZZ, 1.0f, 1.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.FIZZ, 1.0f, 1.0f);
    }
}

