
package com.quantitymeasurement;

public class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        QuantityLength quantity = (QuantityLength) obj;

        double thisInFeet =
                this.value * this.unit.getConversionFactor();

        double otherInFeet =
                quantity.value * quantity.unit.getConversionFactor();

        return Double.compare(thisInFeet, otherInFeet) == 0;
    }

    /**
     * Converts a value from one length unit to another.
     *
     * @param value the measurement value
     * @param sourceUnit the original unit
     * @param targetUnit the unit to convert into
     * @return converted measurement value
     * @throws IllegalArgumentException if value is not finite
     *         or either unit is null
     */
    public static double convert(double value, LengthUnit sourceUnit,
                                 LengthUnit targetUnit) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (sourceUnit == null || targetUnit == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }

        double valueInFeet = value * sourceUnit.getConversionFactor();

        return valueInFeet / targetUnit.getConversionFactor();
    }

    /**
     * Converts this quantity into the specified target unit.
     *
     * @param targetUnit the unit to convert into
     * @return a new QuantityLength with the converted value
     */
    public QuantityLength convertTo(LengthUnit targetUnit) {

        double convertedValue = convert(this.value, this.unit, targetUnit);

        return new QuantityLength(convertedValue, targetUnit);
    }


    @Override
    public String toString() {
        return value + " " + unit;
    }

    public double getValue() {
        return value;
    }

    // UC6: Add two QuantityLength objects
    public static QuantityLength add(
            QuantityLength first, QuantityLength second) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        return add(
                first.value, first.unit,
                second.value, second.unit);
    }

    // UC6: Add two values with their respective units
    public static QuantityLength add(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit) {

        if (!Double.isFinite(firstValue)
                || !Double.isFinite(secondValue)) {
            throw new IllegalArgumentException(
                    "Measurement values must be finite");
        }

        if (firstUnit == null || secondUnit == null) {
            throw new IllegalArgumentException(
                    "Units cannot be null");
        }

        // Convert both measurements into feet
        double firstInFeet =
                firstValue * firstUnit.getConversionFactor();

        double secondInFeet =
                secondValue * secondUnit.getConversionFactor();

        // Add measurements in the common base unit
        double sumInFeet = firstInFeet + secondInFeet;

        // Convert result into the first operand's unit
        double result =
                sumInFeet / firstUnit.getConversionFactor();

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new QuantityLength(result, firstUnit);
    }

    // UC7: Add two QuantityLength objects with an explicit target unit
    public static QuantityLength add(
            QuantityLength first,
            QuantityLength second,
            LengthUnit targetUnit) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        return add(
                first.value, first.unit,
                second.value, second.unit,
                targetUnit);
    }

    // UC7: Add two values with an explicit target unit
    public static QuantityLength add(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit,
            LengthUnit targetUnit) {

        if (!Double.isFinite(firstValue)
                || !Double.isFinite(secondValue)) {
            throw new IllegalArgumentException(
                    "Measurement values must be finite");
        }

        if (firstUnit == null || secondUnit == null || targetUnit == null) {
            throw new IllegalArgumentException(
                    "Units cannot be null");
        }

        // Convert both values into the common base unit: feet
        double firstInFeet =
                firstValue * firstUnit.getConversionFactor();

        double secondInFeet =
                secondValue * secondUnit.getConversionFactor();

        // Add both measurements
        double sumInFeet = firstInFeet + secondInFeet;

        // Convert the sum into the explicitly requested target unit
        double result =
                sumInFeet / targetUnit.getConversionFactor();

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new QuantityLength(result, targetUnit);
    }
    public LengthUnit getUnit() {
        return unit;
    }

}
