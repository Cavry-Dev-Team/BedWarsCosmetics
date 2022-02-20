package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Endermite;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.Vector;

public class BedBugsEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Bed Bugs";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will release", "&7the bugs within");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.MONSTER_EGG).setData(60).build();
    }

    @Override
    public int getPrice() {
        return 100000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 14;
    }

    @Override
    public void runEffect(Location bedLocation) {
        for (int i = 0; i < 5; ++i) {
            this.spawn(bedLocation);
        }
    }

    public void spawn(Location bedLocation) {
        Endermite endermite = (Endermite)bedLocation.getWorld().spawnEntity(bedLocation, EntityType.ENDERMITE);
        endermite.setVelocity(new Vector(MathUtil.getNegative(0.0, 0.2), 0.0, MathUtil.getNegative(0.0, 0.2)));
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Endermite)endermite)::remove, 60L);
    }
}

