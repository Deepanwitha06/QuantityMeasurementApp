package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityArithmeticTest {

    // UC12: Subtraction tests

    @Test
    void subtractSameLengthUnits() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(4, LengthUnit.FEET);

        Quantity<LengthUnit> result = first.subtract(second);

        assertEquals(6.0, result.getValue(), 0.001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void subtractDifferentLengthUnits() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(6, LengthUnit.INCHES);

        Quantity<LengthUnit> result = first.subtract(second);

        assertEquals(9.5, result.getValue(), 0.001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void subtractWithTargetUnit() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(6, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                first.subtract(second, LengthUnit.INCHES);

        assertEquals(114.0, result.getValue(), 0.001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void subtractWeightMeasurements() {
        Quantity<WeightUnit> first =
                new Quantity<>(5, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> second =
                new Quantity<>(2, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> result = first.subtract(second);

        assertEquals(3.0, result.getValue(), 0.001);
    }

    @Test
    void subtractVolumeMeasurements() {
        Quantity<VolumeUnit> first =
                new Quantity<>(5, VolumeUnit.LITRE);
        Quantity<VolumeUnit> second =
                new Quantity<>(500, VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result = first.subtract(second);

        assertEquals(4.5, result.getValue(), 0.001);
    }

    @Test
    void subtractionCanProduceNegativeResult() {
        Quantity<LengthUnit> first =
                new Quantity<>(3, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(5, LengthUnit.FEET);

        Quantity<LengthUnit> result = first.subtract(second);

        assertEquals(-2.0, result.getValue(), 0.001);
    }

    @Test
    void subtractionDoesNotModifyOriginalQuantities() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(4, LengthUnit.FEET);

        first.subtract(second);

        assertEquals(10.0, first.getValue(), 0.001);
        assertEquals(4.0, second.getValue(), 0.001);
    }

    @Test
    void subtractionRejectsNullOperand() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> first.subtract(null)
        );
    }

    @Test
    void subtractionRejectsNullTargetUnit() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(4, LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> first.subtract(second, null)
        );
    }

    // UC12: Division tests

    @Test
    void divideSameLengthUnits() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        assertEquals(5.0, first.divide(second), 0.001);
    }

    @Test
    void divideDifferentLengthUnits() {
        Quantity<LengthUnit> first =
                new Quantity<>(24, LengthUnit.INCHES);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        assertEquals(1.0, first.divide(second), 0.001);
    }

    @Test
    void divideWeightMeasurements() {
        Quantity<WeightUnit> first =
                new Quantity<>(2, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> second =
                new Quantity<>(500, WeightUnit.GRAM);

        assertEquals(4.0, first.divide(second), 0.001);
    }

    @Test
    void divideVolumeMeasurements() {
        Quantity<VolumeUnit> first =
                new Quantity<>(1000, VolumeUnit.MILLILITRE);
        Quantity<VolumeUnit> second =
                new Quantity<>(1, VolumeUnit.LITRE);

        assertEquals(1.0, first.divide(second), 0.001);
    }

    @Test
    void divisionByZeroThrowsException() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(0, LengthUnit.FEET);

        assertThrows(
                ArithmeticException.class,
                () -> first.divide(second)
        );
    }

    @Test
    void divisionRejectsNullOperand() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> first.divide(null)
        );
    }

    @Test
    void divisionDoesNotModifyOriginalQuantities() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        first.divide(second);

        assertEquals(10.0, first.getValue(), 0.001);
        assertEquals(2.0, second.getValue(), 0.001);
    }

    @Test
    void divisionReturnsDimensionlessDouble() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        double result = first.divide(second);

        assertEquals(5.0, result, 0.001);
    }
}