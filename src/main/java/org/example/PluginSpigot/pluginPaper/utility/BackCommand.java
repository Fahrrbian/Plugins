package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * BackCommand.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class BackCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public BackCommand(UtilityPlugin utilityPlugin) {
        this.plugin = utilityPlugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can execute this command.");
            return true;
        }
        if (!player.hasPermission("utility.back.use")) {
            player.sendMessage("You do not have permission to use this command.");
            return true;
        }
        Location back = plugin.getBackLocation(player.getUniqueId());
        if (back == null) {
            player.sendMessage(ChatColor.GREEN + "Set spawn location to " +
                    back.getWorld().getName() + "." + back.getBlockX() + ", " + back.getBlockY() + ", " + back.getBlockZ());
            return true;
        }
        player.teleport(back);
        player.sendMessage("Teleported to " + ChatColor.GREEN + "back.");
        plugin.clearBackLocation(player.getUniqueId());
        return true;
    }
}