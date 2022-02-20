/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.AnimationUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class BloodExplosionEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Blood Explosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will make them", "&7explode in blood.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.REDSTONE);
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 15;
    }

    @Override
    public void runEffect(Location location) {
        AnimationUtil.playBlockBreak(location, Material.REDSTONE_BLOCK);
        AnimationUtil.playBlockBreak(location.clone().add(0.0, 1.0, 0.0), Material.REDSTONE_BLOCK);
    }
}

