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

public class SantaWorkshopMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Santa's Workshop";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Santa's Workshop Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW_BALL);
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
        return 7;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was wrapped into a gift by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7hit the hard-wood floor because of {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was put on the naughty list by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was pushed down a slope by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was turned to gingerbread by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was traded in for milk and cookies by {destroyer}.";
    }
}

