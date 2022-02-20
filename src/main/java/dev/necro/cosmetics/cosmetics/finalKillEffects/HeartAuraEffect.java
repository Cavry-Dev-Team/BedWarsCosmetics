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
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class HeartAuraEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Heart Aura";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will spawn lots", "&7of love.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.APPLE);
    }

    @Override
    public int getPrice() {
        return 10000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 5;
    }

    @Override
    public void runEffect(final Location location) {
        location.add(0.0, 1.0, 0.0);
        new BukkitRunnable(){
            int time = 20;

            public void run() {
                if (this.time < 1) {
                    this.cancel();
                    return;
                }
                new ParticleBuilder(location, EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().add(0.3, 0.0, 0.0), EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().add(0.0, 0.0, 0.3), EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().add(0.3, 0.0, 0.3), EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().subtract(0.3, 0.0, 0.0), EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().subtract(0.0, 0.0, 0.3), EnumParticle.HEART).play();
                new ParticleBuilder(location.clone().subtract(0.3, 0.0, 0.3), EnumParticle.HEART).play();
                new ParticleBuilder(location, EnumParticle.HEART).play();
                --this.time;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 10L);
    }
}

