package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.arena.IArena;
import com.andrei1058.bedwars.api.events.player.PlayerBedBreakEvent;
import com.andrei1058.bedwars.api.events.player.PlayerKillEvent;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.util.TextUtil;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class KillMessagesListener implements Listener {
    @EventHandler
    public void onPlayerKill(PlayerKillEvent e) {
        if (e.getKiller() != null) {
            if (e.getVictim() != null) {
                if (!e.getKiller().equals(e.getVictim())) {
                    IArena a = e.getArena();
                    PlayerData pd = Cosmetics.getPlayerData(e.getKiller());
                    int selected = pd.getSelectedCosmetic(CosmeticType.KILL_MESSAGE);
                    if (selected != -1) {
                        KillMessageCosmetic km;
                        if (selected == 0) {
                            if (pd.getOwnedCosmetics(CosmeticType.KILL_MESSAGE).isEmpty()) {
                                return;
                            }

                            km = KillMessageCosmetic.getById((Integer)pd.getOwnedCosmetics(CosmeticType.KILL_MESSAGE).get((new Random()).nextInt(pd.getOwnedCosmetics().size())));
                        } else {
                            km = KillMessageCosmetic.getById(selected);
                        }

                        String message = null;
                        switch(e.getCause()) {
                        case PVP:
                        case PVP_FINAL_KILL:
                            message = km.getKillMessage();
                            break;
                        case VOID:
                        case VOID_FINAL_KILL:
                            message = km.getVoidMessage();
                            break;
                        case PLAYER_SHOOT:
                        case PLAYER_SHOOT_FINAL_KILL:
                            message = km.getBowMessage();
                            break;
                        case PLAYER_PUSH:
                        case PLAYER_PUSH_FINAL:
                            message = km.getFallMessage();
                            break;
                        case IRON_GOLEM:
                        case IRON_GOLEM_FINAL_KILL:
                            message = km.getMinionMessage();
                        }

                        if (message != null) {
                            if (km.isShoutKillBedCount() && e.getCause().isFinalKill()) {
                                message = km.getShoutKillBedMessage().replace("{count}", String.valueOf(Cosmetics.getBedWars().getStatsUtil().getPlayerFinalKills(e.getKiller().getUniqueId())));
                            }

                            message = message.replace("{killer}", this.getName(a, e.getKiller())).replace("{victim}", this.getName(a, e.getVictim()));
                            if (e.getCause().isFinalKill()) {
                                message = message + " &b&lFINAL KILL!";
                            }

                            e.setMessage((player) -> {
                                return TextUtil.colorize(message);
                            });
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onBed(PlayerBedBreakEvent e) {
        if (e.getPlayer() != null) {
            IArena a = e.getArena();
            PlayerData pd = Cosmetics.getPlayerData(e.getPlayer());
            int selected = pd.getSelectedCosmetic(CosmeticType.KILL_MESSAGE);
            if (selected != -1) {
                KillMessageCosmetic km;
                if (selected == 0) {
                    if (pd.getOwnedCosmetics(CosmeticType.KILL_MESSAGE).isEmpty()) {
                        return;
                    }

                    km = KillMessageCosmetic.getById((Integer)pd.getOwnedCosmetics(CosmeticType.KILL_MESSAGE).get((new Random()).nextInt(pd.getOwnedCosmetics().size())));
                } else {
                    km = KillMessageCosmetic.getById(selected);
                }

                e.setMessage((player) -> {
                    String message = km.getBedMessage().replace("{destroyer}", this.getName(a, e.getPlayer())).replace("{count}", String.valueOf(Cosmetics.getBedWars().getStatsUtil().getPlayerBedsDestroyed(e.getPlayer().getUniqueId())));
                    message = "\n&f&lBED DESTRUCTION > " + message;
                    return e.getVictimTeam().isMember(player) ? TextUtil.colorize(message.replace("{bed}", "&7Your Bed")) : TextUtil.colorize(message.replace("{bed}", e.getVictimTeam().getColor().chat() + e.getVictimTeam().getName() + " Bed"));
                });
                Bukkit.getScheduler().runTaskLater(Cosmetics.getInstance(), () -> {
                    a.getPlayers().forEach((p) -> {
                        p.sendMessage(" ");
                    });
                    a.getSpectators().forEach((p) -> {
                        p.sendMessage(" ");
                    });
                }, 1L);
            }
        }
    }

    private String getName(IArena a, Player p) {
        return a.getTeam(p).getColor().chat() + p.getName();
    }
}
 