/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Item
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PinataEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Pi\u00f1ata";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will take them", "&7explode like a Pi\u00f1ata.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.INK_SACK).setData(14).build();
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
        return 17;
    }

    @Override
    public void runEffect(final Location location) {
        location.add(0.0, 1.5, 0.0);
        ArrayList<Item> items = new ArrayList<Item>();
        for (int i = 0; i <= 15; ++i) {
            Item item = location.getWorld().dropItemNaturally(location, new ItemBuilder(Material.INK_SACK).setData(i).build());
            item.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.2), 0.2, MathUtil.getNegative(0.0, 0.2)));
            items.add(item);
        }
        new BukkitRunnable(){
            int i = 3;

            public void run() {
                if (this.i <= 0) {
                    this.cancel();
                    return;
                }
                location.getWorld().playSound(location, Sound.ITEM_PICKUP, 1.0f, 1.0f);
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
            items.forEach(Entity::remove);
            items.clear();
        }, 60L);
    }
}

