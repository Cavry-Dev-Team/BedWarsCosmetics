package dev.necro.cosmetics.menu.menus.cosmetics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dev.necro.cosmetics.menu.CosmeticMenu;
import dev.necro.cosmetics.menu.menus.ConfirmPurchaseMenu;
import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.spray.SprayCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.NBTItem;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class SpraysMenu extends CosmeticMenu {
    private final PlayerData playerData;

    public SpraysMenu(Player player) {
        super(player);
        this.playerData = Cosmetics.getPlayerData(player);
    }

    public String getMenuName() {
        return "Sprays";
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
            SprayCosmetic effect = SprayCosmetic.getById(id);
            if (!this.playerData.hasEffect(CosmeticType.SPRAY.getId(), id) && id != -1 && id != 0) {
                if (VaultSupport.getEconomy().getBalance(this.player) < (double)effect.getPrice()) {
                    this.player.sendMessage(TextUtil.colorize("&cYou don't have enough coins!"));
                    this.player.playSound(this.player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                } else {
                    (new ConfirmPurchaseMenu(this.player, effect, this.page)).open();
                }
            } else if (!this.playerData.isSelected(CosmeticType.SPRAY.getId(), id)) {
                this.playerData.setSelectedCosmetic(CosmeticType.SPRAY.getId(), id);
                String displayName;
                if (id != -1 && id != 0) {
                    displayName = effect.getDisplayName();
                } else {
                    displayName = item.getItemMeta().getDisplayName();
                }

                this.player.sendMessage(TextUtil.colorize("&6You selected &a{cosmetic}&6!".replace("{cosmetic}", displayName)));
                this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0F, 2.0F);
                this.setMenuItems();
            }
        }
    }

    public List<ItemStack> getItems() {
        List<ItemStack> itemStacks = new ArrayList();
        itemStacks.add(this.getItem(-1));
        itemStacks.add((new ItemBuilder(Material.ENDER_CHEST)).setDisplayName("&aRandom Spray").setLore(this.getLore(0)).addTag("id", 0).build());

        for(int i = 1; i <= 120; ++i) {
            if (SprayCosmetic.getById(i) != null) {
                itemStacks.add(this.getItem(i));
            }
        }

        return itemStacks;
    }

    public CosmeticType getCosmeticType() {
        return CosmeticType.SPRAY;
    }

    public void setMenuItems() {
        this.addMenuBorder();
        this.addItems();
    }

    public ItemStack getItem(int id) {
        SprayCosmetic effect = SprayCosmetic.getById(id);
        return (new ItemBuilder(effect.getIcon())).setDisplayName(this.getDisplayName(effect.getId())).setLore(this.getLore(effect.getId())).addTag("id", effect.getId()).build();
    }

    public String getDisplayName(int id) {
        SprayCosmetic effect = SprayCosmetic.getById(id);
        String color = !this.playerData.hasEffect(CosmeticType.SPRAY.getId(), id) && !(VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice()) ? "&c" : "&a";
        return color + effect.getDisplayName();
    }

    public List<String> getLore(int id) {
        SprayCosmetic effect = SprayCosmetic.getById(id);
        List<String> lore = new ArrayList();
        if (id != 0) {
            lore.add("&8Spray");
        }

        lore.add("");
        if (id == 0) {
            lore.add("&7Use a random Spray!");
        } else {
            lore.addAll(effect.getDescription());
        }

        lore.add("");
        if (id != -1 && id != 0) {
            lore.add("&7Rarity: " + effect.getCosmeticRarity().getDisplayName());
        }

        if (id != -1 && id != 0) {
            if (effect.getId() == this.playerData.getSelectedCosmetic(CosmeticType.SPRAY.getId())) {
                lore.addAll(Arrays.asList("", "&aSELECTED!"));
            } else if (this.playerData.hasEffect(CosmeticType.SPRAY.getId(), id)) {
                lore.addAll(Arrays.asList("", "&eClick to select!"));
            } else {
                lore.addAll(Arrays.asList(String.format("&7Cost: &6%s", effect.getFormattedPrice()), "", VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice() ? "&eClick to purchase!" : "&cYou don't have enough coins!"));
            }
        } else if (id == this.playerData.getSelectedCosmetic(CosmeticType.SPRAY.getId())) {
            lore.add("&aSELECTED!");
        } else {
            lore.add("&eClick to select!");
        }

        return lore;
    }
}
 
