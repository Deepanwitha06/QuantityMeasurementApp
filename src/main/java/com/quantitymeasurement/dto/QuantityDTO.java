package com.quantitymeasurement.dto;

public class QuantityDTO {

    private double value;
    private String unit;
    private String category;

    public QuantityDTO() {
    }

    public QuantityDTO(
            double value,
            String unit,
            String category) {
        this.value = value;
        this.unit = unit;
        this.category = category;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}