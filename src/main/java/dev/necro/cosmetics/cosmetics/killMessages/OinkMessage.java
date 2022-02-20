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

public class OinkMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Oink";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Oink Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.CARROT_STICK);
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
        return 9;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was oinked by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7slipped into void for {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7got attacked by a carrot {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was distracted by a piglet from {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was oinked by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was gulped by {destroyer}!";
    }
}

