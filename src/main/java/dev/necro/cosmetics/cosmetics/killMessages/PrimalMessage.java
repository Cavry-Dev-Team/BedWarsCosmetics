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

public class PrimalMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Primal";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Primal Kill Messages", "&7for in-game chat messages.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.STONE_AXE);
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
        return 8;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was hunted down by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7stumbled on a trap set by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7got skewered by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was thrown into volcano by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was mauled by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was sacrificed by {destroyer}!";
    }
}

