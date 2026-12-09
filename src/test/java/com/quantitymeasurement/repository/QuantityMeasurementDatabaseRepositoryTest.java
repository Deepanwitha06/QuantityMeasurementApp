package com.quantitymeasurement.repository;

import com.quantitymeasurement.LengthUnit;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.config.DatabaseConfig;
import com.quantitymeasurement.config.DatabaseSchemaInitializer;
import com.quantitymeasurement.controller.QuantityMeasurementController;
import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.exception.QuantityMeasurementPersistenceException;
import com.quantitymeasurement.service.QuantityMeasurementService;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementDatabaseRepositoryTest {

    private static HikariDataSource dataSource;
    private QuantityMeasurementDatabaseRepository repository;

    @BeforeAll
    static void setUpDatabase() {
        Properties testProps =
                DatabaseConfig.loadProperties("application-test.properties");

        String jdbcUrl = DatabaseConfig.resolveSetting(
                "DB_TEST_URL",
                "db.test.url",
                testProps,
                "jdbc:h2:mem:quantity_measurement_test_db;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1");
        String username = DatabaseConfig.resolveSetting(
                "DB_TEST_USERNAME",
                "db.test.username",
                testProps,
                "sa");
        String password = DatabaseConfig.resolveSetting(
                "DB_TEST_PASSWORD",
                "db.test.password",
                testProps,
                "");
        int maxPoolSize = Integer.parseInt(DatabaseConfig.resolveSetting(
                "DB_TEST_POOL_MAX_SIZE",
                "db.test.pool.max-size",
                testProps,
                "5"));

        dataSource = DatabaseConfig.createDataSource(
                jdbcUrl,
                username,
                password,
                maxPoolSize,
                1,
                5000,
                "QuantityMeasurementTestPool");

        DatabaseSchemaInitializer.initialize(dataSource);
    }

    @BeforeEach
    void setUp() {
        repository = new QuantityMeasurementDatabaseRepository(dataSource);
        repository.deleteAll();
    }

    @Test
    void shouldSaveAndRetrieveMeasurement() {
        QuantityMeasurementEntity measurement = new QuantityMeasurementEntity(
                "ADD",
                10.0,
                "FEET",
                5.0,
                "FEET",
                15.0,
                "FEET");

        QuantityMeasurementEntity saved = repository.save(measurement);
        assertNotNull(saved.getId());

        Optional<QuantityMeasurementEntity> retrieved =
                repository.findById(saved.getId());

        assertTrue(retrieved.isPresent());
        assertEquals("ADD", retrieved.get().getOperation());
        assertEquals(10.0, retrieved.get().getFirstValue(), 0.0001);
        assertEquals("FEET", retrieved.get().getFirstUnit());
        assertEquals(5.0, retrieved.get().getSecondValue(), 0.0001);
        assertEquals("FEET", retrieved.get().getSecondUnit());
        assertEquals(15.0, retrieved.get().getResultValue(), 0.0001);
        assertEquals("FEET", retrieved.get().getResultUnit());
        assertNotNull(retrieved.get().getCreatedAt());
    }

    @Test
    void shouldRetrieveAllMeasurementsOrderedByCreatedAtDesc() {
        LocalDateTime earlier = LocalDateTime.now().minusMinutes(5);
        LocalDateTime later = LocalDateTime.now();

        repository.save(new QuantityMeasurementEntity(
                "id-1", "ADD", 10.0, "FEET", 5.0, "FEET", 15.0, "FEET", earlier));
        repository.save(new QuantityMeasurementEntity(
                "id-2", "SUBTRACT", 20.0, "FEET", 5.0, "FEET", 15.0, "FEET", later));

        List<QuantityMeasurementEntity> measurements = repository.findAll();

        assertEquals(2, measurements.size());
        assertEquals("id-2", measurements.get(0).getId());
        assertEquals("id-1", measurements.get(1).getId());
    }

    @Test
    void shouldFindMeasurementsByOperation() {
        repository.save(new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 12.0, "INCHES", 2.0, "FEET"));
        repository.save(new QuantityMeasurementEntity(
                "COMPARE", 1.0, "FEET", 12.0, "INCHES", 1.0, "boolean"));
        repository.save(new QuantityMeasurementEntity(
                "ADD", 2.0, "YARDS", 3.0, "FEET", 3.0, "YARDS"));

        List<QuantityMeasurementEntity> additions =
                repository.findByOperation("add");

        assertEquals(2, additions.size());
        assertTrue(additions.stream()
                .allMatch(item -> "ADD".equalsIgnoreCase(item.getOperation())));
    }

    @Test
    void shouldCountAndDeleteMeasurements() {
        QuantityMeasurementEntity first = repository.save(
                new QuantityMeasurementEntity(
                        "ADD", 10.0, "FEET", 5.0, "FEET", 15.0, "FEET"));
        repository.save(new QuantityMeasurementEntity(
                "DIVIDE", 10.0, "FEET", 2.0, "FEET", 5.0, "ratio"));

        assertEquals(2L, repository.count());

        repository.deleteById(first.getId());
        assertEquals(1L, repository.count());
        assertTrue(repository.findById(first.getId()).isEmpty());

        repository.deleteAll();
        assertEquals(0L, repository.count());
    }

    @Test
    void shouldPreventSqlInjectionInParameterizedQueries() {
        repository.save(new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET"));

        assertTrue(repository.findById("' OR '1'='1").isEmpty());
        assertTrue(repository.findByOperation("ADD' OR '1'='1").isEmpty());
        assertEquals(1L, repository.count());
    }

    @Test
    void shouldThrowPersistenceExceptionAndRollbackOnDuplicatePrimaryKey() {
        QuantityMeasurementEntity first = new QuantityMeasurementEntity(
                "duplicate-id",
                "ADD",
                1.0,
                "FEET",
                2.0,
                "FEET",
                3.0,
                "FEET",
                LocalDateTime.now());
        repository.save(first);

        QuantityMeasurementEntity duplicate = new QuantityMeasurementEntity(
                "duplicate-id",
                "SUBTRACT",
                5.0,
                "FEET",
                2.0,
                "FEET",
                3.0,
                "FEET",
                LocalDateTime.now());

        assertThrows(
                QuantityMeasurementPersistenceException.class,
                () -> repository.save(duplicate));
        assertEquals(1L, repository.count());
    }

    @Test
    void shouldPersistServiceAndControllerOperationsToDatabase() {
        QuantityMeasurementService service =
                new QuantityMeasurementServiceImpl(repository);
        QuantityMeasurementController controller =
                new QuantityMeasurementController(service);

        controller.compare(
                new Quantity<>(1.0, LengthUnit.FEET),
                new Quantity<>(12.0, LengthUnit.INCHES));
        controller.convert(
                new Quantity<>(24.0, LengthUnit.INCHES),
                LengthUnit.FEET);
        controller.add(
                new Quantity<>(1.0, LengthUnit.FEET),
                new Quantity<>(12.0, LengthUnit.INCHES));

        assertEquals(3L, service.getMeasurementCount());
        assertEquals(3, controller.getMeasurementHistory().size());
        assertEquals(1, controller.getMeasurementsByOperation("COMPARE").size());
        assertEquals(1, controller.getMeasurementsByOperation("CONVERT").size());
        assertEquals(1, controller.getMeasurementsByOperation("ADD").size());
    }

    @AfterAll
    static void closeDatabase() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
        }
    }
}
