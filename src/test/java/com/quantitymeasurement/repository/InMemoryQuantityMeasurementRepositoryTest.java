package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryQuantityMeasurementRepositoryTest {

    private QuantityMeasurementRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuantityMeasurementRepository();
    }

    @Test
    void testSaveMeasurement() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        "ADD", 1.0, "FEET",
                        1.0, "FEET", 2.0, "FEET"
                );

        repository.save(entity);

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testFindMeasurementById() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        "ADD", 1.0, "FEET",
                        1.0, "FEET", 2.0, "FEET"
                );

        repository.save(entity);

        assertTrue(repository.findById(entity.getId()).isPresent());
    }

    @Test
    void testFindAllMeasurements() {
        repository.save(new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET"
        ));

        repository.save(new QuantityMeasurementEntity(
                "SUBTRACT", 2.0, "FEET", 1.0, "FEET", 1.0, "FEET"
        ));

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void testDeleteMeasurementById() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        "ADD", 1.0, "FEET",
                        1.0, "FEET", 2.0, "FEET"
                );

        repository.save(entity);
        repository.deleteById(entity.getId());

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void testFindNonExistingMeasurement() {
        assertTrue(repository.findById("invalid-id").isEmpty());
    }

    @Test
    void testFindByOperationAndCountAndDeleteAll() {
        repository.save(new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET"
        ));
        repository.save(new QuantityMeasurementEntity(
                "SUBTRACT", 2.0, "FEET", 1.0, "FEET", 1.0, "FEET"
        ));

        assertEquals(2L, repository.count());
        assertEquals(1, repository.findByOperation("add").size());

        repository.deleteAll();
        assertEquals(0L, repository.count());
    }
}