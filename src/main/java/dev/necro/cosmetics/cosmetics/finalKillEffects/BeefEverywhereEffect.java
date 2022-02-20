/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Item
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Collections;
import java.util.List;
import java.util.Random;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class BeefEverywhereEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Beef Everywhere";
    }

    @Override
    public List<String> getDescription() {
        return Collections.singletonList("&7Explosion of beef");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.RAW_BEEF);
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
        return 29;
    }

    @Override
    public void runEffect(Location location) {
        for (double a = 0.0; a <= Math.PI * 2; a += 0.5235987755982988) {
            this.drop(location, new Vector(Math.cos(a) * 0.1, 0.7, Math.sin(a) * 0.1));
        }
    }

    public void drop(Location location, Vector vector) {
        Material material = Material.LEATHER;
        int rand = new Random().nextInt(3);
        if (rand == 1) {
            material = Material.RAW_BEEF;
        } else if (rand == 2) {
            material = Material.COOKED_BEEF;
        }
        Item item = location.getWorld().dropItemNaturally(location, new ItemStack(material));
        item.setPickupDelay(Integer.MAX_VALUE);
        item.setVelocity(vector);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Item)item)::remove, 40L);
    }
}

