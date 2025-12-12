package org.example.PluginSpigot.pluginPaper.utility.GUI;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/**
 * MenuCommand.java
 * <p>
 * Created by Fabian Holtapel on 08.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class MenuCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if(!(sender instanceof Player player)) {
            sender.sendMessage(ChatColor.RED + "You do not have permission to use this command!");
            return true;
        }
        Inventory inventory = Bukkit.createInventory(null, 27, "Menu");

        ItemStack item = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.GREEN + "Menu");
        item.setItemMeta(meta);

        int[] borderSlots = {0,1,2,3,4,5,6,7,8,9,17,18,19,20,21, 22,23,24,25,26};

        for(int slot : borderSlots) {
            inventory.setItem(slot, item);
        }
        ItemStack spawnItem = new ItemStack(Material.SPAWNER);
        ItemMeta spawnMeta = spawnItem.getItemMeta();
        spawnMeta.setDisplayName("Spawn");
        spawnItem.setItemMeta(spawnMeta);
        inventory.setItem(11, spawnItem);

        ItemStack item2 = new ItemStack(Material.RED_BED);
        ItemMeta item2Meta = item2.getItemMeta();
        item2Meta.setDisplayName("Home");
        item2.setItemMeta(item2Meta);
        inventory.setItem(13, item2);

        ItemStack item3 = new ItemStack(Material.BARRIER);
        ItemMeta item3Meta = item3.getItemMeta();
        item3Meta.setDisplayName("Close");
        item3.setItemMeta(item3Meta);
        inventory.setItem(15, item3);

        player.openInventory(inventory);
        return true;
    }

}
