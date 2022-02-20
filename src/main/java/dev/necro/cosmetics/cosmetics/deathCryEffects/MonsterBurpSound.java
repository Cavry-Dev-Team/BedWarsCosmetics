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

public class MonsterBurpSound
extends DeathCryEffect {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzg3OTM0NTY1YmY1MjJmNmY0NzI2Y2RmZTEyNzEzN2JlMTFkMzdjMzEwZGIzNGQ4YzcwMjUzMzkyYjVmZjViIn19fQ==";

    @Override
    public String getDisplayName() {
        return "Monster Burp";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Plays the Monster Burp", "&7Death Cry when you die.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzg3OTM0NTY1YmY1MjJmNmY0NzI2Y2RmZTEyNzEzN2JlMTFkMzdjMzEwZGIzNGQ4YzcwMjUzMzkyYjVmZjViIn19fQ==");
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
        return 9;
    }

    @Override
    public void runSound(Location location) {
        location.getWorld().playSound(location, Sound.ZOMBIE_DEATH, 1.0f, 0.0f);
    }

    @Override
    public void runPreview(Player player) {
        player.playSound(player.getLocation(), Sound.ZOMBIE_DEATH, 1.0f, 0.0f);
    }
}

