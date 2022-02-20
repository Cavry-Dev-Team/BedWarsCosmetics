/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package dev.necro.cosmetics.api.cosmetics.finalKill;

import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import org.bukkit.Location;

public abstract class FinalKillCosmetic
extends Cosmetic {
    private static final Set<FinalKillCosmetic> finalKillEffects = new HashSet<FinalKillCosmetic>();

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.FINAL_KILL;
    }

    public abstract void runEffect(Location var1);

    public static void register(FinalKillCosmetic dce) {
        finalKillEffects.add(dce);
        Cosmetics.getLog().log(Level.INFO, "Final kill cosmetic: " + dce.getDisplayName() + " loaded.");
    }

    public static FinalKillCosmetic getById(int id) {
        return finalKillEffects.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public static Set<FinalKillCosmetic> getFinalKillEffects() {
        return finalKillEffects;
    }
}

