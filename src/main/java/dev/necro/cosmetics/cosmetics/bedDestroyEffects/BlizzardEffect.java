/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class BlizzardEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Blizzard";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Blizzard Bed", "&7Destroy when you break a", "&7bed.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW_BALL);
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
        return 13;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        bedLocation.add(0.0, 0.2, 0.0);
        new BukkitRunnable(){
            int value = 10;

            public void run() {
                if (this.value < 0) {
                    this.cancel();
                    return;
                }
                for (int i = 0; i < 15; ++i) {
                    for (int j = 0; j < 15; ++j) {
                        new ParticleBuilder(bedLocation.clone().add((double)i * 0.1, 0.0, (double)j * 0.1), EnumParticle.FIREWORKS_SPARK).play();
                        new ParticleBuilder(bedLocation.clone().subtract((double)i * 0.1, 0.0, (double)j * 0.1), EnumParticle.FIREWORKS_SPARK).play();
                        new ParticleBuilder(bedLocation.clone().add((double)i * 0.1, 0.0, (double)j * -0.1), EnumParticle.FIREWORKS_SPARK).play();
                        new ParticleBuilder(bedLocation.clone().subtract((double)i * 0.1, 0.0, (double)j * -0.1), EnumParticle.FIREWORKS_SPARK).play();
                    }
                }
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
    }
}

