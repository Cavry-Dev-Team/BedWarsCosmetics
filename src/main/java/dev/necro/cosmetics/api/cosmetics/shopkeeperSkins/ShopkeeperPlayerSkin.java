/*
 * Decompiled with CFR 0.150.
 * 
 * Could not load the following classes:
 *  net.citizensnpcs.api.npc.NPC
 *  org.bukkit.Location
 *  org.bukkit.entity.EntityType
 *  org.bukkit.inventory.ItemStack
 */
package dev.necro.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.util.CitizensUtil;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public class ShopkeeperPlayerSkin
extends ShopkeeperSkinCosmetic {
    private final String displayName;
    private final List<String> description;
    private final ItemStack icon;
    private final int price;
    private final CosmeticRarity cosmeticRarity;
    private final int id;
    private NPC shop;
    private NPC upgrades;

    public ShopkeeperPlayerSkin(String displayName, List<String> description, ItemStack icon, int price, CosmeticRarity cosmeticRarity, int id) {
        this.displayName = displayName;
        this.description = description;
        this.icon = icon;
        this.price = price;
        this.cosmeticRarity = cosmeticRarity;
        this.id = id;
    }

    @Override
    public void spawn(Location shopLocation, Location upgradesLocation) {
    }

    public void spawn(Location shopLocation, Location upgradesLocation, SkinInformation skinInformation) {
        this.shop = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, "&e&lRIGHT CLICK");
        this.upgrades = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, "&e&lRIGHT CLICK");
        CitizensUtil.setSkin(this.shop, skinInformation);
        CitizensUtil.setSkin(this.upgrades, skinInformation);
        this.shop.spawn(shopLocation);
        this.upgrades.spawn(upgradesLocation);
    }

    @Override
    public String getDisplayName() {
        return this.displayName;
    }

    @Override
    public List<String> getDescription() {
        return this.description;
    }

    @Override
    public ItemStack getIcon() {
        return this.icon;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public CosmeticRarity getCosmeticRarity() {
        return this.cosmeticRarity;
    }

    @Override
    public int getId() {
        return this.id;
    }

    @Override
    public NPC getShop() {
        return this.shop;
    }

    @Override
    public NPC getUpgrades() {
        return this.upgrades;
    }
}

