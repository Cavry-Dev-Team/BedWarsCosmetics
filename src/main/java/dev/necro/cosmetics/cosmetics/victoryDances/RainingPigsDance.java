/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.arena.IArena
 *  com.andrei1058.bedwars.api.configuration.ConfigManager
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Pig
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import com.andrei1058.bedwars.api.arena.IArena;
import com.andrei1058.bedwars.api.configuration.ConfigManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.util.Cuboid;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Pig;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class RainingPigsDance
extends VictoryDanceCosmetic {
    @Override
    public String getDisplayName() {
        return "Raining Pigs";
    }

    @Override
    public List<String> getDescription() {
        return Collections.singletonList("&7The sky will rain with pigs.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.CARROT_STICK);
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
        return 9;
    }

    @Override
    public void runEffect(Player player) {
        if (!Cosmetics.getBedWars().getArenaUtil().isPlaying(player)) {
            return;
        }
        IArena arena = Cosmetics.getBedWars().getArenaUtil().getArenaByPlayer(player);
        final ArrayList<Cuboid> cuboids = new ArrayList<Cuboid>();
        ConfigManager cm = arena.getConfig();
        for (String p : cm.getYml().getConfigurationSection("Team").getKeys(false)) {
            Location location = cm.getArenaLoc("Team." + p + ".Spawn");
            int radius = cm.getInt("island-radius");
            Cuboid cuboid = new Cuboid(location, radius);
            cuboids.add(cuboid);
        }
        for (String p : cm.getYml().getConfigurationSection("generator").getKeys(false)) {
            List locations = cm.getArenaLocations("generator." + p);
            locations.forEach(loc -> cuboids.add(new Cuboid((Location)loc, 30)));
        }
        new BukkitRunnable(){
            int time = 10;

            public void run() {
                if (this.time <= 0) {
                    this.cancel();
                    return;
                }
                cuboids.forEach(c -> RainingPigsDance.this.dropAnvils((Cuboid)c));
                --this.time;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 40L);
    }

    public void dropAnvils(Cuboid cuboid) {
        for (Block block : cuboid.getCachedBlocks()) {
            if (new Random().nextInt(400) != 0) continue;
            Location location = block.getLocation().clone().add(0.0, 30.0, 0.0);
            Pig pig = (Pig)location.getWorld().spawn(location, Pig.class);
            pig.setSaddle(true);
            if (new Random().nextInt(10) != 0) continue;
            pig.setBaby();
        }
    }
}

