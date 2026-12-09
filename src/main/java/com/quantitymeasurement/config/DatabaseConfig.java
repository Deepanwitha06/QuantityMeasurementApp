package com.quantitymeasurement.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Manages HikariCP connection pooling and database configuration loading.
 */
public class DatabaseConfig {

    private static final String DEFAULT_PROPERTIES_FILE =
            "application.properties";
    private static HikariDataSource dataSource;

    private DatabaseConfig() {
    }

    public static synchronized DataSource getDataSource() {
        if (dataSource == null || dataSource.isClosed()) {
            Properties properties = loadProperties(DEFAULT_PROPERTIES_FILE);

            String jdbcUrl = resolveSetting(
                    "DB_URL",
                    "db.url",
                    properties,
                    "jdbc:mysql://localhost:3306/quantity_measurement_db");
            String username = resolveSetting(
                    "DB_USERNAME",
                    "db.username",
                    properties,
                    "root");
            String password = resolveSetting(
                    "DB_PASSWORD",
                    "db.password",
                    properties,
                    "");
            int maxPoolSize = Integer.parseInt(resolveSetting(
                    "DB_POOL_MAX_SIZE",
                    "db.pool.max-size",
                    properties,
                    "10"));
            int minIdle = Integer.parseInt(resolveSetting(
                    "DB_POOL_MIN_IDLE",
                    "db.pool.min-idle",
                    properties,
                    "2"));
            long connectionTimeout = Long.parseLong(resolveSetting(
                    "DB_CONNECTION_TIMEOUT",
                    "db.pool.connection-timeout",
                    properties,
                    "30000"));

            dataSource = createDataSource(
                    jdbcUrl,
                    username,
                    password,
                    maxPoolSize,
                    minIdle,
                    connectionTimeout,
                    "QuantityMeasurementPool");
        }

        return dataSource;
    }

    /**
     * Builds a configured HikariCP DataSource for either production or test environments.
     */
    public static HikariDataSource createDataSource(
            String jdbcUrl,
            String username,
            String password,
            int maxPoolSize,
            int minIdle,
            long connectionTimeoutMs,
            String poolName) {

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(maxPoolSize);
        config.setMinimumIdle(minIdle);
        config.setConnectionTimeout(connectionTimeoutMs);
        config.setPoolName(poolName);
        return new HikariDataSource(config);
    }

    public static Properties loadProperties(String resourceName) {
        Properties properties = new Properties();
        try (InputStream input = DatabaseConfig.class
                .getClassLoader()
                .getResourceAsStream(resourceName)) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException ignored) {
            // Fall back to defaults / environment variables
        }
        return properties;
    }

    public static String resolveSetting(
            String envKey,
            String propKey,
            Properties properties,
            String defaultValue) {

        String sysProp = System.getProperty(propKey);
        if (sysProp != null && !sysProp.isBlank()) {
            return sysProp;
        }

        String envValue = System.getenv(envKey);
        if (envValue != null) {
            return envValue;
        }

        return properties.getProperty(propKey, defaultValue);
    }

    public static synchronized void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            dataSource = null;
        }
    }
}
