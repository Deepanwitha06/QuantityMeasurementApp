package com.quantitymeasurement.service;

import com.quantitymeasurement.IMeasurable;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.QuantityMeasurementRepository;

import java.util.List;
import java.util.Optional;

public class QuantityMeasurementServiceImpl
        implements QuantityMeasurementService {

    private final QuantityMeasurementRepository repository;

    public QuantityMeasurementServiceImpl(
            QuantityMeasurementRepository repository) {
        this.repository = repository;
    }

    @Override
    public <U extends IMeasurable> boolean compare(
            Quantity<U> first,
            Quantity<U> second) {

        boolean result = first.equals(second);

        saveMeasurement("COMPARE", first, second,
                result ? 1.0 : 0.0, "boolean");

        return result;
    }

    @Override
    public <U extends IMeasurable> Quantity<U> convert(
            Quantity<U> quantity,
            U targetUnit) {

        Quantity<U> result = quantity.convertTo(targetUnit);

        saveMeasurement("CONVERT", quantity, null,
                result.getValue(), targetUnit.getUnitName());

        return result;
    }

    @Override
    public <U extends IMeasurable> Quantity<U> add(
            Quantity<U> first,
            Quantity<U> second) {

        Quantity<U> result = first.add(second);

        saveMeasurement("ADD", first, second,
                result.getValue(), result.getUnit().getUnitName());

        return result;
    }

    @Override
    public <U extends IMeasurable> Quantity<U> add(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result =
                first.addWithTargetUnit(second, targetUnit);

        saveMeasurement("ADD", first, second,
                result.getValue(), targetUnit.getUnitName());

        return result;
    }

    @Override
    public <U extends IMeasurable> Quantity<U> subtract(
            Quantity<U> first,
            Quantity<U> second) {

        Quantity<U> result = first.subtract(second);

        saveMeasurement("SUBTRACT", first, second,
                result.getValue(), result.getUnit().getUnitName());

        return result;
    }

    @Override
    public <U extends IMeasurable> Quantity<U> subtract(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result = first.subtract(second, targetUnit);

        saveMeasurement("SUBTRACT", first, second,
                result.getValue(), targetUnit.getUnitName());

        return result;
    }

    @Override
    public <U extends IMeasurable> double divide(
            Quantity<U> first,
            Quantity<U> second) {

        double result = first.divide(second);

        saveMeasurement("DIVIDE", first, second, result, "ratio");

        return result;
    }

    @Override
    public List<QuantityMeasurementEntity> getMeasurementHistory() {
        return repository.findAll();
    }

    @Override
    public List<QuantityMeasurementEntity> getMeasurementsByOperation(
            String operation) {
        return repository.findByOperation(operation);
    }

    @Override
    public Optional<QuantityMeasurementEntity> getMeasurementById(String id) {
        return repository.findById(id);
    }

    @Override
    public void deleteMeasurementById(String id) {
        repository.deleteById(id);
    }

    @Override
    public long getMeasurementCount() {
        return repository.count();
    }

    private <U extends IMeasurable> void saveMeasurement(
            String operation,
            Quantity<U> first,
            Quantity<U> second,
            double result,
            String resultUnit) {

        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        operation,
                        first.getValue(),
                        first.getUnit().getUnitName(),
                        second == null ? 0.0 : second.getValue(),
                        second == null ? "N/A" :
                                second.getUnit().getUnitName(),
                        result,
                        resultUnit
                );

        repository.save(entity);
    }
}