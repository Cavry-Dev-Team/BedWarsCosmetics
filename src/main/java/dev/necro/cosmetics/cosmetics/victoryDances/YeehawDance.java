/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.AnimalTamer
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Horse
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Collections;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.AnimalTamer;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Horse;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class YeehawDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Yeehaw";
    }

    @Override
    public List<String> getDescription() {
        return Collections.singletonList("&7Ride a horse like it's 1876.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SADDLE);
    }

    @Override
    public int getPrice() {
        return 5000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.COMMON;
    }

    @Override
    public int getId() {
        return 4;
    }

    @Override
    public void runEffect(Player player) {
        Horse horse = (Horse)player.getLocation().getWorld().spawn(player.getLocation(), Horse.class);
        horse.setBaby();
        horse.setTamed(true);
        horse.setOwner((AnimalTamer)player);
        horse.getInventory().setSaddle(new ItemStack(Material.SADDLE));
        horse.setPassenger((Entity)player);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Horse)horse)::remove, 200L);
    }
}

