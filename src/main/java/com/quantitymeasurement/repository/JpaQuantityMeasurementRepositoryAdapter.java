package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.exception.QuantityMeasurementPersistenceException;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA adapter implementing {@link QuantityMeasurementRepository}
 * so the service layer stays compatible with in-memory, JDBC, and JPA storage.
 */
@Repository
@Primary
public class JpaQuantityMeasurementRepositoryAdapter
        implements QuantityMeasurementRepository {

    private final QuantityMeasurementJpaRepository jpaRepository;

    public JpaQuantityMeasurementRepositoryAdapter(
            QuantityMeasurementJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public QuantityMeasurementEntity save(QuantityMeasurementEntity measurement) {
        if (measurement == null) {
            throw new QuantityMeasurementPersistenceException(
                    "Measurement entity cannot be null");
        }
        return jpaRepository.save(measurement);
    }

    @Override
    public List<QuantityMeasurementEntity> findAll() {
        return jpaRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public Optional<QuantityMeasurementEntity> findById(String id) {
        if (id == null) {
            return Optional.empty();
        }
        return jpaRepository.findById(id);
    }

    @Override
    public List<QuantityMeasurementEntity> findByOperation(String operation) {
        if (operation == null) {
            return List.of();
        }
        return jpaRepository.findByOperationIgnoreCaseOrderByCreatedAtDesc(
                operation);
    }

    @Override
    public long count() {
        return jpaRepository.count();
    }

    @Override
    public void deleteById(String id) {
        if (id != null) {
            jpaRepository.deleteById(id);
        }
    }

    @Override
    public void deleteAll() {
        jpaRepository.deleteAll();
    }
}
