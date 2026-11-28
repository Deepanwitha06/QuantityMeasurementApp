
package com.quantitymeasurement;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Value must be finite");
        }

        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }

        this.value = value;
        this.unit = unit;
    }

    public double getValue() {
        return value;
    }

    public U getUnit() {
        return unit;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Quantity<?> other)) {
            return false;
        }

        if (!unit.getClass().equals(other.unit.getClass())) {
            return false;
        }

        double thisBaseValue = unit.convertToBaseUnit(value);
        double otherBaseValue =
                other.unit.convertToBaseUnit(other.value);

        return Double.compare(thisBaseValue, otherBaseValue) == 0;
    }

    @Override
    public int hashCode() {
        double baseValue = unit.convertToBaseUnit(value);

        return 31 * unit.getClass().hashCode()
                + Double.hashCode(baseValue);
    }

    public Quantity<U> convertTo(U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (!unit.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot convert between different measurement categories");
        }

        double baseValue = unit.convertToBaseUnit(value);
        double convertedValue = targetUnit.convertFromBaseUnit(baseValue);

        if (!Double.isFinite(convertedValue)) {
            throw new IllegalArgumentException(
                    "Conversion result is outside the supported numeric range");
        }

        return new Quantity<>(convertedValue, targetUnit);
    }

    public Quantity<U> add(Quantity<U> other) {
        validateOther(other, "add");

        double firstBaseValue = unit.convertToBaseUnit(value);
        double secondBaseValue =
                other.unit.convertToBaseUnit(other.value);

        double sum = firstBaseValue + secondBaseValue;
        double result = unit.convertFromBaseUnit(sum);

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new Quantity<>(result, unit);
    }

    public Quantity<U> addWithTargetUnit(
            Quantity<U> other, U targetUnit) {

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (!unit.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Target unit belongs to a different measurement category");
        }

        return this.add(other).convertTo(targetUnit);
    }

    // UC12: Subtraction with implicit target unit
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, unit);
    }

    // UC12: Subtraction with explicit target unit
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {

        validateOther(other, "subtract");

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (!unit.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Target unit belongs to a different measurement category");
        }

        double firstBaseValue = unit.convertToBaseUnit(value);
        double secondBaseValue =
                other.unit.convertToBaseUnit(other.value);

        if (!Double.isFinite(firstBaseValue)
                || !Double.isFinite(secondBaseValue)) {
            throw new IllegalArgumentException(
                    "Base unit value is outside the supported numeric range");
        }

        double difference = firstBaseValue - secondBaseValue;
        double result = targetUnit.convertFromBaseUnit(difference);

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException(
                    "Subtraction result is outside the supported numeric range");
        }

        // Round subtraction result to two decimal places
        result = BigDecimal.valueOf(result)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();

        return new Quantity<>(result, targetUnit);
    }

    // UC12: Division returns a dimensionless double
    public double divide(Quantity<U> other) {

        validateOther(other, "divide");

        double firstBaseValue = unit.convertToBaseUnit(value);
        double secondBaseValue =
                other.unit.convertToBaseUnit(other.value);

        if (!Double.isFinite(firstBaseValue)
                || !Double.isFinite(secondBaseValue)) {
            throw new IllegalArgumentException(
                    "Base unit value is outside the supported numeric range");
        }

        if (secondBaseValue == 0.0) {
            throw new ArithmeticException("Cannot divide by zero quantity");
        }

        double result = firstBaseValue / secondBaseValue;

        if (!Double.isFinite(result)) {
            throw new ArithmeticException(
                    "Division result is outside the supported numeric range");
        }

        return result;
    }

    // Common validation for arithmetic operations
    private void validateOther(Quantity<U> other, String operation) {

        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        if (!unit.getClass().equals(other.unit.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot " + operation
                            + " different measurement categories");
        }
    }

    @Override
    public String toString() {
        return value + " " + unit.getUnitName();
    }
}
