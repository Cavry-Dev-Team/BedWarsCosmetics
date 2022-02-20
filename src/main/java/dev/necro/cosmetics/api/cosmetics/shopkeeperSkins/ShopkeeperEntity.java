package dev.necro.cosmetics.api.cosmetics.shopkeeperSkins;

import java.util.Arrays;
import java.util.List;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticRarity;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Skeleton;
import org.bukkit.entity.Zombie;
import org.bukkit.inventory.ItemStack;

public class ShopkeeperEntity
        extends ShopkeeperSkinCosmetic {
    private final String displayName;
    private final List<String> description;
    private final ItemStack icon;
    private final int price;
    private final CosmeticRarity cosmeticRarity;
    private final int id;
    private final EntityType entityType;
    private NPC shop;
    private NPC upgrades;

    public ShopkeeperEntity(String displayName, List<String> description, ItemStack icon, int price, CosmeticRarity cosmeticRarity, int id, EntityType entityType) {
        this.displayName = displayName;
        this.description = description;
        this.icon = icon;
        this.price = price;
        this.cosmeticRarity = cosmeticRarity;
        this.id = id;
        this.entityType = entityType;
    }

    @Override
    public void spawn(Location shopLocation, Location upgradesLocation) {
        this.shop = Cosmetics.getNPCRegistry().createNPC(this.entityType, "&e&lRIGHT CLICK");
        this.upgrades = Cosmetics.getNPCRegistry().createNPC(this.entityType, "&e&lRIGHT CLICK");
        this.shop.setAlwaysUseNameHologram(true);
        this.upgrades.setAlwaysUseNameHologram(true);
        this.shop.spawn(shopLocation);
        this.upgrades.spawn(upgradesLocation);
        List<Entity> chars = Arrays.asList(new Entity[]{this.shop.getEntity(), this.upgrades.getEntity()});
        if (this.id == 4) {
            chars.forEach(e -> ((Zombie)e).setVillager(true));
        } else if (this.id == 5) {
            chars.forEach(e -> ((Skeleton)e).setSkeletonType(Skeleton.SkeletonType.WITHER));
        }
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

    public EntityType getEntityType() {
        return this.entityType;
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
