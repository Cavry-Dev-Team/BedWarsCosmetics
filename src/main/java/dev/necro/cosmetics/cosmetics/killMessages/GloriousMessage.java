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

public class GloriousMessage
extends KillMessageCosmetic {
    public GloriousMessage() {
        super(true);
    }

    @Override
    public String getDisplayName() {
        return "Glorious";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Glorious Kill", "&7Messages for in-game chat", "&7messages!", "", "&bThis kill message shouts your", "&bnumber of final kills and bed", "&bdestroys.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.GOLD_HELMET);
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
        return 24;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was &6stomped &7by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was thrown a &6pit by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was &6shot &7by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was thrown to the &6ground &7by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was &6outclassed &7by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was bed &e#{count} &7destroyed by {destroyer}!";
    }
}

