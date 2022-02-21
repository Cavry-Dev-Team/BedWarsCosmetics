package dev.necro.cosmetics.menu.menus.cosmetics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dev.necro.cosmetics.api.cosmetics.shopkeeperSkins.ShopkeeperSkinCosmetic;
import dev.necro.cosmetics.menu.CosmeticMenu;
import dev.necro.cosmetics.menu.menus.ConfirmPurchaseMenu;
import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.NBTItem;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ShopkeeperSkinsMenu extends CosmeticMenu {
    private final PlayerData playerData;

    public ShopkeeperSkinsMenu(Player player) {
        super(player);
        this.playerData = Cosmetics.getPlayerData(player);
    }

    public String getMenuName() {
        return "Shopkeeper Skins";
    }

    public int getSlots() {
        return 54;
    }

    public void handleMenu(InventoryClickEvent e) {
        this.handlePaginate(e);
        ItemStack item = e.getCurrentItem();
        NBTItem nbtItem = new NBTItem(item);
        if (nbtItem.hasKey("id")) {
            int id = nbtItem.getInteger("id");
            ShopkeeperSkinCosmetic skin = ShopkeeperSkinCosmetic.getById(id);
            if (!this.playerData.hasEffect(CosmeticType.SHOPKEEPER_SKIN.getId(), id) && id != -1 && id != 0) {
                if (VaultSupport.getEconomy().getBalance(this.player) < (double)skin.getPrice()) {
                    this.player.sendMessage(TextUtil.colorize("&cYou don't have enough coins!"));
                    this.player.playSound(this.player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                } else {
                    (new ConfirmPurchaseMenu(this.player, skin, this.page)).open();
                }
            } else if (!this.playerData.isSelected(CosmeticType.SHOPKEEPER_SKIN.getId(), id)) {
                this.playerData.setSelectedCosmetic(CosmeticType.SHOPKEEPER_SKIN.getId(), id);
                String displayName;
                if (id == 0) {
                    displayName = item.getItemMeta().getDisplayName();
                } else {
                    displayName = skin.getDisplayName();
                }

                this.player.sendMessage(TextUtil.colorize("&6You selected &a{cosmetic}&6!".replace("{cosmetic}", displayName)));
                this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0F, 2.0F);
                this.setMenuItems();
            }
        }
    }

    public List<ItemStack> getItems() {
        List<ItemStack> list = new ArrayList();
        ShopkeeperSkinCosmetic.getShopkeeperSkins().forEach((c) -> {
            list.add(this.getItem(c.getId()));
            if (list.size() == 1) {
                list.add((new ItemBuilder(Material.ENDER_CHEST)).setDisplayName("&aRandom Shopkeeper Skin").setLore(this.getLore(0)).addTag("id", 0).build());
            }

        });
        return list;
    }

    public CosmeticType getCosmeticType() {
        return CosmeticType.SHOPKEEPER_SKIN;
    }

    public void setMenuItems() {
        this.addMenuBorder();
        this.addItems();
    }

    public ItemStack getItem(int id) {
        ShopkeeperSkinCosmetic effect = ShopkeeperSkinCosmetic.getById(id);
        return (new ItemBuilder(effect.getIcon())).setDisplayName(this.getDisplayName(effect.getId())).setLore(this.getLore(effect.getId())).addTag("id", effect.getId()).build();
    }

    public String getDisplayName(int id) {
        ShopkeeperSkinCosmetic effect = ShopkeeperSkinCosmetic.getById(id);
        String color = !this.playerData.hasEffect(CosmeticType.SHOPKEEPER_SKIN.getId(), id) && !(VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice()) ? "&c" : "&a";
        return color + effect.getDisplayName();
    }

    public List<String> getLore(int id) {
        ShopkeeperSkinCosmetic effect = ShopkeeperSkinCosmetic.getById(id);
        List<String> lore = new ArrayList();
        if (id != 0) {
            lore.add("&8Shopkeeper Skin");
        }

        lore.add("");
        if (id == 0) {
            lore.add("&7Use a random Shopkeeper Skin!");
        } else {
            lore.addAll(effect.getDescription());
        }

        lore.add("");
        if (id > 0) {
            lore.add("&7Rarity: " + effect.getCosmeticRarity().getDisplayName());
        }

        if (id != -1 && id != 0) {
            if (effect.getId() == this.playerData.getSelectedCosmetic(CosmeticType.SHOPKEEPER_SKIN.getId())) {
                lore.addAll(Arrays.asList("", "&aSELECTED!"));
            } else if (this.playerData.hasEffect(CosmeticType.SHOPKEEPER_SKIN.getId(), id)) {
                lore.addAll(Arrays.asList("", "&eClick to select!"));
            } else {
                lore.addAll(Arrays.asList(String.format("&7Cost: &6%s", effect.getFormattedPrice()), "", VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice() ? "&eClick to purchase!" : "&cYou don't have enough coins!"));
            }
        } else if (id == this.playerData.getSelectedCosmetic(CosmeticType.SHOPKEEPER_SKIN.getId())) {
            lore.add("&aSELECTED!");
        } else {
            lore.add("&eClick to select!");
        }

        return lore;
    }
}
 
