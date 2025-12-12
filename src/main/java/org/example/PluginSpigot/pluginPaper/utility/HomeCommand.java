package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * HomeCommand.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class HomeCommand implements CommandExecutor {

    private UtilityPlugin plugin;

    public HomeCommand(UtilityPlugin utilityPlugin) {
        this.plugin = utilityPlugin;
    }
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if(!(sender instanceof Player player)) {
            sender.sendMessage("Only players can execute this command.");
            return true;
        }
        if(!player.hasPermission("utility.spawn.set")) {
            player.sendMessage("You do not have permission to use this command.");
            return true;
        }
        Location home = plugin.getHome(player.getUniqueId());
        if (home == null) {
            player.sendMessage(ChatColor.GREEN + "Set spawn location to " +
                    home.getWorld().getName() + "." + home.getBlockX() + ", " + home.getBlockY() + ", " + home.getBlockZ());
            return true;
        }
        player.teleport(home);
        player.sendMessage("Teleported to " + ChatColor.GREEN + "home.");
        plugin.clearBackLocation(player.getUniqueId());
        return true;
    }

}
