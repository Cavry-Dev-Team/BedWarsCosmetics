package dev.necro.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import dev.necro.cosmetics.util.CitizensUtil;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;

public class ShopkeeperPlayer
extends ShopkeeperSkinCosmetic {
    private final String displayName;
    private final List<String> description;
    private final ItemStack icon;
    private final int price;
    private final CosmeticRarity cosmeticRarity;
    private final int id;
    private final SkinInformation skinInformation;
    private NPC shop;
    private NPC upgrades;

    public ShopkeeperPlayer(String displayName, List<String> description, ItemStack icon, int price, CosmeticRarity cosmeticRarity, int id, SkinInformation skinInformation) {
        this.displayName = displayName;
        this.description = description;
        this.icon = icon;
        this.price = price;
        this.cosmeticRarity = cosmeticRarity;
        this.id = id;
        this.skinInformation = skinInformation;
    }

    @Override
    public void spawn(Location shopLocation, Location upgradesLocation) {
        this.shop = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, "&e&lRIGHT CLICK");
        this.upgrades = Cosmetics.getNPCRegistry().createNPC(EntityType.PLAYER, "&e&lRIGHT CLICK");
        CitizensUtil.setSkin(this.shop, this.skinInformation);
        CitizensUtil.setSkin(this.upgrades, this.skinInformation);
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

    public SkinInformation getSkinInformation() {
        return this.skinInformation;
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

