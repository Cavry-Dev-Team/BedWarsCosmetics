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

public class WoofWoofMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "Woof Woof";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Woof Woof Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.BOW);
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
        return 6;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was bitten by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7howled into the void for {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7caught the ball thrown by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was distracted by a puppy placed by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7played too rough with {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was ripped apart by {destroyer}!";
    }
}

