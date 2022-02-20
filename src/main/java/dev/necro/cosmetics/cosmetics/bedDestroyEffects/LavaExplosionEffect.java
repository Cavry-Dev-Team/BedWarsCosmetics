/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.AnimationUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class LavaExplosionEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Lava Explosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will make it", "&7explode into lava.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.LAVA_BUCKET);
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
        return 5;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.add(0.0, 1.0, 0.0);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> AnimationUtil.playBlockBreak(bedLocation, Material.STATIONARY_LAVA), 3L);
    }
}

