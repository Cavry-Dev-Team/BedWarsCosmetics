/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  com.andrei1058.bedwars.api.arena.GameState
 *  com.andrei1058.bedwars.api.arena.IArena
 *  com.andrei1058.bedwars.api.arena.team.ITeam
 *  com.andrei1058.bedwars.api.events.gameplay.GameStateChangeEvent
 *  com.andrei1058.bedwars.shop.ShopManager
 *  com.andrei1058.bedwars.shop.quickbuy.PlayerQuickBuyCache
 *  com.andrei1058.bedwars.upgrades.UpgradesManager
 *  net.citizensnpcs.api.event.NPCRightClickEvent
 *  net.citizensnpcs.api.npc.NPC
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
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

public class ShopkeeperSkinListener
implements Listener {
    private final Random r = new Random();

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onGameStart(GameStateChangeEvent e) {
        if (e.getNewState() != GameState.playing) {
            return;
        }
        Bukkit.getScheduler().runTaskLater((Plugin)Cosmetics.getInstance(), () -> e.getArena().getTeams().forEach(this::spawnNpc), 22L);
    }

    @EventHandler
    public void onRestart(GameStateChangeEvent e) {
        if (e.getNewState() != GameState.restarting) {
            return;
        }
        Cosmetics.getNpcs(e.getArena()).stream().filter(Objects::nonNull).forEach(NPC::destroy);
        Cosmetics.removeNpcs(e.getArena());
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onShopkeeperClick(NPCRightClickEvent e) {
        Player p = e.getClicker();
        IArena a = Cosmetics.getBedWars().getArenaUtil().getArenaByPlayer(p);
        if (a == null) {
            return;
        }
        if (e.getNPC().getEntity().hasMetadata("BedwarsShop")) {
            ShopManager.shop.open(p, PlayerQuickBuyCache.getQuickBuyCache((UUID)p.getUniqueId()), true);
        } else if (e.getNPC().getEntity().hasMetadata("BedwarsUpgrades")) {
            UpgradesManager.getMenuForArena((IArena)a).open(p);
        }
    }

    private void spawnNpc(ITeam t) {
        List<Integer> owned;
        Player p;
        PlayerData pd;
        int id;
        IArena a = t.getArena();
        World w = a.getWorld();
        ShopkeeperSkinCosmetic c = t.getMembers().isEmpty() ? ShopkeeperSkinCosmetic.getById(-1) : ((id = (pd = Cosmetics.getPlayerData(p = t.getMembers().size() == 1 ? (Player)t.getMembers().get(0) : (Player)t.getMembers().get(this.r.nextInt(t.getMembers().size())))).getSelectedCosmetic(CosmeticType.SHOPKEEPER_SKIN)) == 0 ? ((owned = pd.getOwnedCosmetics(CosmeticType.SHOPKEEPER_SKIN)).isEmpty() ? ShopkeeperSkinCosmetic.getById(-1) : ShopkeeperSkinCosmetic.getById(owned.get(this.r.nextInt(owned.size())))) : ShopkeeperSkinCosmetic.getById(id));
        Arrays.asList(new Location[]{t.getShop(), t.getTeamUpgrades()}).forEach(l -> w.getNearbyEntities(l, 1.0, 3.0, 1.0).stream().filter(en -> en.getType() == EntityType.VILLAGER || en.getType() == EntityType.ARMOR_STAND).forEach(Entity::remove));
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

