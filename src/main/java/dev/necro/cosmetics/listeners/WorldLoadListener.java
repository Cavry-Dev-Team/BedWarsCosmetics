/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.world.WorldLoadEvent
 */
package dev.necro.cosmetics.listeners;

import dev.necro.cosmetics.cosmetics.CosmeticsManager;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.world.WorldLoadEvent;

public class WorldLoadListener
implements Listener {
    @EventHandler
    public void onWorldLoad(WorldLoadEvent e) {
        if (Bukkit.getWorlds().size() != 1) {
            return;
        }
        CosmeticsManager.loadSprays();
    }
}

