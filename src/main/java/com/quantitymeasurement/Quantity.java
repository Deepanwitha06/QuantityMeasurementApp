
package com.quantitymeasurement;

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

        // Prevent comparing different measurement categories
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
        if (other == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }

        if (!unit.getClass().equals(other.unit.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot add different measurement categories");
        }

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

    public Quantity<U> addWithTargetUnit(Quantity<U> other, U targetUnit) {
        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (!unit.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Target unit belongs to a different measurement category");
        }

        return this.add(other).convertTo(targetUnit);
    }

    @Override
    public String toString() {
        return value + " " + unit.getUnitName();
    }

}
