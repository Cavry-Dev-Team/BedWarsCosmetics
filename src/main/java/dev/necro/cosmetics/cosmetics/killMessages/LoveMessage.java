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

public class LoveMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTI5ZmI5ZjU5M2I2YWU1MzNkZmE4Y2U3OTYxNWZjYzM1ODk0YTQyY2JiNDFkZTU5OGQ2OTQ3NjczNTJmZSJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Love";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Love Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTI5ZmI5ZjU5M2I2YWU1MzNkZmE4Y2U3OTYxNWZjYzM1ODk0YTQyY2JiNDFkZTU5OGQ2OTQ3NjczNTJmZSJ9fX0=");
    }

    @Override
    public int getPrice() {
        return 10000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 4;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was given the cold shoulder by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was hit off by a love bomb from {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was struck with Cupid's arrow by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was out of the league of {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was no match for {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was dismantled by {destroyer}!";
    }
}

