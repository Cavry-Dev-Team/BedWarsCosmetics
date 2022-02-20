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

public class ToTheMoonMessage
extends KillMessageCosmetic {
    @Override
    public String getDisplayName() {
        return "To The Moon";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the To The Moon Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.FIREWORK_CHARGE);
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
        return 22;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was crushed into moon dust by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was sent the wrong way by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was hit by an asteroid from {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was blasted up to the moon by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was blown up by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was blasted to dust by {destroyer}.";
    }
}

