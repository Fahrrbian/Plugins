package org.example.PluginSpigot.pluginPaper.utility;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.example.PluginSpigot.pluginPaper.utility.GUI.MenuCommand;
import org.example.PluginSpigot.pluginPaper.utility.GUI.MenuListener;
import org.example.PluginSpigot.pluginPaper.utility.coinsystem.AddCoinsCommand;
import org.example.PluginSpigot.pluginPaper.utility.coinsystem.CoinsCommand;
import org.example.PluginSpigot.pluginPaper.utility.coinsystem.CoinsService;
import org.example.PluginSpigot.pluginPaper.utility.coinsystem.PayCommand;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * UtilityPlugin.java
 * <p>
 * Created by Fabian Holtapel on 07.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class UtilityPlugin extends JavaPlugin {
    private Location location;
    private final Map<UUID, Location> backLocation = new HashMap<>();
    private CoinsService coinsService;


    @Override
    public void onEnable() {
        getLogger().info("Plugin enabled");

        saveDefaultConfig();
        loadSpawnFromConfig();

        this.coinsService = new CoinsService(this);

        if (getCommand("spawn") == null) {
            getLogger().severe("Command 'spawn' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("spawn").setExecutor(new SpawnCommand(this));
        }

        if (getCommand("setspawn") == null) {
            getLogger().severe("Command 'setspawn' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("setspawn").setExecutor(new SetSpawnCommand(this));
        }

        if (getCommand("home") == null) {
            getLogger().severe("Command 'home' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("home").setExecutor(new HomeCommand(this));
        }

        if (getCommand("sethome") == null) {
            getLogger().severe("Command 'sethome' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("sethome").setExecutor(new SetHomeCommand(this));
        }

        if (getCommand("back") == null) {
            getLogger().severe("Command 'back' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("back").setExecutor(new BackCommand(this));
        }

        if (getCommand("menu") == null) {
            getLogger().severe("Command 'back' wurde nicht in plugin.yml gefunden!");
        } else {
            getCommand("menu").setExecutor(new MenuCommand());
        }
        if (getCommand("coins") == null) {
            getLogger().severe("Command 'coins' fehlt in plugin.yml");
        } else {
            getCommand("coins").setExecutor(new CoinsCommand(this));
        }

        if (getCommand("addcoins") == null) {
            getLogger().severe("Command 'addcoins' fehlt in plugin.yml");
        } else {
            getCommand("addcoins").setExecutor(new AddCoinsCommand(this));
        }

        if (getCommand("pay") == null) {
            getLogger().severe("Command 'pay' fehlt in plugin.yml");
        } else {
            getCommand("pay").setExecutor(new PayCommand(this));
        }


        getServer().getPluginManager().registerEvents(new BackListener(this),
                this);

        getServer().getPluginManager().registerEvents(new MenuListener(this), this);


    }
    public CoinsService getCoinsService() {
        return coinsService;
    }


    @Override
    public void onDisable() {
        getLogger().info("Plugin disabled");
    }
    public Location getSpawnLocation() {
        return location;
    }
    public void setSpawnLocation(Location location) {
        this.location = location;
        saveSpawnToConfig(location);
    }
    private void loadSpawnFromConfig() {
        FileConfiguration config = getConfig();
        if(!config.contains("spawn.world")) {
            location = null;
            return;
        }
        String worldName = config.getString("spawn.world");
        double x = config.getDouble("spawn.x");
        double y = config.getDouble("spawn.y");
        double z = config.getDouble("spawn.z");
        float yaw = (float) config.getDouble("spawn.yaw");
        float pitch = (float) config.getDouble("spawn.pitch");

        if(getServer().getWorld(worldName) == null) {
            location = new Location(location.getWorld(), x, y, z, yaw, pitch);
        } else {
            getLogger().warning("World " + worldName + " already exists");
            location = null;
        }
    }
    private void saveSpawnToConfig(Location loc) {
        FileConfiguration config = getConfig();
        config.set("spawn.world", loc.getWorld().getName());
        config.set("spawn.x", loc.getX());
        config.set("spawn.y", loc.getY());
        config.set("spawn.z", loc.getZ());
        config.set("spawn.yaw", loc.getYaw());
        config.set("spawn.pitch", loc.getPitch());
        saveConfig();
    }
    public void setHome(UUID uuid, Location loc) {
        FileConfiguration config = getConfig();
        String base = "homes." + uuid.toString() + ".";
        config.set(base + "world", loc.getWorld().getName());
        config.set(base + "x", loc.getX());
        config.set(base + "y", loc.getY());
        config.set(base + "z", loc.getZ());
        config.set(base + "yaw", loc.getYaw());
        config.set(base + "pitch", loc.getPitch());
        saveConfig();
    }
    public Location getHome(UUID uuid) {
        FileConfiguration config = getConfig();
        String base = "homes." + uuid.toString() + ".";
        if(!config.contains(base + "world")) {
            return null;
        }
        String worldName = config.getString(base + "world");
        double x = config.getDouble(base + "x");
        double y = config.getDouble(base + "y");
        double z = config.getDouble(base + "z");
        float yaw = (float) config.getDouble(base + "yaw");
        float pitch = (float) config.getDouble(base + "pitch");

        if(getServer().getWorld(worldName) == null) {
            getLogger().warning("World " + worldName + "for"+ uuid+" already exists");
            return null;
        }
        return new Location(location.getWorld(), x, y, z, yaw, pitch);
    }
    public void setBackLocation(UUID uuid, Location loc) {
        backLocation.put(uuid, loc);
    }
    public Location getBackLocation(UUID uuid) {
        return backLocation.get(uuid);
    }
    public void clearBackLocation(UUID uuid) {
        backLocation.remove(uuid);
    }
}
