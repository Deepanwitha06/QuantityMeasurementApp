package com.quantitymeasurement.service;

import com.quantitymeasurement.IMeasurable;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.entity.QuantityMeasurementEntity;

import java.util.List;
import java.util.Optional;

public interface QuantityMeasurementService {

    <U extends IMeasurable> boolean compare(
            Quantity<U> first,
            Quantity<U> second);

    <U extends IMeasurable> Quantity<U> convert(
            Quantity<U> quantity,
            U targetUnit);

    <U extends IMeasurable> Quantity<U> add(
            Quantity<U> first,
            Quantity<U> second);

    <U extends IMeasurable> Quantity<U> add(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit);

    <U extends IMeasurable> Quantity<U> subtract(
            Quantity<U> first,
            Quantity<U> second);

    <U extends IMeasurable> Quantity<U> subtract(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit);

    <U extends IMeasurable> double divide(
            Quantity<U> first,
            Quantity<U> second);

    List<QuantityMeasurementEntity> getMeasurementHistory();

    List<QuantityMeasurementEntity> getMeasurementsByOperation(String operation);

    Optional<QuantityMeasurementEntity> getMeasurementById(String id);

    void deleteMeasurementById(String id);

    void deleteAllMeasurements();

    long getMeasurementCount();

    long getMeasurementCountByOperation(String operation);
}
