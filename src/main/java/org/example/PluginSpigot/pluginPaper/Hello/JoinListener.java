package org.example.PluginSpigot.pluginPaper.Hello;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

/**
 * JoinListener.java
 * <p>
 * Created by Fabian Holtapel on 06.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class JoinListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        event.getPlayer().sendMessage(ChatColor.GREEN + "Hello World!");
    }
}
