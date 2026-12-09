package com.quantitymeasurement.config;

import com.quantitymeasurement.repository.InMemoryQuantityMeasurementRepository;
import com.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.quantitymeasurement.repository.QuantityMeasurementRepository;
import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementRepositoryFactoryTest {

    @Test
    void shouldCreateInMemoryRepositoryByDefault() {
        QuantityMeasurementRepository repository =
                QuantityMeasurementRepositoryFactory.createRepository();

        assertInstanceOf(InMemoryQuantityMeasurementRepository.class, repository);
    }

    @Test
    void shouldCreateInMemoryRepositoryForMemoryStorageType() {
        QuantityMeasurementRepository repository =
                QuantityMeasurementRepositoryFactory.createRepository("memory");

        assertInstanceOf(InMemoryQuantityMeasurementRepository.class, repository);
    }

    @Test
    void shouldCreateDatabaseRepositoryAndInitializeSchemaIdempotently() {
        try (HikariDataSource testDataSource = DatabaseConfig.createDataSource(
                "jdbc:h2:mem:factory_test_db;MODE=MySQL;DATABASE_TO_LOWER=TRUE",
                "sa",
                "",
                2,
                1,
                5000,
                "FactoryTestPool")) {

            DatabaseSchemaInitializer.initialize(testDataSource);
            QuantityMeasurementRepository repository =
                    QuantityMeasurementRepositoryFactory.createDatabaseRepository(
                            testDataSource);

            assertInstanceOf(
                    QuantityMeasurementDatabaseRepository.class, repository);
            assertEquals(0L, repository.count());
        }
    }
}
