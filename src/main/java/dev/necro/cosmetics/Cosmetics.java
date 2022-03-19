package dev.necro.cosmetics;

import com.andrei1058.bedwars.api.BedWars;
import com.andrei1058.bedwars.api.arena.IArena;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Logger;

import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.commands.CosmeticsCommand;
import dev.necro.cosmetics.cosmetics.CosmeticsManager;
import dev.necro.cosmetics.cosmetics.projectileTrails.tasks.ProjectileParticleHandler;
import dev.necro.cosmetics.cosmetics.sprays.SprayHologramHandler;
import dev.necro.cosmetics.database.Database;
import dev.necro.cosmetics.listeners.ConnectionsListener;
import dev.necro.cosmetics.listeners.MenuListener;
import dev.necro.cosmetics.listeners.WorldLoadListener;
import dev.necro.cosmetics.support.placeholderapi.CosmeticsExpansion;
import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.listeners.cosmetics.BedDestroyListener;
import dev.necro.cosmetics.listeners.cosmetics.DeathCryListener;
import dev.necro.cosmetics.listeners.cosmetics.FinalKillListener;
import dev.necro.cosmetics.listeners.cosmetics.KillMessagesListener;
import dev.necro.cosmetics.listeners.cosmetics.ProjectileTrailListener;
import dev.necro.cosmetics.listeners.cosmetics.ShopkeeperSkinListener;
import dev.necro.cosmetics.listeners.cosmetics.SprayListener;
import dev.necro.cosmetics.listeners.cosmetics.VictoryDanceListener;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandExecutor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class Cosmetics extends JavaPlugin {
    private static Cosmetics instance;
    private static Logger log;
    private static BedWars bedWars;
    private static Database db;
    private static VaultSupport vaultSupport;
    private static boolean isLobby;
    private static boolean isPapi;
    private static NPCRegistry NPCRegistry;
    private static final HashMap<Player, PlayerData> playerDataMap;
    private static final HashMap<IArena, List<NPC>> npcMap;
    private static ProjectileParticleHandler projectileHandler;
    private static SprayHologramHandler sprayHologramHandler;

    public void onEnable() {
        instance = this;
        log = this.getLogger();
        vaultSupport = new VaultSupport(this);
        this.getCommand("cosmetics").setExecutor((CommandExecutor)new CosmeticsCommand());
        this.saveDefaultConfig();
        isLobby = this.getConfig().getBoolean("lobby-server");
        db = new Database();
        if (db.connect()) {
            this.getLogger().info("MySQL database successfully connected!");
            db.init();
        } else {
            this.getLogger().info("Can't connect to MySQL database, this add-on now will disable.");
            this.setEnabled(false);
        }
        Arrays.asList(new ConnectionsListener(), new MenuListener(), new WorldLoadListener(), new onEndermanTeleport()).forEach(l -> Bukkit.getPluginManager().registerEvents(l, (Plugin)this));
        if (!Cosmetics.isLobby()) {
            bedWars = (BedWars)Bukkit.getServicesManager().getRegistration(BedWars.class).getProvider();
            Arrays.asList(new BedDestroyListener(), new FinalKillListener(), new VictoryDanceListener(), new SprayListener(), new DeathCryListener(), new KillMessagesListener(), new ProjectileTrailListener(), new ShopkeeperSkinListener()).forEach(l -> Bukkit.getPluginManager().registerEvents(l, (Plugin)this));
        }
        NPCRegistry = CitizensAPI.getNPCRegistry();
        projectileHandler = new ProjectileParticleHandler();
        projectileHandler.start((Plugin)this);
        sprayHologramHandler = new SprayHologramHandler();
        sprayHologramHandler.start((Plugin)this);
        CosmeticsManager.loadCosmetics();
        boolean bl = isPapi = Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
        if (isPapi) {
            new CosmeticsExpansion().register();
        }
    }

    public void onDisable() {
        Bukkit.getScheduler().cancelTasks((Plugin)this);
        npcMap.clear();
        playerDataMap.clear();
    }

    public static PlayerData getPlayerData(Player player) {
        return playerDataMap.getOrDefault((Object)player, new PlayerData(player.getUniqueId()));
    }

    public static void addPlayerData(Player player, PlayerData playerData) {
        playerDataMap.put(player, playerData);
    }

    public static void removePlayerData(Player player) {
        playerDataMap.remove((Object)player);
    }

    public static List<NPC> getNpcs(IArena a) {
        return npcMap.getOrDefault((Object)a, Collections.emptyList());
    }

    public static void addNpc(IArena a, NPC ... npc) {
        if (!npcMap.containsKey((Object)a)) {
            npcMap.put(a, new ArrayList());
        }
        npcMap.get((Object)a).addAll(Arrays.asList(npc));
    }

    public static void removeNpcs(IArena a) {
        npcMap.remove((Object)a);
    }

    public static Cosmetics getInstance() {
        return instance;
    }

    public static Logger getLog() {
        return log;
    }

    public static BedWars getBedWars() {
        return bedWars;
    }

    public static Database getDb() {
        return db;
    }

    public static VaultSupport getVaultSupport() {
        return vaultSupport;
    }

    public static boolean isLobby() {
        return isLobby;
    }

    public static boolean isPapi() {
        return isPapi;
    }

    public static NPCRegistry getNPCRegistry() {
        return NPCRegistry;
    }

    public static ProjectileParticleHandler getProjectileHandler() {
        return projectileHandler;
    }

    public static SprayHologramHandler getSprayHologramHandler() {
        return sprayHologramHandler;
    }

    static {
        isLobby = false;
        isPapi = false;
        playerDataMap = new HashMap();
        npcMap = new HashMap();
    }
}

