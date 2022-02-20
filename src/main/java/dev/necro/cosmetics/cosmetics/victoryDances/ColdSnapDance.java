/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.util.Cuboid;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class ColdSnapDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Cold Snap";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Chill an area around you to", "&7absolute zero.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.PACKED_ICE);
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
        return 3;
    }

    @Override
    public void runEffect(final Player player) {
        final Location loc = player.getLocation().clone();
        new BukkitRunnable(){
            int i = 1;
            final int max = 50;
            float pitch = 0.7f;

            public void run() {
                if (this.i >= 50) {
                    this.cancel();
                    return;
                }
                for (Block b : new Cuboid(loc, this.i).getBlocks()) {
                    Material mat = b.getType();
                    if (mat.equals((Object)Material.ICE) || mat.toString().contains("DOOR") || mat.equals((Object)Material.VINE) || mat.equals((Object)Material.ANVIL)) continue;
                    b.setType(Material.ICE);
                }
                player.playSound(player.getLocation(), Sound.SUCCESSFUL_HIT, 1.0f, this.pitch);
                ++this.i;
                if (this.pitch >= 2.0f) {
                    return;
                }
                this.pitch += 0.1f;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
    }
}

