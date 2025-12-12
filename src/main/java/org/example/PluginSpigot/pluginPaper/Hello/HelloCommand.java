package org.example.PluginSpigot.pluginPaper.Hello;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

/**
 * HelloCommand.java
 * <p>
 * Created by Fabian Holtapel on 06.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class HelloCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Dieser Befehl ist nur für Spieler.");
            return true;
        }

        player.sendMessage("§aHey " + player.getName() + ", dein erstes Paper-Plugin läuft! 🎉");
        return true;
    }
}

