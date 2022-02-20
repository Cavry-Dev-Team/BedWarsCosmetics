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

public class DramaticMessage
extends KillMessageCosmetic {
    final String texture = "eyJ0aW1lc3RhbXAiOjE1MjI3MzY3Mzg2MDQsInByb2ZpbGVJZCI6IjQxZDNhYmMyZDc0OTQwMGM5MDkwZDU0MzRkMDM4MzFiIiwicHJvZmlsZU5hbWUiOiJNZWdha2xvb24iLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2E4MmY1YWNmNWZiNjZkMDE3NWQzODNiMTM5NTNiZTk0MzBkZDlhNzM0YTYzZDAxMDdmZGIzNjE5MjVjMiJ9fX0=";

    @Override
    public String getDisplayName() {
        return "Dramatic";
    }

    @Override
    public List<String> getDescription() {
        return Arrays.asList("&7Select the Dramatic Kill Messages", "&7for in-game chat", "&7messages!");
    }

    @Override
    public ItemStack getIcon() {
        return SkullUtil.makeTextureSkull("eyJ0aW1lc3RhbXAiOjE1MjI3MzY3Mzg2MDQsInByb2ZpbGVJZCI6IjQxZDNhYmMyZDc0OTQwMGM5MDkwZDU0MzRkMDM4MzFiIiwicHJvZmlsZU5hbWUiOiJNZWdha2xvb24iLCJzaWduYXR1cmVSZXF1aXJlZCI6dHJ1ZSwidGV4dHVyZXMiOnsiU0tJTiI6eyJ1cmwiOiJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2E4MmY1YWNmNWZiNjZkMDE3NWQzODNiMTM5NTNiZTk0MzBkZDlhNzM0YTYzZDAxMDdmZGIzNjE5MjVjMiJ9fX0=");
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
        return 16;
    }

    @Override
    public String getKillMessage() {
        return "{victim} &7was tragically backstabbed by {killer}.";
    }

    @Override
    public String getVoidMessage() {
        return "{victim} &7was heartlessly let go by {killer}.";
    }

    @Override
    public String getBowMessage() {
        return "{victim} &7heart was pierced by {killer}.";
    }

    @Override
    public String getFallMessage() {
        return "{victim} &7was delivered into nothingness by {killer}.";
    }

    @Override
    public String getMinionMessage() {
        return "{victim} &7was dismembered by {killer}'s Golem.";
    }

    @Override
    public String getBedMessage() {
        return "{bed} &7was dreadfully corrupted by {destroyer}!";
    }
}

