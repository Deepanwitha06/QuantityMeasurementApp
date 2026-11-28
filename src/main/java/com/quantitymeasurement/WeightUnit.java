
package com.quantitymeasurement;

public enum WeightUnit implements IMeasurable {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    // Convert this unit into the base unit (kilogram)
    @Override
    public double convertToBaseUnit(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        double result = value * conversionFactor;

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Conversion result is outside the supported numeric range");
        }

        return result;
    }

    // Convert from the base unit (kilogram) into this unit
    @Override
    public double convertFromBaseUnit(double baseValue) {
        if (!Double.isFinite(baseValue)) {
            throw new IllegalArgumentException("Base value must be finite");
        }

        double result = baseValue / conversionFactor;

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Conversion result is outside the supported numeric range");
        }

        return result;
    }

    @Override
    public String getUnitName() {
        return name();
    }
}
