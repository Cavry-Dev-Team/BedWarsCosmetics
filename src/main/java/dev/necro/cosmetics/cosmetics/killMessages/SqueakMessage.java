/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.killMessages;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.inventory.ItemStack;

public class SqueakMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzM0MzZkNGMzNGUxMTUxMzkyMTIxYTEzZjgwMmY4MDY5MTAzMTlmYmY1OThmN2I4YTRhYWU4NGM3NWFlMzYyNSJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Squeak";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Squeak Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzM0MzZkNGMzNGUxMTUxMzkyMTIxYTEzZjgwMmY4MDY5MTAzMTlmYmY1OThmN2I4YTRhYWU4NGM3NWFlMzYyNSJ9fX0=");
    }

    @Override
    public int getPrice() {
        return 30000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 10;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7chewed up by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was scared into the void by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7stepped in a mouse trap placed by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was distracted by a rat dragging pizza from {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7squeaked around with {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was squeaked apart by {destroyer}!";
    }
}

