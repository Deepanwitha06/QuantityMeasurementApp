package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class QuantityMeasurementJpaRepositoryTest {

    @Autowired
    private QuantityMeasurementJpaRepository jpaRepository;

    private JpaQuantityMeasurementRepositoryAdapter adapter;

    @BeforeEach
    void setUp() {
        jpaRepository.deleteAll();
        adapter = new JpaQuantityMeasurementRepositoryAdapter(jpaRepository);
    }

    @Test
    void shouldSaveAndFindEntityById() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 12.0, "INCHES", 2.0, "FEET");

        QuantityMeasurementEntity saved = adapter.save(entity);
        Optional<QuantityMeasurementEntity> found = adapter.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("ADD", found.get().getOperation());
        assertEquals(2.0, found.get().getResultValue(), 0.0001);
        assertEquals("FEET", found.get().getResultUnit());
    }

    @Test
    void shouldReturnHistoryOrderedByCreatedAtDesc() {
        LocalDateTime earlier = LocalDateTime.now().minusMinutes(10);
        LocalDateTime later = LocalDateTime.now();

        adapter.save(new QuantityMeasurementEntity(
                "id-early", "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET", earlier));
        adapter.save(new QuantityMeasurementEntity(
                "id-late", "SUBTRACT", 5.0, "FEET", 2.0, "FEET", 3.0, "FEET", later));

        List<QuantityMeasurementEntity> all = adapter.findAll();

        assertEquals(2, all.size());
        assertEquals("id-late", all.get(0).getId());
        assertEquals("id-early", all.get(1).getId());
    }

    @Test
    void shouldFindAndCountByOperationIgnoringCase() {
        adapter.save(new QuantityMeasurementEntity(
                "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET"));
        adapter.save(new QuantityMeasurementEntity(
                "ADD", 2.0, "YARDS", 1.0, "YARDS", 3.0, "YARDS"));
        adapter.save(new QuantityMeasurementEntity(
                "DIVIDE", 10.0, "FEET", 2.0, "FEET", 5.0, "ratio"));

        List<QuantityMeasurementEntity> additions = adapter.findByOperation("add");

        assertEquals(2, additions.size());
        assertEquals(2L, jpaRepository.countByOperationIgnoreCase("add"));
        assertEquals(3L, adapter.count());
    }
}
