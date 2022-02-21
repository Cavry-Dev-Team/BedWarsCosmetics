/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Pig
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class PigsplosionEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Pigsplosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will spawn a", "&7bunch of baby pigs.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.MONSTER_EGG).setData(90).addTag("id", this.getId()).build();
    }

    @Override
    public int getPrice() {
        return 300000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 15;
    }

    @Override
    public void runEffect(Location bedLocation) {
        for (int i = 0; i < 5; ++i) {
            Pig pig = (Pig)bedLocation.getWorld().spawnEntity(bedLocation.clone().add((double)new Random().nextInt(3), 0.0, (double)new Random().nextInt(3)), EntityType.PIG);
            pig.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.2), 0.0, MathUtil.getNegative(0.0, 0.2)));
            pig.setBaby();
            pig.setSaddle(false);
            pig.setCanPickupItems(false);
            pig.setCustomNameVisible(false);
            pig.setRemoveWhenFarAway(true);
            Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Pig)pig)::remove, 80L);
        }
    }
}

