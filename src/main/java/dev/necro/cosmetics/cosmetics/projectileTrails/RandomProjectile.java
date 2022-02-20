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
import java.util.Random;
import java.util.stream.Collectors;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class RandomProjectile
extends ProjectileTrailCosmetic {
    private final Random r = new Random();

    @Override
    public String getDisplayName() {
        return "Random";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Random Projectile", "&7Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.PAINTING);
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
        return 30;
    }

    @Override
    public void runParticleEffect(Location loc) {
        ((ProjectileTrailCosmetic)ProjectileTrailCosmetic.getProjectileTrails().stream().filter(c -> !c.isCustom()).collect(Collectors.toList()).get(this.r.nextInt(ProjectileTrailCosmetic.getProjectileTrails().size()))).runParticleEffect(loc);
    }
}

