package dev.necro.cosmetics.listeners;

import dev.necro.cosmetics.menu.Menu;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.entity.EntityTeleportEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

public class MenuListener implements Listener {
    @EventHandler
    public void onMenuClick(InventoryClickEvent e) {
        InventoryHolder holder = e.getInventory().getHolder();
        if (!(holder instanceof Menu)) {
            return;
        }
        e.setCancelled(true);
        if (e.getCurrentItem() == null || e.getCurrentItem().getType().equals((Object)Material.AIR)) {
            return;
        }
        ((Menu)holder).handleMenu(e);
    }

    @EventHandler
    public void onEndermanTeleport(EntityTeleportEvent e) {
        if (e.getEntity() instanceof Enderman) {
        e.setCancelled(true);
        }
    }
}

