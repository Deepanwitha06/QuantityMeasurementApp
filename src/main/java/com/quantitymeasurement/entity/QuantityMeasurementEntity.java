package com.quantitymeasurement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "quantity_measurements",
        indexes = {
                @Index(
                        name = "idx_quantity_measurements_created_at",
                        columnList = "created_at"
                ),
                @Index(
                        name = "idx_quantity_measurements_operation",
                        columnList = "operation"
                )
        }
)
public class QuantityMeasurementEntity {

    @Id
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "operation", length = 50, nullable = false)
    private String operation;

    @Column(name = "operand1_value", nullable = false)
    private double firstValue;

    @Column(name = "first_unit", length = 50, nullable = false)
    private String firstUnit;

    @Column(name = "operand2_value", nullable = false)
    private double secondValue;

    @Column(name = "second_unit", length = 50, nullable = false)
    private String secondUnit;

    @Column(name = "result_value", nullable = false)
    private double resultValue;

    @Column(name = "result_unit", length = 50, nullable = false)
    private String resultUnit;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected QuantityMeasurementEntity() {
    }

    // Existing constructor - maintains backward compatibility
    public QuantityMeasurementEntity(
            String operation,
            double firstValue,
            String firstUnit,
            double secondValue,
            String secondUnit,
            double resultValue,
            String resultUnit) {

        this(
                UUID.randomUUID().toString(),
                operation,
                firstValue,
                firstUnit,
                secondValue,
                secondUnit,
                resultValue,
                resultUnit,
                LocalDateTime.now()
        );
    }

    // Constructor - used when retrieving records from relational database
    public QuantityMeasurementEntity(
            String id,
            String operation,
            double firstValue,
            String firstUnit,
            double secondValue,
            String secondUnit,
            double resultValue,
            String resultUnit,
            LocalDateTime createdAt) {

        this.id = id;
        this.operation = operation;
        this.firstValue = firstValue;
        this.firstUnit = firstUnit;
        this.secondValue = secondValue;
        this.secondUnit = secondUnit;
        this.resultValue = resultValue;
        this.resultUnit = resultUnit;
        this.createdAt = createdAt;
    }

    @PrePersist
    protected void onCreate() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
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
