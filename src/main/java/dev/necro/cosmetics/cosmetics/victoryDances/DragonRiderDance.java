/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.EnderDragon
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Fireball
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.projectiles.ProjectileSource
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.scheduler.BukkitRunnable;

public class DragonRiderDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Dragon Rider";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Ride a Dragon capable of", "&7destroying the map.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.DRAGON_EGG);
    }

    @Override
    public int getPrice() {
        return 999999999;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 19;
    }

    @Override
    public void runEffect(final Player player) {
        final Location location = player.getLocation();
        final EnderDragon ed = (EnderDragon)location.getWorld().spawn(location, EnderDragon.class);
        ed.setPassenger((Entity)player);
        new BukkitRunnable(){
            int i = 200;

            public void run() {
                if (this.i <= 0) {
                    ed.remove();
                    player.teleport(location);
                    this.cancel();
                    return;
                }
                DragonRiderDance.this.shootFireball(player);
                --this.i;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
    }

    public void shootFireball(Player player) {
        Fireball f = (Fireball)player.launchProjectile(Fireball.class);
        f.setShooter((ProjectileSource)player);
        f.setIsIncendiary(false);
        f.setVelocity(player.getEyeLocation().clone().getDirection().normalize().multiply(3));
    }
}

