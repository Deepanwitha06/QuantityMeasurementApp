package com.quantitymeasurement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for binary quantity operations (compare, add, subtract, divide).
 */
public class BinaryQuantityRequestDTO {

    @Valid
    @NotNull(message = "First quantity is required")
    private QuantityInputDTO firstQuantity;

    @Valid
    @NotNull(message = "Second quantity is required")
    private QuantityInputDTO secondQuantity;

    private String targetUnit;

    public BinaryQuantityRequestDTO() {
    }

    public BinaryQuantityRequestDTO(
            QuantityInputDTO firstQuantity,
            QuantityInputDTO secondQuantity,
            String targetUnit) {
        this.firstQuantity = firstQuantity;
        this.secondQuantity = secondQuantity;
        this.targetUnit = targetUnit;
    }

    public QuantityInputDTO getFirstQuantity() {
        return firstQuantity;
    }

    public void setFirstQuantity(QuantityInputDTO firstQuantity) {
        this.firstQuantity = firstQuantity;
    }

    public QuantityInputDTO getSecondQuantity() {
        return secondQuantity;
    }

    public void setSecondQuantity(QuantityInputDTO secondQuantity) {
        this.secondQuantity = secondQuantity;
    }

    public String getTargetUnit() {
        return targetUnit;
    }

    public void setTargetUnit(String targetUnit) {
        this.targetUnit = targetUnit;
    }
}
