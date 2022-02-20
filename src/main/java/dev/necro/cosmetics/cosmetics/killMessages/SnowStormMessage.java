/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.killMessages;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.inventory.ItemStack;

public class SnowStormMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWRkNmZlMjY3YTQxOGRjYzdmMzdhOGY3Njg1NWI1MzI4YjEzMDM4OTdiMzQyYTEwN2NmMTYyZjE0ZmUzZCJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Snow Storm";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Snow Storm Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWRkNmZlMjY3YTQxOGRjYzdmMzdhOGY3Njg1NWI1MzI4YjEzMDM4OTdiMzQyYTEwN2NmMTYyZjE0ZmUzZCJ9fX0=");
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
        return 18;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was locked outside during a snow storm by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was pushed into a snowbank by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was hit with a snowball from {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was shoved down an icy slope by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7got snowed in by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was made into a snowman by {destroyer}.";
    }
}

