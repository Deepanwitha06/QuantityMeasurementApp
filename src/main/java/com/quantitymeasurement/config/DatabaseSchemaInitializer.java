package com.quantitymeasurement.config;

import com.quantitymeasurement.exception.QuantityMeasurementPersistenceException;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the relational database schema required for quantity measurements.
 */
public class DatabaseSchemaInitializer {

    private static final String DEFAULT_SCHEMA_SQL = """
            CREATE TABLE IF NOT EXISTS quantity_measurements (
                id VARCHAR(36) PRIMARY KEY,
                operation VARCHAR(50) NOT NULL,
                operand1_value DOUBLE NOT NULL,
                first_unit VARCHAR(50) NOT NULL,
                operand2_value DOUBLE NOT NULL,
                second_unit VARCHAR(50) NOT NULL,
                result_value DOUBLE NOT NULL,
                result_unit VARCHAR(50) NOT NULL,
                created_at DATETIME(6) NOT NULL,
                INDEX idx_quantity_measurements_created_at (created_at),
                INDEX idx_quantity_measurements_operation (operation)
            )
            """;

    private DatabaseSchemaInitializer() {
    }

    public static void initialize(DataSource dataSource) {
        if (dataSource == null) {
            throw new IllegalArgumentException("DataSource cannot be null");
        }

        String sql = loadSchemaSql();

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {

            for (String ddl : sql.split(";")) {
                String trimmed = ddl.trim();
                if (!trimmed.isEmpty()) {
                    statement.execute(trimmed);
                }
            }

        } catch (SQLException exception) {
            throw new QuantityMeasurementPersistenceException(
                    "Failed to initialize database schema",
                    exception);
        }
    }

    private static String loadSchemaSql() {
        try (InputStream input = DatabaseSchemaInitializer.class
                .getClassLoader()
                .getResourceAsStream("schema.sql")) {
            if (input != null) {
                return new String(input.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException ignored) {
            // Fall back to embedded DDL
        }
        return DEFAULT_SCHEMA_SQL;
    }
}
