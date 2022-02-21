/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class LightningEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Lightning Strike";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will wake up", "&7Thor.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.GLASS);
    }

    @Override
    public int getPrice() {
        return 5000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.COMMON;
    }

    @Override
    public int getId() {
        return 3;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.getWorld().strikeLightningEffect(bedLocation);
    }
}

