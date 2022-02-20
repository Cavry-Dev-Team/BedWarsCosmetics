/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.cosmetics.killMessages;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.util.SkullUtil;
import org.bukkit.inventory.ItemStack;

public class MemedMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0aW1lc3RhbXAiOjE1MTAyMDA5ODIwNDcsInByb2ZpbGVJZCI6IjQxZDNhYmMyZDc0OTQwMGM5MDkwZDU0MzRkMDM4MzFiIiwicHJvZmlsZU5hbWUiOiJNZWdha2xvb24iLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzFjMTUxNzBmYmU2NDNmOThjMmJhZWJmNDEzN2JlOGRhN2FlZDk2NWYyOTVhYWJhY2I1Zjg4OGM2YjE2NTViIn19fQ==";

    @Override
    public String getDisplayName() {
        return "Memed";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Memed Kill Messages", "&7for in-game chat messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0aW1lc3RhbXAiOjE1MTAyMDA5ODIwNDcsInByb2ZpbGVJZCI6IjQxZDNhYmMyZDc0OTQwMGM5MDkwZDU0MzRkMDM4MzFiIiwicHJvZmlsZU5hbWUiOiJNZWdha2xvb24iLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzFjMTUxNzBmYmU2NDNmOThjMmJhZWJmNDEzN2JlOGRhN2FlZDk2NWYyOTVhYWJhY2I1Zjg4OGM2YjE2NTViIn19fQ==");
    }

    @Override
    public int getPrice() {
        return 25000;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return CosmeticRarity.EPIC;
    }

    @Override
    public int getId() {
        return 15;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7got rekt by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7took the L to {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7got smacked by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7got roasted by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7got bamboozled by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7got memed by {destroyer}!";
    }
}

