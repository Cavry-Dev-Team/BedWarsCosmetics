/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class LightningStrike
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Lightning Strike";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will wake up", "&7Thor.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.GLASS).addTag("id", this.getId()).build();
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
        return 3;
    }

    @Override
    public void runEffect(Location bedLocation) {
        bedLocation.getWorld().strikeLightningEffect(bedLocation);
    }
}

