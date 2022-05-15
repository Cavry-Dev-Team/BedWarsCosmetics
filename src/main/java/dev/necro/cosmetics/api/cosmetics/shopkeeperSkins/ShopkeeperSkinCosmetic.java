/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.citizensnpcs.api.npc.NPC
 *  org.bukkit.Location
 */
package dev.necro.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.LinkedList;
import java.util.logging.Level;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

public abstract class ShopkeeperSkinCosmetic
extends Cosmetic {
    private static final LinkedList<ShopkeeperSkinCosmetic> shopkeeperSkins = new LinkedList();

    @Override
    public CosmeticType getCosmeticType() {
        return CosmeticType.SHOPKEEPER_SKIN;
    }

    public abstract void spawn(Location var1, Location var2);

    public abstract NPC getShop();

    public abstract NPC getUpgrades();

    public static void register(ShopkeeperSkinCosmetic skin) {
        shopkeeperSkins.add(skin);
        if (!Cosmetics.isLobby()) {
            Cosmetics.getLog().log(Level.INFO, "Shopkeeper Skin: " + skin.getDisplayName() + " loaded.");
        }
    }

    public static ShopkeeperSkinCosmetic getById(int id) {
        return shopkeeperSkins.stream().filter(effect -> effect.getId() == id).findFirst().orElse(null);
    }

    public static LinkedList<ShopkeeperSkinCosmetic> getShopkeeperSkins() {
        return shopkeeperSkins;
    }
}

