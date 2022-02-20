/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.InstantFirework;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class FireworksEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Firework";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will launch", "&7fireworks");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.FIREWORK).addTag("id", this.getId()).build();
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
        return 2;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.add(0.0, 1.0, 0.0);
        new InstantFirework(FireworkEffect.builder().withColor(new Color[]{Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255)), Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255)), Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255))}).build(), bedLocation);
    }
}

