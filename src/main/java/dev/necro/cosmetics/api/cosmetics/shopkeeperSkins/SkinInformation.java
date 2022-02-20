/*
 * Decompiled with CFR 0.150.
 */
package dev.necro.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.List;

public class SkinInformation {
    private final String uuid;
    private final String signature;
    private final String value;

    public SkinInformation(String uuid, String signature, String value) {
        this.uuid = uuid;
        this.signature = signature;
        this.value = value;
    }

    public SkinInformation(List<String> info) {
        this(info.get(0), info.get(1), info.get(2));
    }

    public String getUuid() {
        return this.uuid;
    }

    public String getSignature() {
        return this.signature;
    }

    public String getValue() {
        return this.value;
    }
}

