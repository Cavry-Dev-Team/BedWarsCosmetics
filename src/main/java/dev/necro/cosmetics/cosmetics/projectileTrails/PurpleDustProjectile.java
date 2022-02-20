package dev.necro.cosmetics.cosmetics.projectileTrails;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.projectileTrails.ProjectileTrailCosmetic;
import dev.necro.cosmetics.util.ParticleBuilder;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class PurpleDustProjectile extends ProjectileTrailCosmetic {
    public String getDisplayName() {
        return "Purple Dust";
    }

    public List<String> getDescription() {
        return Arrays.asList("&7Selects the Purple Dust", "&7Projectile Trail.");
    }

    public ItemStack getIcon() {
        return new ItemStack(Material.INK_SACK, 1, (short)5);
    }

    public int getPrice() {
        return 10000;
    }

    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.RARE;
    }

    public int getId() {
        return 11;
    }

    public void runParticleEffect(Location loc) {
        ParticleBuilder.playColoredDust(loc, Color.PURPLE);
    }
}
 