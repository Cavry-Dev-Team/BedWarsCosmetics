package dev.necro.cosmetics.support.vault;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class VaultSupport {
    private final JavaPlugin plugin;
    private static Economy economy = null;

    public VaultSupport(JavaPlugin plugin) {
        this.plugin = plugin;
        if (!this.setupEconomy()) {
            Bukkit.getPluginManager().disablePlugin(plugin);
        }

    }

    private boolean setupEconomy() {
        if (this.plugin.getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        } else {
            RegisteredServiceProvider<Economy> rsp = this.plugin.getServer().getServicesManager().getRegistration(Economy.class);
            if (rsp == null) {
                return false;
            } else {
                economy = (Economy)rsp.getProvider();
                return economy != null;
            }
        }
    }

    public static Economy getEconomy() {
        return economy;
    }
}

