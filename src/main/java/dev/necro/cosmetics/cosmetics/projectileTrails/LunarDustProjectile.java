/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import dev.necro.cosmetics.util.ParticleBuilder;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class LunarDustProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Lunar Dust";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Lunar Dust", "&7Projectile Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SUGAR);
    }

    @Override
    public int getPrice() {
        return 30000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 12;
    }

    @Override
    public void runParticleEffect(Location loc) {
        ParticleBuilder.playColoredDust(loc, Color.WHITE);
    }
}

