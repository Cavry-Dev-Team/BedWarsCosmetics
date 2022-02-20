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

public class BuzzMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTQ3MzIyZjgzMWUzYzE2OGNmYmQzZTI4ZmU5MjUxNDRiMjYxZTc5ZWIzOWM3NzEzNDlmYWM1NWE4MTI2NDczIn19fQ==";

    @Override
    public String getDisplayName() {
        return "Buzz";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Buzz Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTQ3MzIyZjgzMWUzYzE2OGNmYmQzZTI4ZmU5MjUxNDRiMjYxZTc5ZWIzOWM3NzEzNDlmYWM1NWE4MTI2NDczIn19fQ==");
    }

    @Override
    public int getPrice() {
        return 10000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 11;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was buzzed to death by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was bzzz'd into the void by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was startled by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was stung off the edge by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was bee'd by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was stung by {destroyer}!";
    }
}

