package dev.necro.cosmetics.menu.menus;

import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.Cosmetic;
import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.menu.CosmeticMenu;
import dev.necro.cosmetics.menu.Menu;
import dev.necro.cosmetics.util.ItemBuilder;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;

public class ConfirmPurchaseMenu extends Menu {
    private final Cosmetic type;
    private final int page;

    public ConfirmPurchaseMenu(Player player, Cosmetic type, int page) {
        super(player);
        this.type = type;
        this.page = page;
    }

    public String getMenuName() {
        return "&8Confirm";
    }

    public int getSlots() {
        return 27;
    }

    public void handleMenu(InventoryClickEvent e) {
        if (e.getSlot() == 15) {
            CosmeticMenu.open(this.type.getCosmeticType(), this.player);
        } else if (e.getSlot() == 11) {
            VaultSupport.getEconomy().withdrawPlayer(this.player, (double)this.type.getPrice());
            PlayerData pd = Cosmetics.getPlayerData(this.player);
            pd.addOwnedCosmetic(this.type.getCosmeticType().getId(), this.type.getId());
            pd.setSelectedCosmetic(this.type.getCosmeticType().getId(), this.type.getId());
            CosmeticMenu.open(this.type.getCosmeticType(), this.player, this.page);
            this.player.playSound(this.player.getLocation(), Sound.NOTE_PLING, 1.0F, 2.0F);
            this.player.sendMessage(TextUtil.colorize("&bYou have confirmed the purchase of the &a{cosmetic} &bcosmetics!".replace("{cosmetic}", this.type.getDisplayName())));
        }

    }

    public void setMenuItems() {
        this.inventory.setItem(11, (new ItemBuilder(Material.STAINED_CLAY)).setData(5).setDisplayName("&aAccept").setLore("&7Unlock: " + this.type.getCosmeticRarity().getColor() + this.type.getDisplayName(), "&7Cost: &6" + this.type.getFormattedPrice()).build());
        this.inventory.setItem(15, (new ItemBuilder(Material.STAINED_CLAY)).setData(14).setDisplayName("&cCancel").build());
    }
}
 
