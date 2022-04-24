package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.events.player.PlayerBedBreakEvent;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Random;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.bedDestroys.BedDestroyCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class BedDestroyListener implements Listener {
    @EventHandler
    public void onBedBreak(PlayerBedBreakEvent e) {
        Player player = e.getPlayer();
        PlayerData pd = Cosmetics.getPlayerData(player);
        int id = pd.getSelectedCosmetic(CosmeticType.BED_DESTROY);
        if (id != -1) {
            if (id == 0) {
                LinkedList<Integer> indexes = new LinkedList();
                pd.getOwnedCosmetics().entrySet().stream().filter((m) -> {
                    return ((Integer)m.getKey()).equals(CosmeticType.BED_DESTROY.getId());
                }).forEach((map) -> {
                    indexes.addAll((Collection)map.getValue());
                });
                if (!indexes.isEmpty()) {
                    int randIndex = (Integer)indexes.get((new Random()).nextInt(indexes.size()));
                    BedDestroyCosmetic.getById((Integer)indexes.get(randIndex)).runEffect(e.getVictimTeam().getBed());
                }
            } else {
                BedDestroyCosmetic.getById(id).runEffect(e.getVictimTeam().getBed());
            }
        }
    }
}
 

