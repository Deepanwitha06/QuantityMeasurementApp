package com.quantitymeasurement.model;

public class QuantityModel {

    private double value;
    private String unitName;
    private String category;

    public QuantityModel(
            double value,
            String unitName,
            String category) {
        this.value = value;
        this.unitName = unitName;
        this.category = category;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}