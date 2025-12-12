package org.example.PluginSpigot.pluginPaper.utility.GUI;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.example.PluginSpigot.pluginPaper.utility.UtilityPlugin;

/**
 * MenuListener.java
 * <p>
 * Created by Fabian Holtapel on 08.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class MenuListener implements Listener {

    private final UtilityPlugin plugin;

    public MenuListener(UtilityPlugin plugin) {
        this.plugin = plugin;
    }


    @EventHandler
    public void onClick(InventoryClickEvent e) {

        String title = e.getView().getTitle();


        if(!(e.getWhoClicked() instanceof Player player)) {
            return;
        }
        if (!title.equalsIgnoreCase("Menu")) {
            return;
        }
        if (e.getClickedInventory() == null) {
            return;
        }
        e.setCancelled(true);

        if(!e.getClickedInventory().equals(player.getOpenInventory().getTopInventory())) {
            return;
        }


        ItemStack item = e.getCurrentItem();
        if(item == null || !item.hasItemMeta() || !item.getItemMeta().hasDisplayName()) {
            return;
        }
        String itemName = item.getItemMeta().getDisplayName();
        String plainName = ChatColor.stripColor(itemName);

        // Debug in Konsole und im Chat
        plugin.getLogger().info("Menu-Klick: '" + plainName + "' von " + player.getName());
        player.sendMessage("DEBUG: Du hast geklickt: " + plainName);

        plugin.getLogger().info("InventoryClick in '" + title + "' von " + player.getName());

        if(itemName.equalsIgnoreCase("Spawn")) {
            if (plugin.getSpawnLocation() == null) {
                player.sendMessage(ChatColor.RED + "You must specify a spawn location");
                return;
            }
            plugin.setBackLocation(player.getUniqueId(), plugin.getSpawnLocation());
            player.teleport(plugin.getSpawnLocation());
            player.sendMessage(ChatColor.GREEN + "You have been teleported to the spawn location");
            return;
        }
        if(itemName.equalsIgnoreCase("Home")) {
            var home = plugin.getHome(player.getUniqueId());
            if(home == null) {
                player.sendMessage(ChatColor.RED + "You must specify a home location");
                return;
            }
            plugin.setBackLocation(player.getUniqueId(), player.getLocation());
            player.teleport(home);
            player.sendMessage(ChatColor.GREEN + "You have been teleported to the home location");
                    return;
        }
        if(itemName.equalsIgnoreCase("Close")) {
            player.closeInventory();
        }
    }
}
