
package com.quantitymeasurement;

public class QuantityLength extends Quantity<LengthUnit> {

    public QuantityLength(double value, LengthUnit unit) {
        super(value, unit);
    }

    // UC5: Convert a value from one unit to another
    public static double convert(
            double value,
            LengthUnit sourceUnit,
            LengthUnit targetUnit) {

        return new Quantity<>(value, sourceUnit)
                .convertTo(targetUnit)
                .getValue();
    }

    // UC5: Convert this quantity into the target unit
    @Override
    public QuantityLength convertTo(LengthUnit targetUnit) {
        Quantity<LengthUnit> converted = super.convertTo(targetUnit);

        return new QuantityLength(
                converted.getValue(),
                converted.getUnit());
    }

    // UC6: Add two QuantityLength objects
    public static QuantityLength add(
            QuantityLength first,
            QuantityLength second) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        Quantity<LengthUnit> result =
                new Quantity<>(first.getValue(), first.getUnit())
                        .add(new Quantity<>(
                                second.getValue(), second.getUnit()));

        return new QuantityLength(
                result.getValue(), result.getUnit());
    }

    // UC6: Add two values and return result in first operand's unit
    public static QuantityLength add(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit) {

        return add(
                new QuantityLength(firstValue, firstUnit),
                new QuantityLength(secondValue, secondUnit));
    }

    // UC7: Add two quantities with a target unit
    public static QuantityLength add(
            QuantityLength first,
            QuantityLength second,
            LengthUnit targetUnit) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        Quantity<LengthUnit> result =
                new Quantity<>(first.getValue(), first.getUnit())
                        .addWithTargetUnit(
                                new Quantity<>(
                                        second.getValue(), second.getUnit()),
                                targetUnit);

        return new QuantityLength(
                result.getValue(), result.getUnit());
    }

    // UC7: Add two values with an explicit target unit
    public static QuantityLength add(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit,
            LengthUnit targetUnit) {

        return add(
                new QuantityLength(firstValue, firstUnit),
                new QuantityLength(secondValue, secondUnit),
                targetUnit);
    }
}
