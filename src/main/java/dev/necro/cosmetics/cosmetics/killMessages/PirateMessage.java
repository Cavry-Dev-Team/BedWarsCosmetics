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

public class PirateMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQwNjY1MTE3ZjM0NDRjOWFjZDk4YmQ5MTUxMmY0Y2U4YzdkOWQ5NzYzN2I3ZjVjNmI5OWZmNzU4NGMyZCJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Pirate";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Pirate Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZTQwNjY1MTE3ZjM0NDRjOWFjZDk4YmQ5MTUxMmY0Y2U4YzdkOWQ5NzYzN2I3ZjVjNmI5OWZmNzU4NGMyZCJ9fX0=");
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
        return 13;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7be sent to Davy Jone's locker by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7be cannonballed to death by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7be shot and killed by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7be killed with magic by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7be killed with metal by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7be shot with cannon by {destroyer}!";
    }
}

