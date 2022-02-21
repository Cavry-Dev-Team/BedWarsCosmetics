/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Enderman
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.material.MaterialData
 *  org.bukkit.plugin.Plugin
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.MaterialData;
import org.bukkit.plugin.Plugin;

public class ThiefEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Thief";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Thief Bed Destroy when", "&7you break a bed.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.ENDER_PEARL).addTag("id", this.getId()).build();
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
        return 9;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.add(2.0, 0.0, 2.0);
        Enderman enderman = (Enderman)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.ENDERMAN);
        enderman.setCarriedMaterial(new MaterialData(Material.BED_BLOCK));
        enderman.setCanPickupItems(false);
        enderman.setCustomNameVisible(false);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Enderman)enderman)::remove, 60L);
    }
}

