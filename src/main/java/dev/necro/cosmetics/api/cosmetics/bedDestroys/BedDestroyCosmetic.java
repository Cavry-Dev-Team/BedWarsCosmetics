/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package dev.necro.cosmetics.api.cosmetics.bedDestroys;

import java.util.LinkedList;
import java.util.logging.Level;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import org.bukkit.Location;

public abstract class BedDestroyCosmetic
extends Cosmetic {
    private static final LinkedList<BedDestroyCosmetic> bedDestroyEffects = new LinkedList();

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.BED_DESTROY;
    }

    public abstract void runEffect(Location var1);

    public void play(Location bedLocation) {
        this.runEffect(bedLocation);
    }

    public static void register(BedDestroyCosmetic effect) {
        bedDestroyEffects.add(effect);
        Cosmetics.getLog().log(Level.INFO, "Bed destroy cosmetic: " + effect.getDisplayName() + " loaded.");
    }

    public static BedDestroyCosmetic getById(int id) {
        return bedDestroyEffects.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public static LinkedList<BedDestroyCosmetic> getBedDestroyEffects() {
        return bedDestroyEffects;
    }
}

