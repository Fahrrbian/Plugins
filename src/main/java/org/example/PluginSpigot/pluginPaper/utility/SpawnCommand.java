package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * SpawnCommand.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class SpawnCommand implements CommandExecutor {

    private final UtilityPlugin plugin;

    public SpawnCommand(UtilityPlugin utilityPlugin) {
        this.plugin = utilityPlugin;
    }
    @Override
    public boolean onCommand(CommandSender sender,
                             Command command,
                             String label,
                             String[] args) {
        if(!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command");
            return true;
        }
        if(!player.hasPermission("utility.spawn.use")) {
            player.sendMessage("No permission");
            return true;
        }
        if(plugin.getSpawnLocation() == null) {
            player.sendMessage("No spawn exists");
            return true;
        }
        plugin.setBackLocation(player.getUniqueId(), player.getLocation());
        player.teleport(plugin.getSpawnLocation());
        player.sendMessage("Teleported back to spawn");
        return true;
    }
}
