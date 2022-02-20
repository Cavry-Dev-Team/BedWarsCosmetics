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

public class OxdMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2E2N2JmYWRhMjZiZmRmOGI3YTUyYmIyOTJmZWRlOTgzZDY5YjRmMTc1YzA3OTIyNzkxNDk0N2U4YTVmODJmIn19fQ==";

    @Override
    public String getDisplayName() {
        return "Ox'd";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Ox'd Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2E2N2JmYWRhMjZiZmRmOGI3YTUyYmIyOTJmZWRlOTgzZDY5YjRmMTc1YzA3OTIyNzkxNDk0N2U4YTVmODJmIn19fQ==");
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
        return 12;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was trampled by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was back kicked into the void by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7was back kicked into the void by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was impaled from a distance by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was trampled by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was impaled by {destroyer}!";
    }
}

