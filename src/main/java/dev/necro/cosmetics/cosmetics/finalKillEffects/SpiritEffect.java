package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Wolf;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;

public class SpiritEffect
extends FinalKillCosmetic {
    @Override
    public String getDisplayName() {
        return "Spirit";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will spawn the", "&7Spirit kill effect.");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemStack(Material.SPIDER_EYE);
    }

    @Override
    public int getPrice() {
        return 75000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 28;
    }

    @Override
    public void runEffect(Location location) {
        Wolf wolf = (Wolf)location.getWorld().spawnEntity(location, EntityType.WOLF);
        BukkitScheduler var10000 = Bukkit.getScheduler();
        Cosmetics var10001 = Cosmetics.getInstance();
        Objects.requireNonNull(wolf);
        var10000.runTaskLater(var10001, wolf::remove, 120L);
    }
}

