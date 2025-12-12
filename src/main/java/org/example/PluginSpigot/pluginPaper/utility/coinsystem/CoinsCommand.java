package org.example.PluginSpigot.pluginPaper.utility.coinsystem;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.example.PluginSpigot.pluginPaper.utility.UtilityPlugin;

/**
 * CoinsCommand.java
 * <p>
 * Created by Fabian Holtapel on 11.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class CoinsCommand implements CommandExecutor {

    private UtilityPlugin plugin;

    public CoinsCommand(UtilityPlugin utilityPlugin) {
        plugin = utilityPlugin;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if(!(sender instanceof Player player)) {
            sender.sendMessage("This command can only be executed by a player");
            return true;
        }
        plugin.getCoinsService().getCoinsAsync(player.getUniqueId(), coins ->
                player.sendMessage(ChatColor.GOLD + "You have " + coins + " coins."));
        return true;
    }
}
