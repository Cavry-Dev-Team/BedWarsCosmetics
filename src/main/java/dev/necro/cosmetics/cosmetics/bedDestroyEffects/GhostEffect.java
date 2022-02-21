/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Bat
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Bat;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;

public class GhostEffect
extends BedDestroyCosmetic {
    final String ghost = "eyJ0aW1lc3RhbXAiOjE1MjM0MzY2NTY4MzcsInByb2ZpbGVJZCI6ImM2NTZkODg3Y2FhZDRjMzhhNjJmNWRlODQyNWY3MWIwIiwicHJvZmlsZU5hbWUiOiJEYXJrX0lzaCIsInNpZ25hdHVyZVJlcXVpcmVkIjp0cnVlLCJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTU0NTNhNzA3ZjFlZTQ3M2JjYzRjNTdhZWE0ZjhiZjhhMWQ0MDRkOWU1YTc1MjNmYmM3OTg1OTI2OTRjMTMwIn19fQ==";

    @Override
    public String getDisplayName() {
        return "Ghost";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Ghost Bed Destroy when", "&7you break a bed.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0aW1lc3RhbXAiOjE1MjM0MzY2NTY4MzcsInByb2ZpbGVJZCI6ImM2NTZkODg3Y2FhZDRjMzhhNjJmNWRlODQyNWY3MWIwIiwicHJvZmlsZU5hbWUiOiJEYXJrX0lzaCIsInNpZ25hdHVyZVJlcXVpcmVkIjp0cnVlLCJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTU0NTNhNzA3ZjFlZTQ3M2JjYzRjNTdhZWE0ZjhiZjhhMWQ0MDRkOWU1YTc1MjNmYmM3OTg1OTI2OTRjMTMwIn19fQ==");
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
        return 4;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        bedLocation.getWorld().playSound(bedLocation, Sound.WOLF_HOWL, 1.0f, 1.0f);
        new BukkitRunnable(){
            int value = 5;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                    return;
                }
                GhostEffect.this.spawn(bedLocation);
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 3L);
    }

    public void spawn(Location bedLocation) {
        Bat bat = (Bat)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.BAT);
        bat.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 0, false, false), true);
        ArmorStand stand = (ArmorStand)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.ARMOR_STAND);
        stand.setVisible(false);
        stand.setGravity(false);
        stand.setHelmet(this.getIcon());
        bat.setPassenger((Entity)stand);
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
            Location loc = bat.getLocation().clone().add(0.0, 1.3, 0.0);
            bat.remove();
            stand.remove();
            loc.getWorld().createExplosion(loc.getX(), loc.getY(), loc.getZ(), 1.0f, false, false);
        }, 80L);
    }
}

