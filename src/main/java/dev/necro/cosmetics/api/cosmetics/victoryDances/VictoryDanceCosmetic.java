/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package dev.necro.cosmetics.api.cosmetics.victoryDances;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import org.bukkit.entity.Player;

public abstract class VictoryDanceCosmetic
extends Cosmetic {
    private static final List<VictoryDanceCosmetic> victoryDances = new ArrayList<VictoryDanceCosmetic>();

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.VICTORY_DANCE;
    }

    public static void register(VictoryDanceCosmetic victoryDanceCosmetic) {
        victoryDances.add(victoryDanceCosmetic);
        Cosmetics.getLog().log(Level.INFO, "Victory dance cosmetic: " + victoryDanceCosmetic.getDisplayName() + " loaded.");
    }

    public static VictoryDanceCosmetic getById(int id) {
        return victoryDances.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public abstract void runEffect(Player var1);

    public static List<VictoryDanceCosmetic> getVictoryDances() {
        return victoryDances;
    }
}

