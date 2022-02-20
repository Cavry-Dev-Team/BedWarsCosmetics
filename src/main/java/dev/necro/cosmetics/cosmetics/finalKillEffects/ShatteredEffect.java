/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Collections;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.AnimationUtil;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ShatteredEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Shattered";
    }

    @Override
    public List<String> getDescription() {
        return Collections.singletonList("&7Shatter your enemies to dust!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.GLASS_BOTTLE);
    }

    @Override
    public int getPrice() {
        return 100000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 36;
    }

    @Override
    public void runEffect(Location location) {
        AnimationUtil.playBlockBreak(location, Material.PACKED_ICE);
        AnimationUtil.playBlockBreak(location.clone().add(0.0, 1.0, 0.0), Material.PACKED_ICE);
    }
}

