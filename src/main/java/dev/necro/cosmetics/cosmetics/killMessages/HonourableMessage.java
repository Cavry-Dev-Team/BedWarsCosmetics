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

public class HonourableMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Honourable";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Honourable Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.DIAMOND);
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
        return 3;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7died in close combat to {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7fought to the edge with {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7fell to the great marksmanship of {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7stumbled off a ledge with help by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7tangoed with {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7had to raise the white flag to {destroyer}!";
    }
}

