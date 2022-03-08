package dev.necro.cosmetics.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import dev.necro.cosmetics.api.database.PlayerData;
import dev.necro.cosmetics.Cosmetics;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.bukkit.configuration.file.FileConfiguration;

public class Database {
    private HikariDataSource dataSource;
    private final String host;
    private final String database;
    private final String user;
    private final String pass;
    private final int port;
    private final int poolSize;
    private final int maxLifetime;
    private final boolean ssl;
    private final boolean certificateVerification;
    private final String OWNED_COSMETICS = "bwc_owned_cosmetics";
    private final String SELECTED_COSMETICS = "bwc_selected_cosmetics";
    private final String UUID = "uuid";
    private final String COSMETIC_TYPE_ID = "type_id";
    private final String COSMETIC_ID = "id";

    public Database() {
        FileConfiguration yml = Cosmetics.getInstance().getConfig();
        this.host = yml.getString("database.host");
        this.database = yml.getString("database.database");
        this.user = yml.getString("database.username");
        this.pass = yml.getString("database.password");
        this.port = yml.getInt("database.port");
        this.ssl = yml.getBoolean("database.ssl");
        this.certificateVerification = yml.getBoolean("database.verify-certificate", true);
        this.poolSize = yml.getInt("database.pool-size", 10);
        this.maxLifetime = yml.getInt("database.max-lifetime", 1800);
    }

