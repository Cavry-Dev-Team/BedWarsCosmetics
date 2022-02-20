/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EntityInsentient
 *  org.bukkit.Material
 *  org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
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
import net.minecraft.server.v1_8_R3.EntityInsentient;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class FanbaseDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Fanbase";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Your very own fanbase will spawn", "&7arround you, and every singe one", "&7of them wants your autograph on", "&7their forehead!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.EMERALD);
    }

    @Override
    public int getPrice() {
        return 100000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 27;
    }

    @Override
    public void runEffect(Player player) {
        for (int i = 0; i < 20; ++i) {
            Entity en = player.getLocation().getWorld().spawnEntity(player.getLocation(), EntityType.VILLAGER);
            this.followPlayer(player, (LivingEntity)en, 1.0);
        }
    }

    public void followPlayer(final Player player, LivingEntity entity, double d) {
        final LivingEntity e = entity;
        final Player p = player;
        final float f = (float)d;
        new BukkitRunnable(){
            int i = 20;

            public void run() {
                if (player == null || this.i <= 0) {
                    e.remove();
                    this.cancel();
                    return;
                }
                ((EntityInsentient)((CraftEntity)e).getHandle()).getNavigation().a(p.getLocation().getX(), p.getLocation().getY(), p.getLocation().getZ(), (double)f);
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 20L);
    }
}

