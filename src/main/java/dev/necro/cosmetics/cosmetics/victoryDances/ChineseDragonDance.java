/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Wither
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package dev.necro.cosmetics.cosmetics.victoryDances;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

@Deprecated
public class ChineseDragonDance
extends VictoryDanceCosmetic {
    final String texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZkYTZjOTE0NDA0YmVkMjFiZDRjZmZiMDQ5YjkyN2VlZDBmODg3NjA5ZTRkMWY0ZTQ5NzYxZWI4OTFjNjhkOTIifX19";

    @Override
    public String getDisplayName() {
        return "Chinese Dragon";
    }

    @Override
    public List<String> getDescription() {
        return Collections.singletonList("&7Spawn a chines dragon.");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZkYTZjOTE0NDA0YmVkMjFiZDRjZmZiMDQ5YjkyN2VlZDBmODg3NjA5ZTRkMWY0ZTQ5NzYxZWI4OTFjNjhkOTIifX19");
    }

    @Override
    public int getPrice() {
        return 75000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.LEGENDARY;
    }

    @Override
    public int getId() {
        return 18;
    }

    @Override
    public void runEffect(Player player) {
        Location location = player.getLocation();
        Wither w = (Wither)location.getWorld().spawn(location, Wither.class);
        w.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 2, false, false));
        w.setPassenger((Entity)player);
        ArrayList<ArmorStand> armorStands = new ArrayList<ArmorStand>();
        for (int i = 0; i < 20; ++i) {
            ArmorStand as = (ArmorStand)player.getWorld().spawn(location, ArmorStand.class);
            as.setBasePlate(false);
            as.setVisible(false);
            as.setGravity(true);
            as.setHelmet(this.getIcon());
            as.setCustomNameVisible(false);
            armorStands.add(as);
            if (armorStands.size() == 1) {
                w.setPassenger((Entity)as);
                continue;
            }
            ((ArmorStand)armorStands.get(i - 1)).setPassenger((Entity)as);
        }
    }
}

