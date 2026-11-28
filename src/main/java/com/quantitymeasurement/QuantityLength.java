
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
}
