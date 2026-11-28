
package com.quantitymeasurement;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class QuantityWeight extends Quantity<WeightUnit> {

    public QuantityWeight(double value, WeightUnit unit) {
        super(value, unit);
    }

    // UC9: Normalize weight for equality comparison
    private BigDecimal getNormalizedValue() {
        double valueInKilograms =
                getUnit().convertToBaseUnit(getValue());

        return BigDecimal.valueOf(valueInKilograms)
                .setScale(9, RoundingMode.HALF_UP);
    }

    // UC9: Equality comparison
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        QuantityWeight weight = (QuantityWeight) obj;

        return getNormalizedValue()
                .equals(weight.getNormalizedValue());
    }

    // UC9: Hash code
    @Override
    public int hashCode() {
        return getNormalizedValue().hashCode();
    }

    // UC9: Unit conversion
    @Override
    public QuantityWeight convertTo(WeightUnit targetUnit) {
        Quantity<WeightUnit> converted = super.convertTo(targetUnit);

        return new QuantityWeight(
                converted.getValue(),
                converted.getUnit());
    }

    // UC9: Addition in first operand's unit
    public static QuantityWeight add(
            QuantityWeight first,
            QuantityWeight second) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        return add(first, second, first.getUnit());
    }

    // UC9: Addition with specified target unit
    public static QuantityWeight add(
            QuantityWeight first,
            QuantityWeight second,
            WeightUnit targetUnit) {

        if (first == null || second == null) {
            throw new IllegalArgumentException(
                    "Measurements cannot be null");
        }

        Quantity<WeightUnit> result =
                new Quantity<>(first.getValue(), first.getUnit())
                        .addWithTargetUnit(
                                new Quantity<>(
                                        second.getValue(), second.getUnit()),
                                targetUnit);

        return new QuantityWeight(
                result.getValue(),
                result.getUnit());
    }
}
