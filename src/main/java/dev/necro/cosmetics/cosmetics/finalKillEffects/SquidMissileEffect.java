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
 *  org.bukkit.entity.Squid
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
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
import org.bukkit.entity.Squid;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class SquidMissileEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Squid Missile";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will spawn a", "&7fellow companion.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.MONSTER_EGG).setData(94).addTag("id", this.getId()).build();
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
        return 1;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        bedLocation.add(0.0, 2.0, 0.0);
        final Squid squid = (Squid)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.SQUID);
        Misc.noAI((Entity)squid);
        squid.setVelocity(new Vector(0, 0, 0));
        squid.setCanPickupItems(false);
        squid.setCustomNameVisible(false);
        squid.setRemoveWhenFarAway(true);
        new BukkitRunnable(){
            int y = 0;
            float pitch = 0.5f;

            public void run() {
                if (this.y == 30) {
                    this.cancel();
                    new InstantFirework(FireworkEffect.builder().withColor(Color.BLACK).with(FireworkEffect.Type.BALL_LARGE).build(), squid.getLocation());
                    squid.remove();
                    return;
                }
                squid.teleport(squid.getLocation().add(0.0, (double)this.y / 10.0, 0.0));
                if (this.y % 2 == 0) {
                    new ParticleBuilder(squid.getLocation(), EnumParticle.FLAME).play();
                    Misc.play(bedLocation, 10.0, Sound.ITEM_PICKUP, 1.0f, this.pitch);
                    this.pitch += 0.1f;
                }
                ++this.y;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 1L);
    }
}

