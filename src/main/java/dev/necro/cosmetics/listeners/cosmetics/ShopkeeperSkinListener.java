package dev.necro.cosmetics.listeners.cosmetics;

import com.andrei1058.bedwars.api.arena.GameState;
import com.andrei1058.bedwars.api.arena.IArena;
import com.andrei1058.bedwars.api.arena.team.ITeam;
import com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent;
import com.andrei1058.bedwars.shop.ShopManager;
import com.andrei1058.bedwars.shop.quickbuy.PlayerQuickBuyCache;
import com.andrei1058.bedwars.upgrades.UpgradesManager;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;

import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperPlayerSkin;
import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperSkinCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.cosmetics.shopkeeperSkins.data.NPCData;
import dev.necro.cosmetics.util.CitizensUtil;
import dev.necro.cosmetics.Cosmetics;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class ShopkeeperSkinListener implements Listener {
    private final Random r = new Random();

    @EventHandler(
        priority = EventPriority.HIGHEST
    )
    public void onGameStart(GameStateChangeEvent e) {
        if (e.getNewState() == GameState.playing) {
            Bukkit.getScheduler().runTaskLater(Cosmetics.getInstance(), () -> {
                e.getArena().getTeams().forEach(this::spawnNpc);
            }, 22L);
        }
    }

    @EventHandler
    public void onRestart(GameStateChangeEvent e) {
        if (e.getNewState() == GameState.restarting) {
            Cosmetics.getNpcs(e.getArena()).stream().filter(Objects::nonNull).forEach(NPC::destroy);
            Cosmetics.removeNpcs(e.getArena());
        }
    }

    @EventHandler(
        priority = EventPriority.HIGHEST
    )
    public void onShopkeeperClick(NPCRightClickEvent e) {
        Player p = e.getClicker();
        IArena a = Cosmetics.getBedWars().getArenaUtil().getArenaByPlayer(p);
        if (a != null) {
            if (e.getNPC().getEntity().hasMetadata("BedwarsShop")) {
                ShopManager.shop.open(p, PlayerQuickBuyCache.getQuickBuyCache(p.getUniqueId()), true);
            } else if (e.getNPC().getEntity().hasMetadata("BedwarsUpgrades")) {
                UpgradesManager.getMenuForArena(a).open(p);
            }

        }
    }

    private void spawnNpc(ITeam t) {
        IArena a = t.getArena();
        World w = a.getWorld();
        ShopkeeperSkinCosmetic c;
        if (t.getMembers().isEmpty()) {
            c = ShopkeeperSkinCosmetic.getById(-1);
        } else {
            Player p;
            if (t.getMembers().size() == 1) {
                p = (Player)t.getMembers().get(0);
            } else {
                p = (Player)t.getMembers().get(this.r.nextInt(t.getMembers().size()));
            }

            PlayerData pd = Cosmetics.getPlayerData(p);
            int id = pd.getSelectedCosmetic(CosmeticType.SHOPKEEPER_SKIN);
            if (id == 0) {
                List<Integer> owned = pd.getOwnedCosmetics(CosmeticType.SHOPKEEPER_SKIN);
                if (owned.isEmpty()) {
                    c = ShopkeeperSkinCosmetic.getById(-1);
                } else {
                    c = ShopkeeperSkinCosmetic.getById((Integer)owned.get(this.r.nextInt(owned.size())));
                }
            } else {
                c = ShopkeeperSkinCosmetic.getById(id);
            }
        }

        Arrays.asList(t.getShop(), t.getTeamUpgrades()).forEach((l) -> {
            w.getNearbyEntities(l, 1.0D, 3.0D, 1.0D).stream().filter((en) -> {
                return en.getType() == EntityType.VILLAGER || en.getType() == EntityType.ARMOR_STAND;
            }).forEach(Entity::remove);
        });
        if (c instanceof ShopkeeperPlayerSkin) {
            ((ShopkeeperPlayerSkin)c).spawn(t.getShop(), t.getTeamUpgrades(), NPCData.getSkinInformation((Player)t.getMembers().get(0)));
        } else {
            c.spawn(t.getShop(), t.getTeamUpgrades());
        }

        Cosmetics.addNpc(a, c.getShop(), c.getUpgrades());
        CitizensUtil.addHolo(c.getShop(), "&bITEM SHOP");
        CitizensUtil.addHolo(c.getUpgrades(), "&bUPGRADES", a.getMaxInTeam() > 1 ? "&bTEAM" : "&bSOLO");
        CitizensUtil.addMetadata(c.getShop(), "BedwarsShop", true);
        CitizensUtil.addMetadata(c.getUpgrades(), "BedwarsUpgrades", true);
        CitizensUtil.addShopkeeperSettings(c.getShop());
        CitizensUtil.addShopkeeperSettings(c.getUpgrades());
    }
}
 

