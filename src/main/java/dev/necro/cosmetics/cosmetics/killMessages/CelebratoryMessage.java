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

public class CelebratoryMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Celebratory";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Celebratory Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.BONE);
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
        return 20;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was whacked with a party balloon by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was popped into the void by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was shot with a roman candle by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was launched like a firework by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was lit up by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7exploded from a firework by {destroyer}.";
    }
}

