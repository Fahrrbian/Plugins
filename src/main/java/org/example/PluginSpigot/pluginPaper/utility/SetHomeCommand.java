package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * SetHomeCommand.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class SetHomeCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public SetHomeCommand(UtilityPlugin utilityPlugin) {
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
        Location loc = player.getLocation();
        plugin.setHome(player.getUniqueId(), loc);
        player.sendMessage(ChatColor.GREEN + "Set home location to " +
                loc.getWorld().getName() + "."+ loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ());
        return true;
    }
}
