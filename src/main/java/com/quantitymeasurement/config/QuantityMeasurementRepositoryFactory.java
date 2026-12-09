package com.quantitymeasurement.config;

import com.quantitymeasurement.repository.InMemoryQuantityMeasurementRepository;
import com.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.quantitymeasurement.repository.QuantityMeasurementRepository;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * Factory for selecting between in-memory and JDBC-backed repositories.
 */
public class QuantityMeasurementRepositoryFactory {

    private QuantityMeasurementRepositoryFactory() {
    }

    public static QuantityMeasurementRepository createRepository() {
        Properties properties =
                DatabaseConfig.loadProperties("application.properties");

        String storageType = DatabaseConfig.resolveSetting(
                "STORAGE_TYPE",
                "storage.type",
                properties,
                "memory");

        return createRepository(storageType);
    }

    public static QuantityMeasurementRepository createRepository(
            String storageType) {

        if ("mysql".equalsIgnoreCase(storageType)
                || "database".equalsIgnoreCase(storageType)
                || "jdbc".equalsIgnoreCase(storageType)) {
            DataSource dataSource = DatabaseConfig.getDataSource();
            return createDatabaseRepository(dataSource);
        }

        return new InMemoryQuantityMeasurementRepository();
    }

    public static QuantityMeasurementRepository createDatabaseRepository(
            DataSource dataSource) {

        DatabaseSchemaInitializer.initialize(dataSource);
        return new QuantityMeasurementDatabaseRepository(dataSource);
    }
}
