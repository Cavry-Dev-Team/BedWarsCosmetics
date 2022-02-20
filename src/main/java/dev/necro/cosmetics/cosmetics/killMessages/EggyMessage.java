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

public class EggyMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Eggy";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Eggy Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.EGG);
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 19;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7painted pretty by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was deviled into the void by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7slipped into a pan placed by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was flipped off the edge by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was made sunny side up by {killer}.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was scrambled by {destroyer}!";
    }
}

