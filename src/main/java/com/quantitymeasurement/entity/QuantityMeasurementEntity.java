package com.quantitymeasurement.entity;

import java.time.LocalDateTime;
import java.util.UUID;

public class QuantityMeasurementEntity {

    private final String id;
    private final String operation;
    private final double firstValue;
    private final String firstUnit;
    private final double secondValue;
    private final String secondUnit;
    private final double resultValue;
    private final String resultUnit;
    private final LocalDateTime createdAt;

    public QuantityMeasurementEntity(
            String operation,
            double firstValue,
            String firstUnit,
            double secondValue,
            String secondUnit,
            double resultValue,
            String resultUnit) {

        this.id = UUID.randomUUID().toString();
        this.operation = operation;
        this.firstValue = firstValue;
        this.firstUnit = firstUnit;
        this.secondValue = secondValue;
        this.secondUnit = secondUnit;
        this.resultValue = resultValue;
        this.resultUnit = resultUnit;
        this.createdAt = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getOperation() {
        return operation;
    }

    public double getFirstValue() {
        return firstValue;
    }

    public String getFirstUnit() {
        return firstUnit;
    }

    public double getSecondValue() {
        return secondValue;
    }

    public String getSecondUnit() {
        return secondUnit;
    }

    public double getResultValue() {
        return resultValue;
    }

    public String getResultUnit() {
        return resultUnit;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}