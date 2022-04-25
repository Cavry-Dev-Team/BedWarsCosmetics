package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.BedWars;
import com.andrei1058.bedwars.api.arena.GameState;
import com.andrei1058.bedwars.api.arena.IArena;
import com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent;
import com.andrei1058.bedwars.api.BedWars.ArenaUtil;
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

public class SprayListener implements Listener {
    private final HashMap<Player, Long> cooldownMap = new HashMap<>();

    @EventHandler
    public void onSpray(PlayerInteractEntityEvent e) {
        if (e.getRightClicked() instanceof ItemFrame) {
            Player player = e.getPlayer();
            if (!Cosmetics.isLobby()) {
                ArenaUtil au = Cosmetics.getBedWars().getArenaUtil();
                if (au.isPlaying(player)) {
                    if (!au.getArenaByPlayer(player).isSpectator(player.getUniqueId())) {
                        PlayerData pd = Cosmetics.getPlayerData(player);
                        e.setCancelled(true);
                        if (this.cooldownMap.containsKey(player) && System.currentTimeMillis() < (Long)this.cooldownMap.get(player)) {
                            player.sendMessage(TextUtil.colorize("&cYou must wait 2 seconds between spray uses!"));
                            player.playSound(player.getLocation(), Sound.VILLAGER_NO, 1.0F, 1.0F);
                        } else {
                            this.cooldownMap.put(player, System.currentTimeMillis() + 2000L);
                            ItemFrame frame = (ItemFrame)e.getRightClicked();
                            int id = pd.getSelectedCosmetic(CosmeticType.SPRAY);
                            if (id == 0) {
                                LinkedList<Integer> indexes = new LinkedList();
                                pd.getOwnedCosmetics().entrySet().stream().filter((m) -> {
                                    return ((Integer)m.getKey()).equals(CosmeticType.SPRAY.getId());
                                }).forEach((map) -> {
                                    indexes.addAll((Collection)map.getValue());
                                });
                                if (!indexes.isEmpty()) {
                                    int randIndex = (Integer)indexes.get((new Random()).nextInt(indexes.size()));
                                    frame.setItem(SprayCosmetic.getById(randIndex).getMap());
                                }
                            } else {
                                frame.setItem(SprayCosmetic.getById(id).getMap());
                                player.playSound(frame.getLocation(), Sound.SILVERFISH_HIT, 1.0F, 1.0F);
                                (new ParticleBuilder(frame.getLocation(), EnumParticle.SPELL_MOB)).setVelocity(1.0F).setCount(10).play();
                                frame.getNearbyEntities(3.0D, 3.0D, 3.0D).stream().filter((en) -> {
                                    return en.getType() == EntityType.ARMOR_STAND && en.hasMetadata("SprayHologram");
                                }).forEach(Entity::remove);
                            }
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onFrameBrake(HangingBreakEvent e) {
        e.setCancelled(true);
    }

    @EventHandler(
        priority = EventPriority.LOWEST
    )
    public void onStart(GameStateChangeEvent e) {
        if (e.getNewState() == GameState.playing) {
            IArena a = e.getArena();
            a.getWorld().getEntities().stream().filter((en) -> {
                return en.getType() == EntityType.ITEM_FRAME;
            }).forEach((en) -> {
                ItemFrame itf = (ItemFrame)en;
                Location l = itf.getLocation().clone().subtract(0.0D, 2.75D, 0.0D);
                if (itf.getFacing().getModX() != 0) {
                    l.add(itf.getFacing().getModX() == -1 ? -0.1D : 0.1D, 0.0D, 0.0D);
                } else if (itf.getFacing().getModZ() != 0) {
                    l.add(0.0D, 0.0D, itf.getFacing().getModZ() == -1 ? -0.1D : 0.1D);
                }

                Cosmetics.getSprayHologramHandler().add(a, this.spawnArmorStand(l));
            });
            Cosmetics.getSprayHologramHandler().add(a);
        }
    }

    private ArmorStand spawnArmorStand(Location l) {
        ArmorStand as = (ArmorStand)l.getWorld().spawn(l, ArmorStand.class);
        as.setCustomName(TextUtil.colorize("&eClick!"));
        as.setGravity(false);
        as.setCanPickupItems(false);
        as.setCustomNameVisible(true);
        as.setVisible(false);
        as.setRemoveWhenFarAway(true);
        as.setMetadata("SprayHologram", new FixedMetadataValue(Cosmetics.getInstance(), true));
        return as;
    }
}
 