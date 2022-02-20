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

public class WesternMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Western";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Western Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.BOW);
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
        return 2;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was filled full of lead by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7met their end by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was killed with dynamite by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7lost a drinking contest with {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7lost the draw to {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was iced by {destroyer}!";
    }
}

