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

public class TriumphMessage
extends KillMessageCosmetic {
    public TriumphMessage() {
        super(true);
    }

    @Override
    public String getDisplayName() {
        return "Triumph";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Triumph Kill Messages", "&7for in-game chat messages!", "", "&bThis kill message shouts your", "&bnumber of final kills and bed", "&bdestroys.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.BOW);
    }

    @Override
    public int getPrice() {
        return 100000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 23;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was &ebested &7by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was knocked into the &evoid &7by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was &eshot &7by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was knocked off an edge by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was &ebested &7by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{victim} &7was bed &e#{count} &7destroyed by {killer}.";
    }
}

