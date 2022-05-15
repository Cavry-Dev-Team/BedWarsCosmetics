/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  me.clip.placeholderapi.PlaceholderAPI
 *  org.bukkit.entity.Player
 */
package dev.necro.cosmetics.api.cosmetics.killMessages;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Random;
import java.util.Set;
import java.util.logging.Level;
import me.clip.placeholderapi.PlaceholderAPI;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.entity.Player;

public abstract class KillMessageCosmetic
extends Cosmetic {
    private final Random r = new Random();
    protected boolean shoutKillBedCount = false;
    private static final Set<KillMessageCosmetic> killMessageCosmetics = new HashSet<KillMessageCosmetic>();

    public KillMessageCosmetic() {
    }

    public KillMessageCosmetic(boolean shoutKillBedCount) {
        this.shoutKillBedCount = shoutKillBedCount;
    }

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.KILL_MESSAGE;
    }

    public abstract String getKillMessage();

    public abstract String getVoidMessage();

    public abstract String getBowMessage();

    public abstract String getFallMessage();

    public abstract String getMinionMessage();

    public abstract String getBedMessage();

    public String getShoutKillBedMessage() {
        return "{victim} &7was {killer}&7's final &e#{count}&7.";
    }

    public void runPreview(Player player) {
        player.closeInventory();
        LinkedList<String> msg = new LinkedList<String>(Arrays.asList("&a\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac", "", "                              &e&l&nChat Messages:", "", this.getKillMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName())));
        if (this.shoutKillBedCount) {
            msg.add(this.getShoutKillBedMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName()).replace("{count}", Cosmetics.isPapi() ? PlaceholderAPI.setPlaceholders((Player)player, (String)"%bw1058_stats_finalkills%") : String.valueOf(this.r.nextInt(100))));
        }
        msg.addAll(Arrays.asList(this.getVoidMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName()), this.getBowMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName()), this.getKillMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName()), this.getMinionMessage().replace("{victim}", "&aPlayer").replace("{killer}", player.getDisplayName()), this.getBedMessage().replace("{bed}", "&aGreen Bed").replace("{destroyer}", player.getDisplayName()).replace("{count}", Cosmetics.isPapi() ? PlaceholderAPI.setPlaceholders((Player)player, (String)"%bw1058_stats_bedsdestroyed%") : String.valueOf(this.r.nextInt(100))), "", "&a\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac\u25ac"));
        msg.forEach(s -> player.sendMessage(TextUtil.colorize(s)));
    }

    public static void register(KillMessageCosmetic message) {
        killMessageCosmetics.add(message);
        if (!Cosmetics.isLobby()) {
            Cosmetics.getLog().log(Level.INFO, "Kill message cosmetic: " + message.getDisplayName() + " loaded.");
        }
    }

    public static KillMessageCosmetic getById(int id) {
        return killMessageCosmetics.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public boolean isShoutKillBedCount() {
        return this.shoutKillBedCount;
    }

    public static Set<KillMessageCosmetic> getKillMessageCosmetics() {
        return killMessageCosmetics;
    }
}

