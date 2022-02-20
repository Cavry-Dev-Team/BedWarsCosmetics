/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.events.player.PlayerKillEvent
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.Listener
 */
package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.events.player.PlayerKillEvent;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.deathCries.DeathCryEffect;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class DeathCryListener
implements Listener {
    @EventHandler
    public void onKill(PlayerKillEvent e) {
        PlayerData pd = Cosmetics.getPlayerData(e.getVictim());
        int id = pd.getSelectedCosmetic(CosmeticType.DEATH_CRY);
        if (id == -1) {
            return;
        }
        if (id == 0) {
            LinkedList indexes = new LinkedList();
            pd.getOwnedCosmetics().entrySet().stream().filter(m -> ((Integer)m.getKey()).equals(CosmeticType.DEATH_CRY.getId())).forEach(map -> indexes.addAll((Collection)map.getValue()));
            if (indexes.isEmpty()) {
                return;
            }
            int randIndex = (Integer)indexes.get(new Random().nextInt(indexes.size()));
            DeathCryEffect.getById(randIndex).runSound(e.getVictim().getLocation());
            return;
        }
        DeathCryEffect.getById(id).runSound(e.getVictim().getLocation());
    }
}

