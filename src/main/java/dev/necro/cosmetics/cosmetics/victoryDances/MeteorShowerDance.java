/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Fireball
 *  org.bukkit.entity.Player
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
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Material;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class MeteorShowerDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Meteor Shower";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7A meteor shower will rain down", "&7from the sky.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.FIREBALL);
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
    public void runEffect(final Player player) {
        new BukkitRunnable(){
            int i = 40;

            public void run() {
                if (this.i <= 0) {
                    this.cancel();
                    return;
                }
                for (int j = 0; j < 2; ++j) {
                    Fireball fireball = (Fireball)player.getWorld().spawn(player.getLocation().clone().add(MathUtil.getNegative(2.5, 5.0), 40.0, MathUtil.getNegative(2.5, 5.0)), Fireball.class);
                    fireball.setDirection(new Vector(MathUtil.getNegative(0.5, 1.0), -1.0, MathUtil.getNegative(0.5, 1.0)).multiply(5));
                }
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
    }
}

