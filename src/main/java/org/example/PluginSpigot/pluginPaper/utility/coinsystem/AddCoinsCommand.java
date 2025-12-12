package org.example.PluginSpigot.pluginPaper.utility.coinsystem;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.example.PluginSpigot.pluginPaper.utility.UtilityPlugin;

/**
 * AddCoinsCommand.java
 * <p>
 * Created by Fabian Holtapel on 11.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class AddCoinsCommand implements CommandExecutor {

    private UtilityPlugin plugin;

    public AddCoinsCommand(UtilityPlugin utilityPlugin) {
        plugin = utilityPlugin;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
     if (!sender.hasPermission("utility.coins.add")) {
        sender.sendMessage(ChatColor.RED + "Keine Berechtigung.");
        return true;
    }

        if (args.length != 2) {
        sender.sendMessage(ChatColor.RED + "Verwendung: /addcoins <Spieler> <Betrag>");
        return true;
    }

    Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
        sender.sendMessage(ChatColor.RED + "Spieler nicht gefunden.");
        return true;
    }

    long amount;
        try {
        amount = Long.parseLong(args[1]);
    } catch (NumberFormatException e) {
        sender.sendMessage(ChatColor.RED + "Betrag muss eine Zahl sein.");
        return true;
    }

        plugin.getCoinsService().addCoinsAsync(target.getUniqueId(), amount, newTotal -> {
        sender.sendMessage(ChatColor.GREEN + "Neuer Kontostand von " + target.getName()
                + ": " + newTotal + " Coins.");
        target.sendMessage(ChatColor.GOLD + "Du hast " + amount + " Coins erhalten.");
    });

        return true;
}
}
