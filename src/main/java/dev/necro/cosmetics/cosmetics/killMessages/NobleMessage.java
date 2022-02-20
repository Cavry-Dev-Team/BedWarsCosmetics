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

public class NobleMessage
extends KillMessageCosmetic {
    public NobleMessage() {
        super(true);
    }

    @Override
    public String getDisplayName() {
        return "Noble";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Noble Kill Messages", "&7for in-game chat messages!", "", "&bThis kill message shouts your", "&bnumber of final kills and bed", "&bdestroys.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.GOLD_AXE);
    }

    @Override
    public int getPrice() {
        return 75000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 17;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was &6crushed &7by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was &6dominated &7by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was &6assassinated &7by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was thrown off their high horse by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was &6degraded &7by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was bed &e#{count} &7destroyed by {destroyer}!";
    }
}

