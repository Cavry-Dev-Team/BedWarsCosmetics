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

public class BbqMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzE4ZTM1ZWM0YjRiNGMxNTkxYzUxNzczODZkZTE4Nzk3NDU0Mjk4Yjc0NTU5ODJlM2FlODNiYWNjZWQwZjFhMiJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Bbq";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Bbq Kill Messages for", "&7in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzE4ZTM1ZWM0YjRiNGMxNTkxYzUxNzczODZkZTE4Nzk3NDU0Mjk4Yjc0NTU5ODJlM2FlODNiYWNjZWQwZjFhMiJ9fX0=");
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
        return 5;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was glazed in BBQ sauce by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7slipped in BBQ sauce off the edge spilled by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was thrown chilli powder at by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was not spicy enough for {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was sliced up by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was deep fried by {destroyer}!";
    }
}

