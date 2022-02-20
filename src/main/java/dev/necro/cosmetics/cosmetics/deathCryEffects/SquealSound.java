/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.deathCryEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.Misc;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class SquealSound
extends DeathCryEffect {
    @Override
    public String getDisplayName() {
        return "Squeal";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Squeal Death Cry", "&7when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.RABBIT_FOOT).build();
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
        return 19;
    }

    @Override
    public void runSound(Location location) {
        Misc.play(location, 5.0, "mob.rabbit.death", 1.0f, 0.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), "mob.rabbit.death", 1.0f, 0.0f);
    }
}

