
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
}
