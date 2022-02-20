/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.killMessages;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class FireMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Fire";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Fire Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.BLAZE_POWDER);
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
    public String getKillMessage() {
        return "{victim} &7was struck down by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was turned to dust by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was melted by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was turned to ash by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was fried by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was incinerated by {destroyer}!";
    }
}

