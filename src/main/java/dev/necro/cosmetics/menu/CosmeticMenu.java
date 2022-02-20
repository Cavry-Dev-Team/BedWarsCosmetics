package dev.necro.cosmetics.menu;

import java.util.List;

import dev.necro.cosmetics.support.vault.VaultSupport;
import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.menu.menus.cosmetics.BedDestroyEffectsMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.DeathCriesMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.FinalKillEffectsMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.KillMessagesMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.ProjectileTrailsMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.ShopkeeperSkinsMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.SpraysMenu;
import dev.necro.cosmetics.menu.menus.cosmetics.VictoryDancesMenu;
import dev.necro.cosmetics.util.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public abstract class CosmeticMenu extends Menu {
    protected int page = 0;
    protected int index = 0;
    protected int maxPages;
    protected int displayPage;
    protected int maxItemsPerPage = this.getItemsSlots().length;

    public CosmeticMenu(Player player) {
        super(player);
    }

    public abstract List<ItemStack> getItems();

    public abstract CosmeticType getCosmeticType();

    public void handlePaginate(InventoryClickEvent e) {
        int slot = e.getSlot();
        if (slot == 48) {
            String cmd = Cosmetics.getInstance().getConfig().getString("back-command");
            if (cmd.equalsIgnoreCase("none")) {
                return;
            }

            Bukkit.dispatchCommand(this.player, cmd);
        } else if (slot == 53) {
            if (this.maxPages <= this.displayPage) {
                return;
            }

            ++this.page;
            super.open();
        } else if (slot == 45) {
            if (this.displayPage <= 1) {
                return;
            }

            --this.page;
            super.open();
        } else if (slot == 49) {
            this.player.closeInventory();
        }

    }

    public void addMenuBorder() {
        this.maxPages = (int)Math.ceil((double)((float)this.getItems().size() / (float)this.maxItemsPerPage));
        this.displayPage = this.page + 1;
        if (this.maxPages > this.displayPage) {
            this.inventory.setItem(53, (new ItemBuilder(Material.ARROW)).setDisplayName("&aNext Page").setLore("&7Go to page " + (this.displayPage + 1)).build());
        }

        this.inventory.setItem(48, (new ItemBuilder(Material.ARROW)).setDisplayName("&aGo Back").setLore("&7To My Cosmetics").build());
        if (this.displayPage > 1) {
            this.inventory.setItem(45, (new ItemBuilder(Material.ARROW)).setDisplayName("&aPrevious Page").setLore("&7Go to page " + (this.displayPage - 1)).build());
        }

        this.inventory.setItem(49, (new ItemBuilder(Material.BARRIER)).setDisplayName("&cClose").build());
        this.inventory.setItem(50, (new ItemBuilder(Material.EMERALD)).setDisplayName("&7Total Coins: &6" + VaultSupport.getEconomy().getBalance(this.player)).build());
    }

    public void addItems() {
        if (this.getItemsSlots() != null) {
            if (this.getItems() != null) {
                for(int i = 0; i < this.maxItemsPerPage; ++i) {
                    this.index = this.maxItemsPerPage * this.page + i;
                    if (this.index >= this.getItems().size()) {
                        break;
                    }

                    this.inventory.setItem(this.getItemsSlots()[i], (ItemStack)this.getItems().get(this.index));
                }

            }
        }
    }

    public void open(int page) {
        this.page = page;
        this.open();
    }

    public static void open(CosmeticType type, Player player, int... page) {
        if (type != null) {
            int p = page != null && page.length != 0 ? page[0] : 0;
            switch(type) {
                case PROJECTILE_TRAIL:
                    (new ProjectileTrailsMenu(player)).open(p);
                    break;
                case VICTORY_DANCE:
                    (new VictoryDancesMenu(player)).open(p);
                    break;
                case FINAL_KILL:
                    (new FinalKillEffectsMenu(player)).open(p);
                    break;
                case SPRAY:
                    (new SpraysMenu(player)).open(p);
                    break;
                case DEATH_CRY:
                    (new DeathCriesMenu(player)).open(p);
                    break;
                case SHOPKEEPER_SKIN:
                    (new ShopkeeperSkinsMenu(player)).open(p);
                    break;
                case KILL_MESSAGE:
                    (new KillMessagesMenu(player)).open(p);
                    break;
                case BED_DESTROY:
                    (new BedDestroyEffectsMenu(player)).open(p);
            }

        }
    }

    public Integer[] getItemsSlots() {
        return new Integer[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34};
    }
}
