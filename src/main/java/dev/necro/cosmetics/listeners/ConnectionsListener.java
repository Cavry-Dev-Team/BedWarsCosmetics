package dev.necro.cosmetics.listeners;

import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConnectionsListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        Bukkit.getScheduler().runTaskAsynchronously(Cosmetics.getInstance(), () -> {
           PlayerData playerData = Cosmetics.getDb().fetchData(player.getUniqueId());
           playerData.setName(player.getName());
           Cosmetics.addPlayerData(player, playerData);
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        Bukkit.getScheduler().runTaskAsynchronously(Cosmetics.getInstance(), () -> {
           Cosmetics.getDb().saveData(Cosmetics.getPlayerData(player));
        });
    }
}


