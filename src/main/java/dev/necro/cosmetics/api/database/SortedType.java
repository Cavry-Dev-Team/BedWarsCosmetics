/*
 * Decompiled with CFR 0.150.
 */
package dev.necro.cosmetics.api.database;

public enum SortedType {
    LOWEST_FIRST(0, ""),
    HIGHEST_FIRST(1, ""),
    A_Z(2, ""),
    Z_A(3, "");

    private final int id;
    private final String displayName;

    private SortedType(int id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public int getId() {
        return this.id;
    }

    public String getDisplayName() {
        return this.displayName;
    }
}

