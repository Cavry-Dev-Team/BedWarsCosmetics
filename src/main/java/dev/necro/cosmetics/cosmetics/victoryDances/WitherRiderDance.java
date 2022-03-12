/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Wither
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class WitherRiderDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Wither Rider";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Ride a Wither straight from the", "&7nether - click to shoot Wither Skulls.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.NETHER_STAR);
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
        return 12;
    }

    @Override
    public void runEffect(final Player player) {
        final Wither wither = (Wither)player.getWorld().spawn(player.getLocation(), Wither.class);
        wither.setPassenger((Entity)player);
        new BukkitRunnable(){

            public void run() {
                Vector direction = player.getEyeLocation().clone().getDirection().normalize().multiply(0.5);
                wither.setVelocity(direction);
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }
}

