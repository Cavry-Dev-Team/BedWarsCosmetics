/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.BedWars$ArenaUtil
 *  com.andrei1058.bedwars.api.arena.GameState
 *  com.andrei1058.bedwars.api.arena.IArena
 *  com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent
 *  net.minecraft.server.v1_8_R3.EnumParticle
 *  org.bukkit.Location
 *  org.bukkit.Sound
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.ItemFrame
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.hanging.HangingBreakEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.metadata.FixedMetadataValue
 *  org.bukkit.metadata.MetadataValue
 *  org.bukkit.plugin.Plugin
 */
package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.BedWars;
import com.andrei1058.bedwars.api.arena.GameState;
import com.andrei1058.bedwars.api.arena.IArena;
import com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.spray.SprayCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.util.ParticleBuilder;
import dev.necro.cosmetics.util.TextUtil;
import dev.necro.cosmetics.Cosmetics;
import net.minecraft.server.v1_8_R3.EnumParticle;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.hanging.HangingBreakEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;

public class SprayListener
implements Listener {
    private final HashMap<Player, Long> cooldownMap = new HashMap();

    @EventHandler
    public void onSpray(PlayerInteractEntityEvent e) {
        if (!(e.getRightClicked() instanceof ItemFrame)) {
            return;
        }
        Player player = e.getPlayer();
        if (Cosmetics.isLobby()) {
            return;
        }
        BedWars.ArenaUtil au = Cosmetics.getBedWars().getArenaUtil();
        if (!au.isPlaying(player)) {
            return;
        }
        if (au.getArenaByPlayer(player).isSpectator(player.getUniqueId())) {
            return;
        }
        PlayerData pd = Cosmetics.getPlayerData(player);
        e.setCancelled(true);
        if (this.cooldownMap.containsKey((Object)player) && System.currentTimeMillis() < this.cooldownMap.get((Object)player)) {
            player.sendMessage(TextUtil.colorize("&cYou must wait 2 seconds between spray uses!"));
            player.playSound(player.getLocation(), Sound.VILLAGER_NO, 1.0f, 1.0f);
            return;
        }
        this.cooldownMap.put(player, System.currentTimeMillis() + 2000L);
        ItemFrame frame = (ItemFrame)e.getRightClicked();
        int id = pd.getSelectedCosmetic(CosmeticType.SPRAY);
        if (id == 0) {
            LinkedList indexes = new LinkedList();
            pd.getOwnedCosmetics().entrySet().stream().filter(m -> ((Integer)m.getKey()).equals(CosmeticType.SPRAY.getId())).forEach(map -> indexes.addAll((Collection)map.getValue()));
            if (indexes.isEmpty()) {
                return;
            }
            int randIndex = (Integer)indexes.get(new Random().nextInt(indexes.size()));
            frame.setItem(SprayCosmetic.getById(randIndex).getMap());
            return;
        }
        frame.setItem(SprayCosmetic.getById(id).getMap());
        player.playSound(frame.getLocation(), Sound.SILVERFISH_HIT, 1.0f, 1.0f);
        new ParticleBuilder(frame.getLocation(), EnumParticle.SPELL_MOB).setVelocity(1.0f).setCount(10).play();
        frame.getNearbyEntities(3.0, 3.0, 3.0).stream().filter(en -> en.getType() == EntityType.ARMOR_STAND && en.hasMetadata("SprayHologram")).forEach(Entity::remove);
    }

    @EventHandler
    public void onFrameBrake(HangingBreakEvent e) {
        e.setCancelled(true);
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onStart(GameStateChangeEvent e) {
        if (e.getNewState() != GameState.playing) {
            return;
        }
        IArena a = e.getArena();
        a.getWorld().getEntities().stream().filter(en -> en.getType() == EntityType.ITEM_FRAME).forEach(en -> {
            ItemFrame itf = (ItemFrame)en;
            Location l = itf.getLocation().clone().subtract(0.0, 2.75, 0.0);
            if (itf.getFacing().getModX() != 0) {
                l.add(itf.getFacing().getModX() == -1 ? -0.1 : 0.1, 0.0, 0.0);
            } else if (itf.getFacing().getModZ() != 0) {
                l.add(0.0, 0.0, itf.getFacing().getModZ() == -1 ? -0.1 : 0.1);
            }
            Cosmetics.getSprayHologramHandler().add(a, this.spawnArmorStand(l));
        });
        Cosmetics.getSprayHologramHandler().add(a);
    }

    private ArmorStand spawnArmorStand(Location l) {
        ArmorStand as = (ArmorStand)l.getWorld().spawn(l, ArmorStand.class);
        as.setCustomName(TextUtil.colorize("&eClick!"));
        as.setGravity(false);
        as.setCanPickupItems(false);
        as.setCustomNameVisible(true);
        as.setVisible(false);
        as.setRemoveWhenFarAway(true);
        as.setMetadata("SprayHologram", (MetadataValue)new FixedMetadataValue((Plugin)Cosmetics.getInstance(), (Object)true));
        return as;
    }
}

