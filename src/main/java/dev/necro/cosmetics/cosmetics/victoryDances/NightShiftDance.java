/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class NightShiftDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Night Shift";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Set it to day. set it to night,", "&7repeat, like a god.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.WATCH);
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
        return 7;
    }

    @Override
    public void runEffect(final Player player) {
        player.playSound(player.getLocation(), Sound.ENDERMAN_STARE, 1.0f, 1.0f);
        new BukkitRunnable(){
            int i = 200;

            public void run() {
                if (this.i <= 0) {
                    this.cancel();
                    return;
                }
                player.getWorld().setTime(player.getWorld().getTime() + 200L);
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }
}

