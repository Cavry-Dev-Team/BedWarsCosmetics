/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.inventory.ItemStack;

public class BlackMarkEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Black Mark";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will make them", "&7*poof* out of the realm", "&7existence.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.COAL);
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    @Override
    public int getId() {
        return 12;
    }

    @Override
    public void runEffect(Location location) {
        new ParticleBuilder(location.clone().add(0.0, 1.0, 0.0), EnumParticle.SMOKE_LARGE).setVelocity(0.5f).setCount(250).play();
        location.getWorld().playSound(location, Sound.EXPLODE, 1.0f, 1.0f);
    }
}

