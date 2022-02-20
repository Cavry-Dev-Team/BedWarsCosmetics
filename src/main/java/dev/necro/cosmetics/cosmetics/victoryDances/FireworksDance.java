/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.Material
 *  org.bukkit.entity.Firework
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.FireworkMeta
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Material;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.FireworkMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class FireworksDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Fireworks";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Celebrate with a splendid show", "&7fireworks show!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.FIREWORK);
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
        return 2;
    }

    @Override
    public void runEffect(final Player player) {
        new BukkitRunnable(){
            int i = 4;

            public void run() {
                if (this.i <= 0) {
                    this.cancel();
                    return;
                }
                Firework firework = (Firework)player.getWorld().spawn(player.getLocation(), Firework.class);
                FireworkMeta meta = firework.getFireworkMeta();
                meta.addEffects(new FireworkEffect[]{FireworkEffect.builder().flicker(true).trail(true).withColor(Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255))).withColor(Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255))).withColor(Color.fromRGB((int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255), (int)MathUtil.getRandom(0, 255))).build()});
                firework.setFireworkMeta(meta);
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 60L);
    }
}

