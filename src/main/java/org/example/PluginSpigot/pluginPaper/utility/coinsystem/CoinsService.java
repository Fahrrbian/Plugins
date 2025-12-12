package org.example.PluginSpigot.pluginPaper.utility.coinsystem;

import org.bukkit.Bukkit;
import org.example.PluginSpigot.pluginPaper.utility.UtilityPlugin;
import org.jetbrains.annotations.Nullable;

import java.sql.*;
import java.util.UUID;
import java.util.function.BiConsumer;

/**
 * CoinsService.java
 * <p>
 * Created by Fabian Holtapel on 11.12.2025.
 * <p>
 * Description:
 * TODO: Beschreibung einfügen.
 */

public class CoinsService {

    private final UtilityPlugin plugin;
    private final String user;
    private final String password;
    private final String url;


    public CoinsService(UtilityPlugin plugin) {
        this.plugin = plugin;
        var cfg = plugin.getConfig().getConfigurationSection("database");
        String host = cfg.getString("host", "localhost");
        int port = cfg.getInt("port", 5432);
        String db   = cfg.getString("name", "minecraft");
        this.user = cfg.getString("user", "postgres");
        this.password = cfg.getString("password", "master");
        boolean ssl = cfg.getBoolean("ssl", false);

        this.url = "jdbc:postgresql://" + host + ":" + port + "/" + db + "?ssl=" + ssl;
        try {
            Class.forName("org.postgresql.Driver");
            plugin.getLogger().info("PostgreSQL JDBC-Treiber erfolgreich geladen.");
        } catch (ClassNotFoundException e) {
            plugin.getLogger().severe("PostgreSQL JDBC-Treiber NICHT gefunden: " + e.getMessage());
            e.printStackTrace();
        }

        initTable();
    }
    private void initTable() {
        try(Connection connection = DriverManager.getConnection(url, user, password);
            Statement st = connection.createStatement()) {
            st.execute("""
                    CREATE TABLE IF NOT EXISTS coins (
                    uuid UUID PRIMARY KEY, 
                    coins BIGINT NOT NULL DEFAULT 0); 
                    """);
            plugin.getLogger().info("Created table coins!");
        } catch (SQLException e) {
            plugin.getLogger().severe("CoinsService could not create table!" + e.getMessage());
            e.printStackTrace();
        }
    }

    private long getCoinsSync(UUID uuid) {
        long result = 0L;
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT coins FROM coins WHERE uuid =?"
             )) {
            ps.setObject(1, uuid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong("coins");
                }
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("CoinsService could not create table!" + e.getMessage());
            e.printStackTrace();
        }
        plugin.getLogger().info("[CoinsService] getCoinsSync(" + uuid + ") = " + result);
        return result;
    }
    private void setCoinsSync(UUID uuid, long amount) {
        plugin.getLogger().info("[CoinsService] setCoinsSync(" + uuid + ", " + amount + ")");
        try(Connection connection= DriverManager.getConnection(url, user, password);
            PreparedStatement ps = connection.prepareStatement("""
            insert into coins (uuid, coins)
            VALUES (?, ?)
            ON CONFLICT (uuid) DO UPDATE 
            SET coins = EXCLUDED.coins;
            """)) {
            ps.setObject(1, uuid);
            ps.setLong(2, amount);
            ps.executeUpdate();
        } catch(SQLException e) {
            plugin.getLogger().severe("CoinsService could not update table!" + e.getMessage());
            e.printStackTrace();
        }
    }
    public void getCoinsAsync(UUID uuid, java.util.function.LongConsumer consumer) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            long coins = getCoinsSync(uuid);

            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> consumer.accept(coins));
        });
    }
    public void addCoinsAsync(UUID uuid, long delta, java.util.function.LongConsumer consumer) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            long currentCoins = getCoinsSync(uuid);
            long updatedCoins = Math.max(0, currentCoins + delta);
            setCoinsSync(uuid, updatedCoins);
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> consumer.accept(updatedCoins));
        });
    }

    public void transferAsync(UUID from, UUID to, long amount,
                              java.util.function.BiConsumer<Boolean, String> callback) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            if (amount <= 0) {
                Bukkit.getScheduler().runTask(plugin, () -> callback.accept(false, "Amount must be > 0"));
                return;
            }

            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                conn.setAutoCommit(false);

                long fromCoins;
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT coins FROM coins WHERE uuid = ? FOR UPDATE")) {
                    ps.setObject(1, from);
                    try (ResultSet rs = ps.executeQuery()) {
                        fromCoins = rs.next() ? rs.getLong("coins") : 0L;
                    }
                }

                if (fromCoins < amount) {
                    conn.rollback();
                    Bukkit.getScheduler().runTask(plugin, () ->
                            callback.accept(false, "Nicht genug Coins."));
                    return;
                }

                long toCoins;
                try (PreparedStatement ps = conn.prepareStatement(
                        "SELECT coins FROM coins WHERE uuid = ? FOR UPDATE")) {
                    ps.setObject(1, to);
                    try (ResultSet rs = ps.executeQuery()) {
                        toCoins = rs.next() ? rs.getLong("coins") : 0L;
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement("""
                        INSERT INTO coins (uuid, coins)
                        VALUES (?, ?)
                        ON CONFLICT (uuid) DO UPDATE
                        SET coins = EXCLUDED.coins;
                        """)) {

                    ps.setObject(1, from);
                    ps.setLong(2, fromCoins - amount);
                    ps.executeUpdate();

                    ps.setObject(1, to);
                    ps.setLong(2, toCoins + amount);
                    ps.executeUpdate();
                }

                conn.commit();

                Bukkit.getScheduler().runTask(plugin, () ->
                        callback.accept(true, "ok"));
            } catch (SQLException e) {
                plugin.getLogger().severe("Fehler beim Transfer: " + e.getMessage());
                Bukkit.getScheduler().runTask(plugin, () ->
                        callback.accept(false, "SQL-Fehler"));
            }
        });
    }
}