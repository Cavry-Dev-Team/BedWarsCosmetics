/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.events.gameplay.GameEndEvent
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Wither
 *  org.bukkit.entity.WitherSkull
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityTargetLivingEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.projectiles.ProjectileSource
 *  org.spigotmc.event.entity.EntityDismountEvent
 */
package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.events.gameplay.GameEndEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.victoryDances.VictoryDanceCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.cosmetics.victoryDances.ToyStickDance;
import dev.necro.cosmetics.util.Cuboid;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.entity.Wither;
import org.bukkit.entity.WitherSkull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.projectiles.ProjectileSource;
import org.spigotmc.event.entity.EntityDismountEvent;

public class VictoryDanceListener
implements Listener {
    private List<UUID> players = new ArrayList<UUID>();

    @EventHandler
    public void onWin(GameEndEvent e) {
        for (UUID aliveWinner : e.getAliveWinners()) {
            PlayerData pd = Cosmetics.getPlayerData(Bukkit.getPlayer((UUID)aliveWinner));
            int id = pd.getSelectedCosmetic(CosmeticType.VICTORY_DANCE);
            if (id == -1) continue;
            if (id == 0) {
                LinkedList indexes = new LinkedList();
                pd.getOwnedCosmetics().entrySet().stream().filter(m -> ((Integer)m.getKey()).equals(CosmeticType.VICTORY_DANCE.getId())).forEach(map -> indexes.addAll((Collection)map.getValue()));
                if (indexes.isEmpty()) {
                    return;
                }
                int randIndex = (Integer)indexes.get(new Random().nextInt(indexes.size()));
                VictoryDanceCosmetic.getById((Integer)indexes.get(randIndex)).runEffect(Bukkit.getPlayer((UUID)aliveWinner));
                return;
            }
            VictoryDanceCosmetic.getById(id).runEffect(Bukkit.getPlayer((UUID)aliveWinner));
            this.players.add(aliveWinner);
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent e) {
        switch (e.getEntity().getType()) {
            case PLAYER: {
                if (e.getEntity().getVehicle() == null) break;
                if (e.getEntity().getVehicle().getType() == EntityType.WITHER) {
                    e.setCancelled(true);
                }
                if (!this.players.contains(e.getEntity().getUniqueId())) break;
                e.setCancelled(true);
                break;
            }
            case ENDER_DRAGON: 
            case WITHER: 
            case GHAST: 
            case PIG: {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onDismount(EntityDismountEvent e) {
        if (!e.getEntity().getType().equals((Object)EntityType.PLAYER)) {
            return;
        }
        switch (e.getDismounted().getType()) {
            case ENDER_DRAGON: 
            case WITHER: 
            case GHAST: {
                Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> e.getDismounted().setPassenger(e.getEntity()), 1L);
            }
        }
    }

    @EventHandler
    public void onWitherShoot(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if (player.getVehicle() instanceof Wither) {
            WitherSkull witherSkull = (WitherSkull)player.getWorld().spawn(player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().normalize().multiply(2)), WitherSkull.class);
            witherSkull.setShooter((ProjectileSource)player);
            witherSkull.setVelocity(player.getEyeLocation().clone().getDirection().normalize().multiply(3));
        }
    }

    @EventHandler
    public void onTarget(EntityTargetLivingEntityEvent e) {
        if (e.getEntity() instanceof Wither) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onToyStick(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if (!e.getAction().equals((Object)Action.LEFT_CLICK_BLOCK) && !e.getAction().equals((Object)Action.RIGHT_CLICK_BLOCK)) {
            return;
        }
        if (player.getItemInHand() == null) {
            return;
        }
        if (player.getItemInHand().getType().equals((Object)Material.AIR)) {
            return;
        }
        if (!ItemBuilder.getTag(player.getItemInHand(), "data").equals("ToyStickDance")) {
            return;
        }
        Cuboid cuboid = new Cuboid(e.getClickedBlock().getLocation(), 3);
        cuboid.getCachedBlocks().forEach(ToyStickDance::animateBlock);
        player.setVelocity(player.getLocation().getDirection().setY(7).multiply(2));
        player.getWorld().createExplosion(e.getClickedBlock().getLocation(), 0.0f, false);
    }
}

