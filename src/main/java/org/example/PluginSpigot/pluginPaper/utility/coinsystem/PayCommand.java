package org.example.PluginSpigot.pluginPaper.utility.coinsystem;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.example.PluginSpigot.pluginPaper.utility.UtilityPlugin;

/**
 * PayCommand.java
 * <p>
 * Created by Fabian Holtapel on 11.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class PayCommand implements CommandExecutor {

    private UtilityPlugin plugin;

    public PayCommand(UtilityPlugin utilityPlugin) {
        this.plugin = utilityPlugin;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player from)) {
        sender.sendMessage("Nur Spieler können diesen Befehl nutzen.");
        return true;
    }

        if (args.length != 2) {
        from.sendMessage(ChatColor.RED + "Verwendung: /pay <Spieler> <Betrag>");
        return true;
    }

    Player to = Bukkit.getPlayerExact(args[0]);
        if (to == null) {
        from.sendMessage(ChatColor.RED + "Spieler nicht gefunden.");
        return true;
    }

        if (to.getUniqueId().equals(from.getUniqueId())) {
        from.sendMessage(ChatColor.RED + "Du kannst dir nicht selbst zahlen.");
        return true;
    }

    long amount;
        try {
        amount = Long.parseLong(args[1]);
    } catch (NumberFormatException e) {
        from.sendMessage(ChatColor.RED + "Betrag muss eine Zahl sein.");
        return true;
    }

        plugin.getCoinsService().transferAsync(from.getUniqueId(), to.getUniqueId(), amount,
                (success, msg) -> {
        if (!success) {
            from.sendMessage(ChatColor.RED + "Zahlung fehlgeschlagen: " + msg);
        } else {
            from.sendMessage(ChatColor.GREEN + "Du hast " + amount + " Coins an " + to.getName() + " gesendet.");
            to.sendMessage(ChatColor.GOLD + "Du hast " + amount + " Coins von " + from.getName() + " erhalten.");
        }
    });

        return true;
}
}
