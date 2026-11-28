
package com.quantitymeasurement;

public class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    // Equality comparison using the base unit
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
                this.unit.convertToBaseUnit(this.value);

        double otherInFeet =
                quantity.unit.convertToBaseUnit(quantity.value);

        return Double.compare(thisInFeet, otherInFeet) == 0;
    }

    // UC5: Convert a value from one unit to another
    public static double convert(
            double value,
            LengthUnit sourceUnit,
            LengthUnit targetUnit) {

        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (sourceUnit == null || targetUnit == null) {
            throw new IllegalArgumentException("Units cannot be null");
        }

        double valueInBaseUnit =
                sourceUnit.convertToBaseUnit(value);

        double result =
                targetUnit.convertFromBaseUnit(valueInBaseUnit);

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Conversion result is outside the supported numeric range");
        }

        return result;
    }

    // UC5: Convert this quantity into the target unit
    public QuantityLength convertTo(LengthUnit targetUnit) {
        double convertedValue =
                convert(this.value, this.unit, targetUnit);

        return new QuantityLength(convertedValue, targetUnit);
    }

    @Override
    public String toString() {
        return value + " " + unit;
    }

    public double getValue() {
        return value;
    }

    public LengthUnit getUnit() {
        return unit;
    }

    // UC6: Add two QuantityLength objects
    public static QuantityLength add(
            QuantityLength first,
            QuantityLength second) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        return add(
                first.value, first.unit,
                second.value, second.unit);
    }

    // UC6: Add two values and return result in first operand's unit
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

        double firstInFeet =
                firstUnit.convertToBaseUnit(firstValue);

        double secondInFeet =
                secondUnit.convertToBaseUnit(secondValue);

        double sumInFeet = firstInFeet + secondInFeet;

        double result =
                firstUnit.convertFromBaseUnit(sumInFeet);

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new QuantityLength(result, firstUnit);
    }

    // UC7: Add two QuantityLength objects with target unit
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

        if (firstUnit == null
                || secondUnit == null
                || targetUnit == null) {
            throw new IllegalArgumentException(
                    "Units cannot be null");
        }

        double firstInFeet =
                firstUnit.convertToBaseUnit(firstValue);

        double secondInFeet =
                secondUnit.convertToBaseUnit(secondValue);

        double sumInFeet = firstInFeet + secondInFeet;

        double result =
                targetUnit.convertFromBaseUnit(sumInFeet);

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new QuantityLength(result, targetUnit);
    }
}
