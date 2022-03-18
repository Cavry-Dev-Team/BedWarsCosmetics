package dev.necro.cosmetics.commands;

import dev.necro.cosmetics.Cosmetics;
import dev.necro.cosmetics.api.cosmetics.CosmeticType;
import dev.necro.cosmetics.menu.CosmeticMenu;
import dev.necro.cosmetics.util.TextUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CosmeticsCommand implements CommandExecutor {
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(TextUtil.colorize("&cThis command is only for players!"));
            return true;
        }
        Player player = (Player)sender;
        if (!Cosmetics.isLobby() && Cosmetics.getBedWars().getArenaUtil().isPlaying(player)) {
            player.sendMessage(TextUtil.colorize("&cYou can only open cosmetics menu in Bed Wars Lobby!"));
            return true;
        }
        if (args.length == 1) {
            try {
                CosmeticMenu.open(CosmeticType.getCosmeticType(Integer.parseInt(args[0]) - 1), player, new int[0]);
            }
            catch (NumberFormatException ignored) {
                return true;
            }
        }
        return true;
    }
}

