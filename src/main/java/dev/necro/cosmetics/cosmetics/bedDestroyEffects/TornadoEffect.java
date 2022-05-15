package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class TornadoEffect
extends BedDestroyCosmetic {
    @Override
    public String getDisplayName() {
        return "Tornado";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Breaking a bed will summon a", "&7vortex!");
    }

    @Override
    public ItemStack getIcon() {
        return new ItemBuilder(Material.STRING).addTag("id", this.getId()).build();
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 8;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        bedLocation.add(0.0D, 0.3D, 0.0D);
        (new BukkitRunnable() {
            int value = 10;
            final int maxHeight = 8;
            final int lines = 15;
            final double maxRadius = 4.0D;
            final double heightIncrement = 0.5D;
            final double radiusIncrement = 0.5D;
            double angle = 0.0D;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                } else {
                    (new ParticleBuilder(bedLocation, EnumParticle.SMOKE_NORMAL)).setCount(5).play();

                    for(int l = 0; l < 15; ++l) {
                        for(double y = 0.0D; y < 8.0D; y += 0.5D) {
                            double radius = y * 0.5D;
                            double a = Math.toRadians(24.0D * (double)l + y * 25.0D - this.angle);
                            double x = Math.cos(a) * radius;
                            double z = Math.sin(a) * radius;
                            (new ParticleBuilder(bedLocation.clone().add(x, y, z), EnumParticle.FIREWORKS_SPARK)).play();
                        }

                        ++this.angle;
                    }

                    --this.value;
                }
            }
        }).runTaskTimer(Cosmetics.getInstance(), 0L, 10L);
    }
}

