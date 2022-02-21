/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.FireworkEffect$Type
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Pig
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
import dev.necro.cosmetics.util.InstantFirework;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.Misc;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pig;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PigMissileEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Pig Missile";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will spawn a", "&7fellow companion.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.CARROT_STICK).addTag("id", this.getId()).build();
    }

    @Override
    public int getPrice() {
        return 30000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 6;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        final Pig pig = (Pig)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.PIG);
        Misc.noAI((Entity)pig);
        pig.setSaddle(false);
        pig.setVelocity(new Vector(0, 0, 0));
        pig.setCanPickupItems(false);
        pig.setCustomNameVisible(false);
        pig.setRemoveWhenFarAway(true);
        new BukkitRunnable(){
            int y = 0;
            float pitch = 0.5f;

            public void run() {
                if (this.y == 20) {
                    this.cancel();
                    new InstantFirework(FireworkEffect.builder().withColor(Color.BLACK).with(FireworkEffect.Type.BALL_LARGE).build(), pig.getLocation());
                    pig.remove();
                    return;
                }
                pig.teleport(pig.getLocation().add(0.0, (double)this.y / 15.0, 0.0));
                if (this.y % 2 == 0) {
                    new ParticleBuilder(pig.getLocation(), EnumParticle.FLAME).play();
                    bedLocation.getWorld().playSound(bedLocation, Sound.ITEM_PICKUP, 1.0f, this.pitch);
                    this.pitch += 0.1f;
                }
                ++this.y;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }
}

