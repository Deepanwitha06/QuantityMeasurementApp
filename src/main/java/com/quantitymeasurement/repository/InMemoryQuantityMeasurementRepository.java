package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryQuantityMeasurementRepository
        implements QuantityMeasurementRepository {

    private final List<QuantityMeasurementEntity> measurements =
            new ArrayList<>();

    @Override
    public QuantityMeasurementEntity save(
            QuantityMeasurementEntity measurement) {

        measurements.add(measurement);
        return measurement;
    }

    @Override
    public List<QuantityMeasurementEntity> findAll() {
        return new ArrayList<>(measurements);
    }

    @Override
    public Optional<QuantityMeasurementEntity> findById(String id) {
        return measurements.stream()
                .filter(measurement -> measurement.getId().equals(id))
                .findFirst();
    }

    @Override
    public void deleteById(String id) {
        measurements.removeIf(
                measurement -> measurement.getId().equals(id));
    }
}