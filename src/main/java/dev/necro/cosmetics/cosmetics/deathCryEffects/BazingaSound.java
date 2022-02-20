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

public class BazingaSound
extends DeathCryEffect {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2E4NjQ1MDVkNDVlZjQ4YzU3YTUzZjNkZmVhNzcwZDQ0ZjExMmU0NmJhYTVhNWQ5MzI0ZDJiYjRkYjg4In19fQ==";

    @Override
    public String getDisplayName() {
        return "Bazinga";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Bazinga Death Cry", "&7when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2E4NjQ1MDVkNDVlZjQ4YzU3YTUzZjNkZmVhNzcwZDQ0ZjExMmU0NmJhYTVhNWQ5MzI0ZDJiYjRkYjg4In19fQ==");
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
        return 1;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.BLAZE_DEATH, 1.0f, 2.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.BLAZE_DEATH, 1.0f, 2.0f);
    }
}

