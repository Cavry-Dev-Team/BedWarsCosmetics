/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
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
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class SlimeProjectile
extends ProjectileTrailCosmetic {
    @Override
    public String getDisplayName() {
        return "Slime";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Slime Projectile", "&7Trail.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SLIME_BALL);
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
        return 1;
    }

    @Override
    public void runParticleEffect(Location loc) {
        new ParticleBuilder(loc, EnumParticle.SLIME).setCount(2).play();
    }
}

