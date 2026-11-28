
package com.quantitymeasurement;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class QuantityWeight {

    private final double value;
    private final WeightUnit unit;

    // Constructor
    public QuantityWeight(double value, WeightUnit unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    private BigDecimal getNormalizedValue() {
        double valueInKilograms = unit.convertToBaseUnit(value);

        return BigDecimal.valueOf(valueInKilograms)
                .setScale(9, RoundingMode.HALF_UP);
    }
    // Equality comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        QuantityWeight weight = (QuantityWeight) obj;

        return this.getNormalizedValue()
                .equals(weight.getNormalizedValue());
    }

    // Hash code
    @Override
    public int hashCode() {
        return getNormalizedValue().hashCode();
    }

    // Unit conversion
    public QuantityWeight convertTo(WeightUnit targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        double valueInKilograms = unit.convertToBaseUnit(value);
        double convertedValue =
                targetUnit.convertFromBaseUnit(valueInKilograms);

        return new QuantityWeight(convertedValue, targetUnit);
    }

    // Readable output
    @Override
    public String toString() {
        return value + " " + unit;
    }

    // Getters
    public double getValue() {
        return value;
    }

    public WeightUnit getUnit() {
        return unit;
    }

    // Addition: result in first operand's unit
    public static QuantityWeight add(
            QuantityWeight first, QuantityWeight second) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        return add(first, second, first.unit);
    }

    // Addition: result in specified target unit
    public static QuantityWeight add(
            QuantityWeight first,
            QuantityWeight second,
            WeightUnit targetUnit) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        double firstInKilograms =
                first.unit.convertToBaseUnit(first.value);

        double secondInKilograms =
                second.unit.convertToBaseUnit(second.value);

        double sumInKilograms =
                firstInKilograms + secondInKilograms;

        if (!Double.isFinite(sumInKilograms)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        double result =
                targetUnit.convertFromBaseUnit(sumInKilograms);

        return new QuantityWeight(result, targetUnit);
    }
}
