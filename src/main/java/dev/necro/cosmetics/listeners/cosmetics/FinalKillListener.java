/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.events.player.PlayerKillEvent
 *  org.bukkit.entity.TNTPrimed
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityExplodeEvent
 */
package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.events.player.PlayerKillEvent;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.finalKill.FinalKillCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityExplodeEvent;

public class FinalKillListener
implements Listener {
    @EventHandler
    public void onFinalKill(PlayerKillEvent e) {
        if (!e.getCause().isFinalKill()) {
            return;
        }
        PlayerData pd = Cosmetics.getPlayerData(e.getKiller());
        int id = pd.getSelectedCosmetic(CosmeticType.FINAL_KILL);
        if (id == -1) {
            return;
        }
        if (id == 0) {
            LinkedList indexes = new LinkedList();
            pd.getOwnedCosmetics().entrySet().stream().filter(m -> ((Integer)m.getKey()).equals(CosmeticType.FINAL_KILL.getId())).forEach(map -> indexes.addAll((Collection)map.getValue()));
            if (indexes.isEmpty()) {
                return;
            }
            int randIndex = (Integer)indexes.get(new Random().nextInt(indexes.size()));
            FinalKillCosmetic.getById((Integer)indexes.get(randIndex)).runEffect(e.getVictim().getLocation());
            return;
        }
        FinalKillCosmetic.getById(id).runEffect(e.getVictim().getLocation());
    }

    @EventHandler
    public void onExplode(EntityExplodeEvent e) {
        if (!(e.getEntity() instanceof TNTPrimed)) {
            return;
        }
        if (!e.getEntity().hasMetadata("FinalKillEffect")) {
            return;
        }
        e.setCancelled(true);
    }
}

