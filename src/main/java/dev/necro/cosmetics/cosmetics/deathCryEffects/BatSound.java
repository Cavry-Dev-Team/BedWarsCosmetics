/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.deathCryEffects;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class BatSound
extends DeathCryEffect {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzllOTlkZWVmOTE5ZGI2NmFjMmJkMjhkNjMwMjc1NmNjZDU3YzdmOGIxMmI5ZGNhOGY0MWMzZTBhMDRhYzFjYyJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Bat";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Bat Death Cry", "&7when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzllOTlkZWVmOTE5ZGI2NmFjMmJkMjhkNjMwMjc1NmNjZDU3YzdmOGIxMmI5ZGNhOGY0MWMzZTBhMDRhYzFjYyJ9fX0=");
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
        return 14;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.BAT_DEATH, 1.0f, 1.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.BAT_DEATH, 1.0f, 1.0f);
    }
}

