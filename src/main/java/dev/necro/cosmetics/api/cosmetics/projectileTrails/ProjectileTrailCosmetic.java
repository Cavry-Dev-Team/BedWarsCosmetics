/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Projectile
 */
package dev.necro.cosmetics.api.cosmetics.projectileTrails;

import java.util.LinkedList;
import java.util.logging.Level;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import org.bukkit.Location;
import org.bukkit.entity.Projectile;

public abstract class ProjectileTrailCosmetic
extends Cosmetic {
    private final boolean custom;
    private static final LinkedList<ProjectileTrailCosmetic> projectileTrails = new LinkedList();

    public ProjectileTrailCosmetic() {
        this.custom = false;
    }

    public ProjectileTrailCosmetic(boolean custom) {
        this.custom = custom;
    }

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.PROJECTILE_TRAIL;
    }

    public void runParticleEffect(Location loc) {
    }

    public void runParticleEffect(Projectile p) {
    }

    public void play(Projectile p) {
        if (this.custom) {
            this.runParticleEffect(p);
        } else {
            this.runParticleEffect(p.getLocation());
        }
    }

    public static void register(ProjectileTrailCosmetic effect) {
        projectileTrails.add(effect);
        if (!Cosmetics.isLobby()) {
            Cosmetics.getLog().log(Level.INFO, "Arrow trail cosmetic: " + effect.getDisplayName() + " loaded.");
        }
    }

    public static ProjectileTrailCosmetic getById(int id) {
        return projectileTrails.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public boolean isCustom() {
        return this.custom;
    }

    public static LinkedList<ProjectileTrailCosmetic> getProjectileTrails() {
        return projectileTrails;
    }
}

