package com.quantitymeasurement.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request DTO for converting a quantity to a target unit.
 */
public class ConversionRequestDTO {

    @Valid
    @NotNull(message = "Quantity is required")
    private QuantityInputDTO quantity;

    @NotBlank(message = "Target unit is required")
    private String targetUnit;

    public ConversionRequestDTO() {
    }

    public ConversionRequestDTO(QuantityInputDTO quantity, String targetUnit) {
        this.quantity = quantity;
        this.targetUnit = targetUnit;
    }

    public QuantityInputDTO getQuantity() {
        return quantity;
    }

    public void setQuantity(QuantityInputDTO quantity) {
        this.quantity = quantity;
    }

    public String getTargetUnit() {
        return targetUnit;
    }

    public void setTargetUnit(String targetUnit) {
        this.targetUnit = targetUnit;
    }
}
