package org.example.PluginSpigot.pluginPaper.Hello;

import org.bukkit.plugin.java.JavaPlugin;

public final class pluginPaper extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        getLogger().info("HelloPlugin wurde geladen!");

        // Command-Executor registrieren
        getCommand("hello").setExecutor(new HelloCommand());

        // Join-Listener registrieren
        getServer().getPluginManager().registerEvents(new JoinListener(), this);
    }


    public void onDisable() {
        // Plugin shutdown logic
        getLogger().info("HelloPlugin wurde deaktiviert.");
    }
}



