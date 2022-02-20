/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Color
 *  org.bukkit.FireworkEffect
 *  org.bukkit.FireworkEffect$Type
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.Item
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 *  org.bukkit.util.Vector
 */
package dev.necro.cosmetics.cosmetics.bedDestroyEffects;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.util.InstantFirework;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.MathUtil;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;

public class PresentEffect
extends BedDestroyCosmetic {
    final String present = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNlZjlhYTE0ZTg4NDc3M2VhYzEzNGE0ZWU4OTcyMDYzZjQ2NmRlNjc4MzYzY2Y3YjFhMjFhODViNyJ9fX0=";
    final List<ItemStack> presents = Arrays.asList(new ItemStack[]{SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNlZjlhYTE0ZTg4NDc3M2VhYzEzNGE0ZWU4OTcyMDYzZjQ2NmRlNjc4MzYzY2Y3YjFhMjFhODViNyJ9fX0="), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMWI2NzMwZGU3ZTViOTQxZWZjNmU4Y2JhZjU3NTVmOTQyMWEyMGRlODcxNzU5NjgyY2Q4ODhjYzRhODEyODIifX19"), SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDA4Y2U3ZGViYTU2YjcyNmE4MzJiNjExMTVjYTE2MzM2MTM1OWMzMDQzNGY3ZDVlM2MzZmFhNmZlNDA1MiJ9fX0=")});

    @Override
    public String getDisplayName() {
        return "Present";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Present Bed", "&7Destroy when you break a", "&7bed.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNmNlZjlhYTE0ZTg4NDc3M2VhYzEzNGE0ZWU4OTcyMDYzZjQ2NmRlNjc4MzYzY2Y3YjFhMjFhODViNyJ9fX0=");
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
        return 11;
    }

    @Override
    public void runEffect(final Location bedLocation) {
        new InstantFirework(FireworkEffect.builder().with(FireworkEffect.Type.BALL).trail(true).flicker(true).withColor(new Color[]{Color.GREEN, Color.RED, Color.WHITE}).build(), bedLocation);
        new BukkitRunnable(){
            int value = 11;

            public void run() {
                if (this.value <= 0) {
                    this.cancel();
                    return;
                }
                PresentEffect.this.drop(bedLocation, MathUtil.getNegative(0.1, 0.2), 0.5, MathUtil.getNegative(0.1, 0.2));
                bedLocation.getWorld().playSound(bedLocation, Sound.CHICKEN_EGG_POP, 1.0f, 0.5f);
                --this.value;
            }
        }.runTaskTimer((Plugin)Cosmetics.getInstance(), 0L, 5L);
    }

    public void drop(Location bedLocation, double x, double y, double z) {
        Item item = bedLocation.getWorld().dropItemNaturally(bedLocation, new ItemBuilder(this.presents.get(new Random().nextInt(this.presents.size()))).setDisplayName(String.valueOf(System.currentTimeMillis())).build());
        item.setPickupDelay(Integer.MAX_VALUE);
        item.setVelocity(new Vector(x, y, z));
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), ((Item)item)::remove, 80L);
    }
}

