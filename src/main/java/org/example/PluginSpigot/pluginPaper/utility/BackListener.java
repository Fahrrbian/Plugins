package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

/**
 * BackListener.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class BackListener implements Listener {

    private final UtilityPlugin plugin;

    public BackListener(UtilityPlugin utilityPlugin) {
        this.plugin = utilityPlugin;
    }
    @EventHandler
    public void onTeleport(PlayerTeleportEvent event) {
        plugin.setBackLocation(event.getPlayer().getUniqueId(), event.getFrom());
    }
    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        plugin.setBackLocation(event.getEntity().getUniqueId(), event.getEntity().getLocation());
    }
}