    public boolean connect() {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setPoolName("BedWarsCosmeticsMySQLPool");
        hikariConfig.setMaximumPoolSize(this.poolSize);
        hikariConfig.setMaxLifetime(this.maxLifetime * 1000L);
        hikariConfig.setJdbcUrl("jdbc:mysql://" + this.host + ":" + this.port + "/" + this.database);
        hikariConfig.setUsername(this.user);
        hikariConfig.setPassword(this.pass);
        hikariConfig.setLeakDetectionThreshold(3000);
        hikariConfig.setConnectionTimeout(60000);
        hikariConfig.addDataSourceProperty("useSSL", String.valueOf(this.ssl));
        if (!this.certificateVerification) {
            hikariConfig.addDataSourceProperty("verifyServerCertificate", String.valueOf(false));
        }
        hikariConfig.addDataSourceProperty("characterEncoding", "utf8");
        hikariConfig.addDataSourceProperty("encoding", "UTF-8");
        hikariConfig.addDataSourceProperty("useUnicode", "true");
        hikariConfig.addDataSourceProperty("rewriteBatchedStatements", "true");
        hikariConfig.addDataSourceProperty("jdbcCompliantTruncation", "false");
        hikariConfig.addDataSourceProperty("cachePrepStmts", "true");
        hikariConfig.addDataSourceProperty("prepStmtCacheSize", "275");
        hikariConfig.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
        hikariConfig.addDataSourceProperty("socketTimeout", String.valueOf(TimeUnit.SECONDS.toMillis(30)));
        this.dataSource = new HikariDataSource(hikariConfig);
        try {
            this.dataSource.getConnection();
            return true;
        }
        catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void init() {
        try (Connection connection = this.dataSource.getConnection();){
            String sql = String.format("CREATE TABLE IF NOT EXISTS %s (%s VARCHAR(200), %s INT(20), %s INT(20));", "bwc_owned_cosmetics", "uuid", "type_id", "id");
            try (Statement statement = connection.createStatement();){
                statement.executeUpdate(sql);
            }
            sql = String.format("CREATE TABLE IF NOT EXISTS %s (%s VARCHAR(200), %s INT(20), %s INT(20));", "bwc_selected_cosmetics", "uuid", "type_id", "id");
            Statement statement = connection.createStatement();
            try {
                statement.executeUpdate(sql);
            }
            finally {
                if (statement != null) {
                    statement.close();
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PlayerData fetchData(UUID uuid) {
        PlayerData playerData = new PlayerData(uuid);
        try (Connection connection = this.dataSource.getConnection();){
            ResultSet rs;
            String sql = String.format("SELECT %s,%s FROM %s WHERE %s=?;", "type_id", "id", "bwc_selected_cosmetics", "uuid");
            try (PreparedStatement ps = connection.prepareStatement(sql);){
                ps.setString(1, uuid.toString());
                rs = ps.executeQuery();
                try {
                    while (rs.next()) {
                        playerData.setSelectedCosmetic(rs.getInt("type_id"), rs.getInt("id"));
                    }
                }
                finally {
                    if (rs != null) {
                        rs.close();
                    }
                }
            }
            sql = String.format("SELECT %s,%s FROM %s WHERE %s=?;", "type_id", "id", "bwc_owned_cosmetics", "uuid");
            PreparedStatement ps = connection.prepareStatement(sql);
            try {
                ps.setString(1, uuid.toString());
                rs = ps.executeQuery();
                try {
                    while (rs.next()) {
                        playerData.addOwnedCosmetic(rs.getInt("type_id"), rs.getInt("id"));
                    }
                }
                finally {
                    if (rs != null) {
                        rs.close();
                    }
                }
            }
            finally {
                if (ps != null) {
                    ps.close();
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return playerData;
    }

    public void saveData(PlayerData playerData) {
        try (Connection connection = this.dataSource.getConnection();){
            String sql1 = String.format("SELECT %s FROM %s WHERE %s=? AND %s=?", "id", "bwc_selected_cosmetics", "uuid", "type_id");
            playerData.getSelectedCosmeticsMap().forEach((k, v) -> {
                block27: {
                    try (PreparedStatement ps = connection.prepareStatement(sql1);){
                        ps.setString(1, playerData.getUuid().toString());
                        ps.setInt(2, (int)k);
                        try (ResultSet rs = ps.executeQuery();){
                            if (rs.next()) {
                                String sql2 = String.format("UPDATE %s SET %s=? WHERE %s=? AND %s=?", "bwc_selected_cosmetics", "id", "uuid", "type_id");
                                try (PreparedStatement ps2 = connection.prepareStatement(sql2);){
                                    ps2.setInt(1, (int)v);
                                    ps2.setString(2, playerData.getUuid().toString());
                                    ps2.setInt(3, (int)k);
                                    ps2.executeUpdate();
                                    break block27;
                                }
                            }
                            String sql3 = String.format("INSERT INTO %s (%s,%s,%s) VALUES (?,?,?)", "bwc_selected_cosmetics", "uuid", "type_id", "id");
                            try (PreparedStatement ps2 = connection.prepareStatement(sql3);){
                                ps2.setString(1, playerData.getUuid().toString());
                                ps2.setInt(2, (int)k);
                                ps2.setInt(3, (int)v);
                                ps2.executeUpdate();
                            }
                        }
                    }
                    catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });
            String sql2 = String.format("SELECT * FROM %s WHERE %s=? AND %s=? AND %s=?", "bwc_owned_cosmetics", "uuid", "type_id", "id");
            playerData.getOwnedCosmetics().keySet().forEach(k -> playerData.getOwnedCosmetics().get(k).forEach(v -> {
                block20: {
                    try (PreparedStatement ps = connection.prepareStatement(sql2);){
                        ps.setString(1, playerData.getUuid().toString());
                        ps.setInt(2, (int)k);
                        ps.setInt(3, (int)v);
                        try (ResultSet rs = ps.executeQuery();){
                            if (rs.next()) break block20;
                            String sql3 = String.format("INSERT INTO %s (%s,%s,%s) VALUES (?,?,?)", "bwc_owned_cosmetics", "uuid", "type_id", "id");
                            try (PreparedStatement ps2 = connection.prepareStatement(sql3);){
                                ps2.setString(1, playerData.getUuid().toString());
                                ps2.setInt(2, (int)k);
                                ps2.setInt(3, (int)v);
                                ps2.executeUpdate();
                            }
                        }
                    }
                    catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            }));
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

