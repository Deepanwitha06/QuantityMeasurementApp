
package com.quantitymeasurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.DoubleBinaryOperator;

public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    // UC13: Arithmetic operation enum using lambda expressions
    private enum ArithmeticOperation {
        ADD((a, b) -> a + b),
        SUBTRACT((a, b) -> a - b),
        DIVIDE((a, b) -> {
            if (b == 0.0) {
                throw new ArithmeticException(
                        "Cannot divide by zero quantity");
            }
            return a / b;
        });

        private final DoubleBinaryOperator computation;

        ArithmeticOperation(DoubleBinaryOperator computation) {
            this.computation = computation;
        }

        private double compute(double first, double second) {
            return computation.applyAsDouble(first, second);
        }
    }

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
            throw new IllegalArgumentException(
                    "Target unit cannot be null");
        }

        if (!unit.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot convert between different measurement categories");
        }

        double baseValue = unit.convertToBaseUnit(value);
        double convertedValue =
                targetUnit.convertFromBaseUnit(baseValue);

        if (!Double.isFinite(convertedValue)) {
            throw new IllegalArgumentException(
                    "Conversion result is outside the supported numeric range");
        }

        return new Quantity<>(convertedValue, targetUnit);
    }

    // UC13: Addition using the first operand's unit
    public Quantity<U> add(Quantity<U> other) {

        double result = performBaseArithmetic(
                other, unit, true, ArithmeticOperation.ADD);

        double convertedResult = unit.convertFromBaseUnit(result);

        if (!Double.isFinite(convertedResult)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new Quantity<>(convertedResult, unit);
    }

    // UC13: Addition with an explicit target unit
    public Quantity<U> addWithTargetUnit(
            Quantity<U> other, U targetUnit) {

        double result = performBaseArithmetic(
                other, targetUnit, true, ArithmeticOperation.ADD);

        double convertedResult =
                targetUnit.convertFromBaseUnit(result);

        if (!Double.isFinite(convertedResult)) {
            throw new IllegalArgumentException(
                    "Addition result is outside the supported numeric range");
        }

        return new Quantity<>(convertedResult, targetUnit);
    }

    // UC13: Subtraction using the first operand's unit
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, unit);
    }

    // UC13: Subtraction with an explicit target unit
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {

        double result = performBaseArithmetic(
                other, targetUnit, true, ArithmeticOperation.SUBTRACT);

        double convertedResult =
                targetUnit.convertFromBaseUnit(result);

        if (!Double.isFinite(convertedResult)) {
            throw new IllegalArgumentException(
                    "Subtraction result is outside the supported numeric range");
        }

        convertedResult = roundToTwoDecimals(convertedResult);

        return new Quantity<>(convertedResult, targetUnit);
    }

    // UC13: Division returns a dimensionless double
    public double divide(Quantity<U> other) {

        return performBaseArithmetic(
                other, null, false, ArithmeticOperation.DIVIDE);
    }

    // UC14: Centralized validation helper
    private void validateArithmeticOperands(
            Quantity<U> other,
            U targetUnit,
            boolean targetUnitRequired,
            String operationName) {

        if (other == null) {
            throw new IllegalArgumentException(
                    "Quantity cannot be null");
        }

        // UC14: Check operation support
        unit.validateOperationSupport(operationName);
        other.unit.validateOperationSupport(operationName);

        if (!unit.getClass().equals(other.unit.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot perform arithmetic on different measurement categories");
        }

        if (!Double.isFinite(value)
                || !Double.isFinite(other.value)) {
            throw new IllegalArgumentException(
                    "Value must be finite");
        }

        if (targetUnitRequired) {
            if (targetUnit == null) {
                throw new IllegalArgumentException(
                        "Target unit cannot be null");
            }

            if (!unit.getClass().equals(targetUnit.getClass())) {
                throw new IllegalArgumentException(
                        "Target unit belongs to a different measurement category");
            }
        }
    }

    // UC13: Centralized base-unit arithmetic helper
    private double performBaseArithmetic(
            Quantity<U> other,
            U targetUnit,
            boolean targetUnitRequired,
            ArithmeticOperation operation) {

        validateArithmeticOperands(
                other,
                targetUnit,
                targetUnitRequired,
                operation.name().toLowerCase());

        double firstBaseValue =
                unit.convertToBaseUnit(value);

        double secondBaseValue =
                other.unit.convertToBaseUnit(other.value);

        if (!Double.isFinite(firstBaseValue)
                || !Double.isFinite(secondBaseValue)) {
            throw new IllegalArgumentException(
                    "Base unit value is outside the supported numeric range");
        }

        double result = operation.compute(
                firstBaseValue, secondBaseValue);

        if (!Double.isFinite(result)) {
            if (operation == ArithmeticOperation.DIVIDE) {
                throw new ArithmeticException(
                        "Division result is outside the supported numeric range");
            }

            throw new IllegalArgumentException(
                    "Arithmetic result is outside the supported numeric range");
        }

        return result;
    }

    // UC13: Centralized rounding helper
    private double roundToTwoDecimals(double value) {
        return BigDecimal.valueOf(value)
                .setScale(2, RoundingMode.HALF_UP)
                .doubleValue();
    }

    @Override
    public String toString() {
        return value + " " + unit.getUnitName();
    }
}
