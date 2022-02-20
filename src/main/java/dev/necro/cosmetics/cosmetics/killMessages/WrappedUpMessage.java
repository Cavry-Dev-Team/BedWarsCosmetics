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

public class WrappedUpMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNlZjlhYTE0ZTg4NDc3M2VhYzEzNGE0ZWU4OTcyMDYzZjQ2NmRlNjc4MzYzY2Y3YjFhMjFhODViNyJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Wrapped Up";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Wrapped Up Kill", "&7Messages for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNlZjlhYTE0ZTg4NDc3M2VhYzEzNGE0ZWU4OTcyMDYzZjQ2NmRlNjc4MzYzY2Y3YjFhMjFhODViNyJ9fX0=");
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
        return 21;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was wrapped up by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was tied into a bow by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was glued up by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7tripped over a present placed by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was taped together by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was stuffed with tissue paper by {destroyer}.";
    }
}

