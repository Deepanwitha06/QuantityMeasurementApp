package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;

import java.util.List;
import java.util.Optional;

public interface QuantityMeasurementRepository {

    QuantityMeasurementEntity save(
            QuantityMeasurementEntity measurement);

    List<QuantityMeasurementEntity> findAll();

    Optional<QuantityMeasurementEntity> findById(String id);

    List<QuantityMeasurementEntity> findByOperation(String operation);

    long count();

    void deleteById(String id);

    void deleteAll();
}
