/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Chicken
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Item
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
import dev.necro.cosmetics.util.Misc;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class EggsplosionEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Eggsplosion";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Eggsplosion Bed", "&7Destroy when you break a", "&7bed.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.EGG);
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
        return 12;
    }

    @Override
    public void runEffect(Location bedLocation) {
        Misc.play(bedLocation, 10.0, Sound.CHICKEN_EGG_POP, 1.0f, 0.5f);
        for (int i = 0; i < 10; ++i) {
            double x = (0.1 + new Random().nextDouble() * 0.1) * (double)(new Random().nextBoolean() ? -1 : 1);
            double z = (0.1 + new Random().nextDouble() * 0.1) * (double)(new Random().nextBoolean() ? -1 : 1);
            this.drop(bedLocation, x, 0.5, z, i);
        }
    }

    public void drop(Location bedLocation, double x, double y, double z, int i) {
        Item item = bedLocation.getWorld().dropItemNaturally(bedLocation, new ItemBuilder(Material.EGG).addTag("data", String.valueOf(i)).build());
        item.setVelocity(new Vector(x, y, z));
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
            Chicken chicken = (Chicken)item.getWorld().spawnEntity(item.getLocation(), EntityType.CHICKEN);
            item.remove();
            Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> {
                Location loc = chicken.getLocation();
                chicken.remove();
                bedLocation.getWorld().playSound(bedLocation, Sound.FIZZ, 1.0f, 1.0f);
                new ParticleBuilder(loc, EnumParticle.FIREWORKS_SPARK).play();
            }, 20L);
        }, 10L);
    }
}

