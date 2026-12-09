package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA repository providing declarative persistence operations
 * for {@link QuantityMeasurementEntity}.
 */
public interface QuantityMeasurementJpaRepository
        extends JpaRepository<QuantityMeasurementEntity, String> {

    List<QuantityMeasurementEntity> findAllByOrderByCreatedAtDesc();

    List<QuantityMeasurementEntity> findByOperationIgnoreCaseOrderByCreatedAtDesc(
            String operation);

    long countByOperationIgnoreCase(String operation);
}
