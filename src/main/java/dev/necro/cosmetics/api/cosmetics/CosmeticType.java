/*
 * Decompiled with CFR 0.150.
 */
package dev.necro.cosmetics.api.cosmetics;

import java.util.Arrays;

public enum CosmeticType {
    PROJECTILE_TRAIL(0),
    VICTORY_DANCE(1),
    FINAL_KILL(2),
    SPRAY(3),
    DEATH_CRY(5),
    SHOPKEEPER_SKIN(6),
    KILL_MESSAGE(7),
    BED_DESTROY(9);

    private final int id;

    private CosmeticType(int id) {
        this.id = id;
    }

    public static CosmeticType getCosmeticType(int id) {
        return Arrays.stream(CosmeticType.values()).filter(ct -> ct.getId() == id).findFirst().orElse(null);
    }

    public int getId() {
        return this.id;
    }
}

