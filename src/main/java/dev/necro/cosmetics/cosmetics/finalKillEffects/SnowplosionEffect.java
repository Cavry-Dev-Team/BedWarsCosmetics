package dev.necro.cosmetics.cosmetics.finalKillEffects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.util.MathUtil;
import dev.necro.cosmetics.util.ParticleBuilder;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class SnowplosionEffect extends FinalKillCosmetic {
    public String getDisplayName() {
        return "Snowplosion";
    }

    public List<String> getDescription() {
        return Arrays.asList("&7Killing an enemy will make them", "&7explode into snowballs,", "&7splattering snow everywhere.");
    }

    public ItemStack getIcon() {
        return new ItemStack(Material.SNOW);
    }

    public int getPrice() {
        return 100000;
    }

    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    public int getId() {
        return 38;
    }

    public void runEffect(Location location) {
        location.add(0.0D, 1.5D, 0.0D);
        final List<Item> snowballs = new ArrayList();
        final List<Block> blocks = new ArrayList();

        for(int i = 0; i < 75; ++i) {
            Item snowball = location.getWorld().dropItemNaturally(location, new ItemStack(Material.SNOW_BALL));
            snowball.setPickupDelay(Integer.MAX_VALUE);
            snowball.setVelocity(new Vector(MathUtil.getNegative(0.0D, 0.5D), MathUtil.getRandom(0.0D, 0.7D), MathUtil.getNegative(0.0D, 0.5D)));
            snowballs.add(snowball);
        }

        (new BukkitRunnable() {
            public void run() {
                if (snowballs.stream().allMatch(Entity::isDead)) {
                    this.cancel();
                    snowballs.clear();
                } else {
                    snowballs.forEach((s) -> {
                        if (!s.isDead() && s.isOnGround()) {
                            s.remove();
                            Block block = s.getLocation().getBlock();
                            if (block.getType().equals(Material.AIR)) {
                                block.setType(Material.SNOW);
                                blocks.add(block);
                            }
                        }

                    });
                }
            }
        }).runTaskTimer(Cosmetics.getInstance(), 0L, 1L);
        Bukkit.getScheduler().runTaskLater(Cosmetics.getInstance(), () -> {
            location.getWorld().playSound(location, Sound.DIG_SNOW, 1.0F, 1.0F);
            blocks.forEach((b) -> {
                (new ParticleBuilder(b.getLocation(), EnumParticle.FIREWORKS_SPARK)).setCount(2).setVelocity(0.1F).play();
                b.setType(Material.AIR);
            });
        }, 80L);
    }
}
