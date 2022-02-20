/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Location
 *  org.bukkit.Material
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
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class FishyEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Fishy";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will summon", "&7dehydrated fish looking for", "&7a nearby lake.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.RAW_FISH);
    }

    @Override
    public int getPrice() {
        return 200000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 16;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        new BukkitRunnable(){
            int value = 10;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                    return;
                }
                FishyEffect.this.spawn(bedLocation);
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 3L);
    }

    public void spawn(Location bedLocation) {
        final Item item = bedLocation.getWorld().dropItem(bedLocation, new ItemBuilder(Material.RAW_FISH).setDisplayName(String.valueOf(System.currentTimeMillis())).build());
        item.setPickupDelay(Integer.MAX_VALUE);
        item.setVelocity(new Vector(MathUtil.getNegative(0.1, 0.3), 0.5, MathUtil.getNegative(0.1, 0.3)));
        new BukkitRunnable(){
            int value = 5;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                    item.remove();
                    return;
                }
                new ParticleBuilder(item.getLocation(), EnumParticle.WATER_SPLASH).setCount(3).play();
                item.setVelocity(new Vector(MathUtil.getNegative(0.1, 0.3), 0.5, MathUtil.getNegative(0.1, 0.3)));
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 40L);
    }
}

