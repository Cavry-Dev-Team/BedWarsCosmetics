/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class BloodyProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Bloody";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Bloody Projectile", "&7Trail.", "", "&bThe &cblood &bkeeps pouring", "&bfrom arrows after hitting");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.REDSTONE);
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
        return 27;
    }

    @Override
    public void runParticleEffect(Location loc) {
    }
}

