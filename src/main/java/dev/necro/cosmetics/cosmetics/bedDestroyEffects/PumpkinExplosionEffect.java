/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Item
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PumpkinExplosionEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Pumpkin Explosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Pumpkin Explosion", "&7Bed Destroy when you break", "&7a bed.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.PUMPKIN).addTag("id", this.getId()).build();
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
        return 10;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        new BukkitRunnable(){
            int value = 20;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                    return;
                }
                PumpkinExplosionEffect.this.drop(bedLocation, MathUtil.getNegative(0.0, 1.0), 3.0, MathUtil.getNegative(0.0, 1.0));
                new ParticleBuilder(bedLocation, EnumParticle.SPELL_MOB).setVelocity(1.0f).setCount(10).play();
                if (this.value % 2 == 0) {
                    bedLocation.getWorld().playSound(bedLocation, Sound.CHICKEN_EGG_POP, 1.0f, 0.5f);
                }
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }

    public void drop(Location bedLocation, double x, double y, double z) {
        Item item = bedLocation.getWorld().dropItemNaturally(bedLocation, new ItemBuilder(Material.PUMPKIN).setDisplayName(String.valueOf(System.currentTimeMillis())).build());
        item.setPickupDelay(Integer.MAX_VALUE);
        item.setVelocity(new Vector(x, y, z).normalize());
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Item)item)::remove, 60L);
    }
}

