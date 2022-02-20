/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Guardian
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import org.bukkit.Material;
import org.bukkit.entity.Guardian;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class GuardiansDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Guardians";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Perform a Guardian summoning", "&7ritual.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.PRISMARINE);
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
        return 6;
    }

    @Override
    public void runEffect(Player player) {
        Guardian guardian = (Guardian)player.getWorld().spawn(player.getLocation(), Guardian.class);
    }
}

