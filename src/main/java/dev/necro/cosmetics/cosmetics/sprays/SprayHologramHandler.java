/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.arena.IArena
 *  org.bukkit.entity.ArmorStand
 *  org.bukkit.entity.Entity
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.scheduler.BukkitRunnable
 */
package dev.necro.cosmetics.cosmetics.sprays;

import com.andrei1058.bedwars.api.arena.IArena;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

public class SprayHologramHandler
extends BukkitRunnable {
    private static final HashMap<IArena, List<ArmorStand>> sprayHoloMap = new HashMap();
    private static final HashMap<IArena, Long> arenaMap = new HashMap();

    public void run() {
        for (Map.Entry<IArena, Long> m : arenaMap.entrySet()) {
            if (m.getValue() > System.currentTimeMillis() || !sprayHoloMap.containsKey((Object)m.getKey())) continue;
            sprayHoloMap.get((Object)m.getKey()).forEach(Entity::remove);
            sprayHoloMap.remove((Object)m.getKey());
        }
    }

    public void add(IArena a, ArmorStand as) {
        if (!sprayHoloMap.containsKey((Object)a)) {
            sprayHoloMap.put(a, new ArrayList());
        }
        if (as == null) {
            return;
        }
        sprayHoloMap.get((Object)a).add(as);
    }

    public void add(IArena a) {
        arenaMap.put(a, System.currentTimeMillis() + 60000L);
    }

    public void start(Plugin p) {
        this.runTaskTimer(p, 0L, 20L);
    }
}

