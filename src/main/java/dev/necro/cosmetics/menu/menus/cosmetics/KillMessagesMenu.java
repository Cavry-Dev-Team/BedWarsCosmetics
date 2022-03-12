package dev.necro.cosmetics.menu.menus.cosmetics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import dev.necro.cosmetics.menu.CosmeticMenu;
import dev.necro.cosmetics.menu.menus.ConfirmPurchaseMenu;
import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.api.cosmetics.killMessages.KillMessageCosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.NBTItem;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class KillMessagesMenu extends CosmeticMenu {
    private final PlayerData playerData;

    public KillMessagesMenu(Player player) {
        super(player);
        this.playerData = Cosmetics.getPlayerData(player);
    }

    public String getMenuName() {
        return "Kill Messages";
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
            KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
            if (e.getClick().equals(ClickType.RIGHT) && id != 0 && id != -1) {
                effect.runPreview(this.player);
            } else if (!this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id) && id != -1 && id != 0) {
                if (VaultSupport.getEconomy().getBalance(this.player) < (double)effect.getPrice()) {
                    this.player.sendMessage(TextUtil.colorize("&cYou don't have enough coins!"));
                    this.player.playSound(this.player.getLocation(), Sound.ENDERMAN_TELEPORT, 1.0F, 1.0F);
                } else {
                    (new ConfirmPurchaseMenu(this.player, effect, this.page)).open();
                }
            } else if (!this.playerData.isSelected(CosmeticType.KILL_MESSAGE.getId(), id)) {
                this.playerData.setSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId(), id);
                String displayName;
                if (id != -1 && id != 0) {
                    displayName = effect.getDisplayName();
                } else {
                    displayName = item.getItemMeta().getDisplayName();
                }

                this.player.sendMessage(TextUtil.colorize("&bYou selected &a{cosmetic}&b!".replace("{cosmetic}", displayName)));
                this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0F, 2.0F);
                this.setMenuItems();
            }
        }
    }

    public List<ItemStack> getItems() {
        List<ItemStack> itemStacks = new ArrayList();
        itemStacks.add((new ItemBuilder(Material.BARRIER)).setDisplayName("&bNone").setLore(this.getLore(-1)).addTag("id", -1).build());
        itemStacks.add((new ItemBuilder(Material.ENDER_CHEST)).setDisplayName("&bRandom Kill Message").setLore(this.getLore(0)).addTag("id", 0).build());

        for(int i = 1; i <= 24; ++i) {
            if (KillMessageCosmetic.getById(i) != null) {
                itemStacks.add(this.getItem(i));
            }
        }

        return itemStacks;
    }

    public CosmeticType getCosmeticType() {
        return CosmeticType.KILL_MESSAGE;
    }

    public void setMenuItems() {
        this.addMenuBorder();
        this.addItems();
    }

    public ItemStack getItem(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        return (new ItemBuilder(effect.getIcon())).setDisplayName(this.getDisplayName(effect.getId())).setLore(this.getLore(effect.getId())).addTag("id", effect.getId()).build();
    }

    public String getDisplayName(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        String color = !this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id) && !(VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice()) ? "&c" : "&a";
        return color + effect.getDisplayName();
    }

    public List<String> getLore(int id) {
        KillMessageCosmetic effect = KillMessageCosmetic.getById(id);
        List<String> lore = new ArrayList();
        if (id != 0) {
            lore.add("&8Kill Message");
        }

        lore.add("");
        switch(id) {
            case -1:
                lore.addAll(Arrays.asList("&7Plays the Default Kill Message", "&7when you kill a player."));
                break;
            case 0:
                lore.add("&7Use a random Kill Message!");
                break;
            default:
                lore.addAll(effect.getDescription());
        }

        lore.add("");
        if (id != -1 && id != 0) {
            lore.addAll(Arrays.asList("&eRight-Click to preview!", "", "&7Rarity: " + effect.getCosmeticRarity().getDisplayName()));
        }

        if (id != -1 && id != 0) {
            if (effect.getId() == this.playerData.getSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId())) {
                lore.addAll(Arrays.asList("", "&aSelected!"));
            } else if (this.playerData.hasEffect(CosmeticType.KILL_MESSAGE.getId(), id)) {
                lore.addAll(Arrays.asList("", "&eClick to select!"));
            } else {
                lore.addAll(Arrays.asList(String.format("&7Cost: &6%s", effect.getFormattedPrice()), "", VaultSupport.getEconomy().getBalance(this.player) >= (double)effect.getPrice() ? "&eClick to purchase!" : "&cYou don't have enough coins!"));
            }
        } else if (id == this.playerData.getSelectedCosmetic(CosmeticType.KILL_MESSAGE.getId())) {
            lore.add("&aSelected!");
        } else {
            lore.add("&eClick to select!");
        }

        return lore;
    }
}
 
