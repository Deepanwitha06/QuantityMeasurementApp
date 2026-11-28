
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    @Test
    void testEquality_SameValue() {
        QuantityMeasurementApp.Feet feet1 =
                new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 =
                new QuantityMeasurementApp.Feet(1.0);

        assertTrue(feet1.equals(feet2));
    }

    @Test
    void testEquality_DifferentValue() {
        QuantityMeasurementApp.Feet feet1 =
                new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2 =
                new QuantityMeasurementApp.Feet(2.0);

        assertFalse(feet1.equals(feet2));
    }

    @Test
    void testEquality_NullComparison() {
        QuantityMeasurementApp.Feet feet =
                new QuantityMeasurementApp.Feet(1.0);

        assertFalse(feet.equals(null));
    }

    @Test
    void testEquality_NonNumericInput() {
        QuantityMeasurementApp.Feet feet =
                new QuantityMeasurementApp.Feet(1.0);

        assertFalse(feet.equals("1.0"));
    }

    @Test
    void testEquality_SameReference() {
        QuantityMeasurementApp.Feet feet =
                new QuantityMeasurementApp.Feet(1.0);

        assertTrue(feet.equals(feet));
    }
    @Test
    void givenSameInchesValue_WhenCompared_ShouldReturnTrue() {
        QuantityMeasurementApp.Inches inches1 =
                new QuantityMeasurementApp.Inches(1.0);

        QuantityMeasurementApp.Inches inches2 =
                new QuantityMeasurementApp.Inches(1.0);

        assertEquals(inches1, inches2);
    }

    @Test
    void givenDifferentInchesValues_WhenCompared_ShouldReturnFalse() {
        QuantityMeasurementApp.Inches inches1 =
                new QuantityMeasurementApp.Inches(1.0);

        QuantityMeasurementApp.Inches inches2 =
                new QuantityMeasurementApp.Inches(2.0);

        assertNotEquals(inches1, inches2);
    }

    @Test
    void givenNull_WhenComparedWithInches_ShouldReturnFalse() {
        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        assertNotEquals(inches, null);
    }

    @Test
    void givenDifferentObject_WhenComparedWithInches_ShouldReturnFalse() {
        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        assertNotEquals(inches, "1.0");
    }

    @Test
    void givenSameInchesReference_WhenCompared_ShouldReturnTrue() {
        QuantityMeasurementApp.Inches inches =
                new QuantityMeasurementApp.Inches(1.0);

        assertEquals(inches, inches);
    }


    @Test
    void givenOneFootAndTwelveInches_WhenCompared_ShouldReturnTrue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    @Test
    void givenTwelveInchesAndOneFoot_WhenCompared_ShouldReturnTrue() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(inches, feet);
    }

    @Test
    void givenSameFeetValues_WhenCompared_ShouldReturnTrue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(q1, q2);
    }

    @Test
    void givenSameInchesValues_WhenCompared_ShouldReturnTrue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength q2 = new QuantityLength(1.0, LengthUnit.INCHES);

        assertEquals(q1, q2);
    }

    @Test
    void givenDifferentFeetValues_WhenCompared_ShouldReturnFalse() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(2.0, LengthUnit.FEET);

        assertNotEquals(q1, q2);
    }

    @Test
    void givenDifferentInchesQuantity_WhenCompared_ShouldReturnFalse() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength q2 = new QuantityLength(2.0, LengthUnit.INCHES);

        assertNotEquals(q1, q2);
    }

    @Test
    void givenNull_WhenCompared_ShouldReturnFalse() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(q1, null);
    }

    @Test
    void givenDifferentObject_WhenCompared_ShouldReturnFalse() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(q1, "1.0");
    }

    @Test
    void givenSameReference_WhenCompared_ShouldReturnTrue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(q1, q1);
    }

    @Test
    void givenNullUnit_WhenCreated_ShouldThrowException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityLength(1.0, null)
        );
    }


    @Test
    void givenSameYardValues_WhenCompared_ShouldReturnTrue() {
        QuantityLength yard1 = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength yard2 = new QuantityLength(1.0, LengthUnit.YARDS);

        assertEquals(yard1, yard2);
    }

    @Test
    void givenDifferentYardValues_WhenCompared_ShouldReturnFalse() {
        QuantityLength yard1 = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength yard2 = new QuantityLength(2.0, LengthUnit.YARDS);

        assertNotEquals(yard1, yard2);
    }

    @Test
    void givenOneYardAndThreeFeet_WhenCompared_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength feet = new QuantityLength(3.0, LengthUnit.FEET);

        assertEquals(yard, feet);
        assertEquals(feet, yard);
    }

    @Test
    void givenOneYardAndThirtySixInches_WhenCompared_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength inches = new QuantityLength(36.0, LengthUnit.INCHES);

        assertEquals(yard, inches);
        assertEquals(inches, yard);
    }

    @Test
    void givenOneYardAndTwoFeet_WhenCompared_ShouldReturnFalse() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        QuantityLength feet = new QuantityLength(2.0, LengthUnit.FEET);

        assertNotEquals(yard, feet);
    }

    @Test
    void givenSameYardReference_WhenCompared_ShouldReturnTrue() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);

        assertEquals(yard, yard);
    }

    @Test
    void givenNull_WhenComparedWithYard_ShouldReturnFalse() {
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);

        assertNotEquals(yard, null);
    }


    @Test
    void givenSameCentimeterValues_WhenCompared_ShouldReturnTrue() {
        QuantityLength cm1 = new QuantityLength(2.0, LengthUnit.CENTIMETERS);
        QuantityLength cm2 = new QuantityLength(2.0, LengthUnit.CENTIMETERS);

        assertEquals(cm1, cm2);
    }

    @Test
    void givenDifferentCentimeterValues_WhenCompared_ShouldReturnFalse() {
        QuantityLength cm1 = new QuantityLength(2.0, LengthUnit.CENTIMETERS);
        QuantityLength cm2 = new QuantityLength(3.0, LengthUnit.CENTIMETERS);

        assertNotEquals(cm1, cm2);
    }

    @Test
    void givenOneCentimeterAndEquivalentInches_WhenCompared_ShouldReturnTrue() {
        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETERS);
        QuantityLength inches = new QuantityLength(0.393701, LengthUnit.INCHES);

        assertEquals(cm, inches);
        assertEquals(inches, cm);
    }

    @Test
    void givenOneCentimeterAndOneFoot_WhenCompared_ShouldReturnFalse() {
        QuantityLength cm = new QuantityLength(1.0, LengthUnit.CENTIMETERS);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(cm, feet);
    }

    @Test
    void givenSameCentimeterReference_WhenCompared_ShouldReturnTrue() {
        QuantityLength cm = new QuantityLength(2.0, LengthUnit.CENTIMETERS);

        assertEquals(cm, cm);
    }

    @Test
    void givenNull_WhenComparedWithCentimeter_ShouldReturnFalse() {
        QuantityLength cm = new QuantityLength(2.0, LengthUnit.CENTIMETERS);

        assertNotEquals(cm, null);
    }

    @Test
    void givenTwoYardsAndEquivalentFeetAndInches_WhenCompared_ShouldReturnTrue() {
        QuantityLength yards = new QuantityLength(2.0, LengthUnit.YARDS);
        QuantityLength feet = new QuantityLength(6.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(72.0, LengthUnit.INCHES);

        assertEquals(yards, feet);
        assertEquals(feet, inches);
        assertEquals(yards, inches);
    }

    // UC5: Unit-to-Unit Conversion Tests

    @Test
    void givenOneFeet_WhenConvertedToInches_ShouldReturnTwelveInches() {
        assertEquals(12.0,
                QuantityLength.convert(1, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    @Test
    void givenTwentyFourInches_WhenConvertedToFeet_ShouldReturnTwoFeet() {
        assertEquals(2.0,
                QuantityLength.convert(24, LengthUnit.INCHES, LengthUnit.FEET),
                1e-6);
    }

    @Test
    void givenThreeYards_WhenConvertedToFeet_ShouldReturnNineFeet() {
        assertEquals(9.0,
                QuantityLength.convert(3, LengthUnit.YARDS, LengthUnit.FEET),
                1e-6);
    }

    @Test
    void givenOneYard_WhenConvertedToInches_ShouldReturnThirtySixInches() {
        assertEquals(36.0,
                QuantityLength.convert(1, LengthUnit.YARDS, LengthUnit.INCHES),
                1e-6);
    }

    @Test
    void givenSixFeet_WhenConvertedToYards_ShouldReturnTwoYards() {
        assertEquals(2.0,
                QuantityLength.convert(6, LengthUnit.FEET, LengthUnit.YARDS),
                1e-6);
    }

    @Test
    void givenTwoPointFiveFourCentimeters_WhenConvertedToInches_ShouldReturnOneInch() {
        assertEquals(1.0,
                QuantityLength.convert(2.54, LengthUnit.CENTIMETERS, LengthUnit.INCHES),
                1e-6);
    }

    @Test
    void givenZeroFeet_WhenConvertedToInches_ShouldReturnZero() {
        assertEquals(0.0,
                QuantityLength.convert(0, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    @Test
    void givenNegativeOneFeet_WhenConvertedToInches_ShouldReturnNegativeTwelve() {
        assertEquals(-12.0,
                QuantityLength.convert(-1, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    @Test
    void givenFiveFeet_WhenConvertedToSameUnit_ShouldReturnFiveFeet() {
        assertEquals(5.0,
                QuantityLength.convert(5, LengthUnit.FEET, LengthUnit.FEET),
                1e-6);
    }

    @Test
    void givenYards_WhenConvertedToInchesAndBack_ShouldReturnOriginalValue() {
        double inches = QuantityLength.convert(
                2.5, LengthUnit.YARDS, LengthUnit.INCHES);

        double yards = QuantityLength.convert(
                inches, LengthUnit.INCHES, LengthUnit.YARDS);

        assertEquals(2.5, yards, 1e-6);
    }

    @Test
    void givenNaNValue_WhenConverted_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.convert(
                        Double.NaN, LengthUnit.FEET, LengthUnit.INCHES));
    }

    @Test
    void givenInfiniteValue_WhenConverted_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.convert(
                        Double.POSITIVE_INFINITY, LengthUnit.FEET, LengthUnit.INCHES));
    }

    @Test
    void givenNullSourceUnit_WhenConverted_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.convert(1, null, LengthUnit.INCHES));
    }

    @Test
    void givenNullTargetUnit_WhenConverted_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.convert(1, LengthUnit.FEET, null));
    }

    @Test
    void givenQuantity_WhenConvertedToTargetUnit_ShouldReturnNewQuantity() {
        QuantityLength quantity = new QuantityLength(2, LengthUnit.FEET);

        QuantityLength converted = quantity.convertTo(LengthUnit.INCHES);

        assertEquals(24.0, converted.getValue(), 1e-6);
        assertEquals("24.0 INCHES", converted.toString());
    }

    // UC6: Addition of Two Length Units

    @Test
    void testAddition_SameUnit_FeetPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(2.0, LengthUnit.FEET));

        assertEquals(3.0, result.getValue(), 1e-6);
        assertEquals("FEET", result.toString().split(" ")[1]);
    }

    @Test
    void testAddition_SameUnit_InchPlusInch() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(6.0, LengthUnit.INCHES),
                new QuantityLength(6.0, LengthUnit.INCHES));

        assertEquals(12.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES));

        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals("2.0 FEET", result.toString());
    }

    @Test
    void testAddition_CrossUnit_InchesPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.FEET));

        assertEquals(24.0, result.getValue(), 1e-6);
        assertEquals("24.0 INCHES", result.toString());
    }

    @Test
    void testAddition_CrossUnit_YardsPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET));

        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CrossUnit_CentimetersPlusInches() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(2.54, LengthUnit.CENTIMETERS),
                new QuantityLength(1.0, LengthUnit.INCHES));

        assertEquals(5.08, result.getValue(), 1e-5);
    }

    @Test
    void testAddition_Commutativity() {
        QuantityLength first = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES));

        QuantityLength second = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.FEET));

        assertEquals(2.0, first.getValue(), 1e-6);
        assertEquals(24.0, second.getValue(), 1e-6);

        // Compare both results in the same unit
        assertEquals(first.getValue(),
                second.convertTo(LengthUnit.FEET).getValue(), 1e-6);
    }

    @Test
    void testAddition_WithZero() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(0.0, LengthUnit.INCHES));

        assertEquals(5.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_NegativeValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(-2.0, LengthUnit.FEET));

        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_NullSecondOperand() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        new QuantityLength(1.0, LengthUnit.FEET), null));
    }

    @Test
    void testAddition_NullFirstOperand() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        null, new QuantityLength(1.0, LengthUnit.FEET)));
    }

    @Test
    void testAddition_NaNValue() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        Double.NaN, LengthUnit.FEET,
                        1.0, LengthUnit.FEET));
    }

    @Test
    void testAddition_InfiniteValue() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        1.0, LengthUnit.FEET,
                        Double.POSITIVE_INFINITY, LengthUnit.FEET));
    }

    @Test
    void testAddition_NullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        1.0, null, 2.0, LengthUnit.FEET));
    }

    @Test
    void testAddition_LargeValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1e6, LengthUnit.FEET),
                new QuantityLength(1e6, LengthUnit.FEET));

        assertEquals(2e6, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_SmallValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(0.001, LengthUnit.FEET),
                new QuantityLength(0.002, LengthUnit.FEET));

        assertEquals(0.003, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_OriginalMeasurementsRemainUnchanged() {
        QuantityLength first = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength second = new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength.add(first, second);

        assertEquals(1.0, first.getValue(), 1e-6);
        assertEquals(12.0, second.getValue(), 1e-6);
    }
    // UC7: Addition with Target Unit Specification

    @Test
    void testAddition_TargetFeet() {
        QuantityLength result = QuantityLength.add(
                1, LengthUnit.FEET,
                12, LengthUnit.INCHES,
                LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_TargetInches() {
        QuantityLength result = QuantityLength.add(
                1, LengthUnit.FEET,
                12, LengthUnit.INCHES,
                LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_TargetYards() {
        QuantityLength result = QuantityLength.add(
                1, LengthUnit.FEET,
                12, LengthUnit.INCHES,
                LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_TargetCentimeters() {
        QuantityLength result = QuantityLength.add(
                2.54, LengthUnit.CENTIMETERS,
                1, LengthUnit.INCHES,
                LengthUnit.CENTIMETERS);

        assertEquals(5.08, result.getValue(), 1e-5);
    }

    @Test
    void testAddition_TargetSameAsFirstUnit() {
        QuantityLength result = QuantityLength.add(
                2, LengthUnit.YARDS,
                3, LengthUnit.FEET,
                LengthUnit.YARDS);

        assertEquals(3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_TargetSameAsSecondUnit() {
        QuantityLength result = QuantityLength.add(
                2, LengthUnit.YARDS,
                3, LengthUnit.FEET,
                LengthUnit.FEET);

        assertEquals(9.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_CommutativityWithTargetUnit() {
        QuantityLength result1 = QuantityLength.add(
                1, LengthUnit.FEET,
                12, LengthUnit.INCHES,
                LengthUnit.YARDS);

        QuantityLength result2 = QuantityLength.add(
                12, LengthUnit.INCHES,
                1, LengthUnit.FEET,
                LengthUnit.YARDS);

        assertEquals(result1.getValue(), result2.getValue(), 1e-6);
    }

    @Test
    void testAddition_WithZeroValueAndTargetUnit() {
        QuantityLength result = QuantityLength.add(
                5, LengthUnit.FEET,
                0, LengthUnit.INCHES,
                LengthUnit.YARDS);

        assertEquals(5.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_WithNegativeValueAndTargetUnit() {
        QuantityLength result = QuantityLength.add(
                5, LengthUnit.FEET,
                -2, LengthUnit.FEET,
                LengthUnit.INCHES);

        assertEquals(36.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_WithLargeValuesAndTargetUnit() {
        QuantityLength result = QuantityLength.add(
                1000, LengthUnit.FEET,
                500, LengthUnit.FEET,
                LengthUnit.INCHES);

        assertEquals(18000.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_WithSmallValuesAndTargetUnit() {
        QuantityLength result = QuantityLength.add(
                12, LengthUnit.INCHES,
                12, LengthUnit.INCHES,
                LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
    }

    @Test
    void testAddition_WithNullTargetUnit() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.add(
                        1, LengthUnit.FEET,
                        12, LengthUnit.INCHES,
                        null));
    }

    @Test
    void testAddition_WithNullMeasurementObject() {
        QuantityLength first =
                new QuantityLength(1, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.add(first, null, LengthUnit.FEET));
    }

    @Test
    void testAddition_WithNullSourceUnit() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.add(
                        1, null,
                        12, LengthUnit.INCHES,
                        LengthUnit.FEET));
    }

    @Test
    void testAddition_WithRawValuesAndTargetUnit() {
        QuantityLength result = QuantityLength.add(
                1, LengthUnit.YARDS,
                3, LengthUnit.FEET,
                LengthUnit.YARDS);

        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // UC8: Standalone LengthUnit Enum Tests

    @Test
    void testLengthUnitEnum_FeetConstant() {
        assertEquals(1.0, LengthUnit.FEET.getConversionFactor(), 1e-6);
    }

    @Test
    void testLengthUnitEnum_InchesConstant() {
        assertEquals(1.0 / 12.0,
                LengthUnit.INCHES.getConversionFactor(), 1e-6);
    }

    @Test
    void testLengthUnitEnum_YardsConstant() {
        assertEquals(3.0, LengthUnit.YARDS.getConversionFactor(), 1e-6);
    }

    @Test
    void testLengthUnitEnum_CentimetersConstant() {
        assertEquals(0.393701 / 12.0,
                LengthUnit.CENTIMETERS.getConversionFactor(), 1e-6);
    }

    // Convert units into base unit (feet)

    @Test
    void testConvertToBaseUnit_FeetToFeet() {
        assertEquals(5.0,
                LengthUnit.FEET.convertToBaseUnit(5.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_InchesToFeet() {
        assertEquals(1.0,
                LengthUnit.INCHES.convertToBaseUnit(12.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_YardsToFeet() {
        assertEquals(3.0,
                LengthUnit.YARDS.convertToBaseUnit(1.0), 1e-6);
    }

    @Test
    void testConvertToBaseUnit_CentimetersToFeet() {
        assertEquals(1.0,
                LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), 1e-5);
    }

    // Convert from base unit (feet) into other units

    @Test
    void testConvertFromBaseUnit_FeetToFeet() {
        assertEquals(2.0,
                LengthUnit.FEET.convertFromBaseUnit(2.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToInches() {
        assertEquals(12.0,
                LengthUnit.INCHES.convertFromBaseUnit(1.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToYards() {
        assertEquals(1.0,
                LengthUnit.YARDS.convertFromBaseUnit(3.0), 1e-6);
    }

    @Test
    void testConvertFromBaseUnit_FeetToCentimeters() {
        assertEquals(30.48,
                LengthUnit.CENTIMETERS.convertFromBaseUnit(1.0), 1e-4);
    }

    // UC8: QuantityLength delegation and backward compatibility

    @Test
    void testQuantityLengthRefactored_Equality() {
        QuantityLength feet =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength inches =
                new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    @Test
    void testQuantityLengthRefactored_ConvertTo() {
        QuantityLength feet =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength result = feet.convertTo(LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 1e-6);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void testQuantityLengthRefactored_Add() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength result = QuantityLength.add(first, second);

        assertEquals(2.0, result.getValue(), 1e-6);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testQuantityLengthRefactored_AddWithTargetUnit() {
        QuantityLength result = QuantityLength.add(
                1.0, LengthUnit.FEET,
                12.0, LengthUnit.INCHES,
                LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 1e-6);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    @Test
    void testQuantityLengthRefactored_NullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityLength(1.0, null));
    }

    @Test
    void testQuantityLengthRefactored_InvalidValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityLength(Double.NaN, LengthUnit.FEET));
    }

    @Test
    void testRoundTripConversion_RefactoredDesign() {
        QuantityLength original =
                new QuantityLength(2.54, LengthUnit.CENTIMETERS);

        QuantityLength converted =
                original.convertTo(LengthUnit.INCHES);

        QuantityLength convertedBack =
                converted.convertTo(LengthUnit.CENTIMETERS);

        assertEquals(original.getValue(),
                convertedBack.getValue(), 1e-4);
    }
    // ==================== UC9: WEIGHT MEASUREMENT TESTS ====================

// 1. Equality Tests

    @Test
    void testWeightEquality_SameKilogramValues() {
        QuantityWeight first = new QuantityWeight(5.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(5.0, WeightUnit.KILOGRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_SameGramValues() {
        QuantityWeight first = new QuantityWeight(500.0, WeightUnit.GRAM);
        QuantityWeight second = new QuantityWeight(500.0, WeightUnit.GRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_SamePoundValues() {
        QuantityWeight first = new QuantityWeight(2.0, WeightUnit.POUND);
        QuantityWeight second = new QuantityWeight(2.0, WeightUnit.POUND);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_KilogramAndGram() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(1000.0, WeightUnit.GRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_GramAndKilogram() {
        QuantityWeight first = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight second = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_KilogramAndPound() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(
                1.0 / WeightUnit.POUND.getConversionFactor(),
                WeightUnit.POUND);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_PoundAndGram() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.POUND);
        QuantityWeight second = new QuantityWeight(453.592, WeightUnit.GRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_DifferentValues() {
        QuantityWeight first = new QuantityWeight(5.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(6.0, WeightUnit.KILOGRAM);

        assertNotEquals(first, second);
    }

    @Test
    void testWeightEquality_WithNullObject() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertNotEquals(weight, null);
    }

    @Test
    void testWeightEquality_SameObjectReference() {
        QuantityWeight weight = new QuantityWeight(5.0, WeightUnit.KILOGRAM);

        assertEquals(weight, weight);
    }

    @Test
    void testWeightEquality_ZeroAcrossUnits() {
        QuantityWeight first = new QuantityWeight(0.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(0.0, WeightUnit.GRAM);

        assertEquals(first, second);
    }

    @Test
    void testWeightEquality_NegativeValuesAcrossUnits() {
        QuantityWeight first = new QuantityWeight(-1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(-1000.0, WeightUnit.GRAM);

        assertEquals(first, second);
    }

// 2. Weight Conversion Tests

    @Test
    void testWeightConversion_KilogramToGram() {
        QuantityWeight weight = new QuantityWeight(2.0, WeightUnit.KILOGRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.GRAM);

        assertEquals(2000.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    @Test
    void testWeightConversion_PoundToKilogram() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.POUND);

        QuantityWeight result = weight.convertTo(WeightUnit.KILOGRAM);

        assertEquals(0.453592, result.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    void testWeightConversion_KilogramToPound() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.POUND);

        assertEquals(1.0 / 0.453592, result.getValue(), 1e-6);
        assertEquals(WeightUnit.POUND, result.getUnit());
    }

    @Test
    void testWeightConversion_GramToPound() {
        QuantityWeight weight = new QuantityWeight(1000.0, WeightUnit.GRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.POUND);

        assertEquals(1.0 / 0.453592, result.getValue(), 1e-6);
        assertEquals(WeightUnit.POUND, result.getUnit());
    }

    @Test
    void testWeightConversion_SameUnit() {
        QuantityWeight weight = new QuantityWeight(5.0, WeightUnit.KILOGRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.KILOGRAM);

        assertEquals(5.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    void testWeightConversion_ZeroValue() {
        QuantityWeight weight = new QuantityWeight(0.0, WeightUnit.KILOGRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.GRAM);

        assertEquals(0.0, result.getValue(), 1e-6);
    }

    @Test
    void testWeightConversion_NegativeValue() {
        QuantityWeight weight = new QuantityWeight(-2.0, WeightUnit.KILOGRAM);

        QuantityWeight result = weight.convertTo(WeightUnit.GRAM);

        assertEquals(-2000.0, result.getValue(), 1e-6);
    }

    @Test
    void testWeightConversion_RoundTrip() {
        QuantityWeight original = new QuantityWeight(2.5, WeightUnit.KILOGRAM);

        QuantityWeight converted = original.convertTo(WeightUnit.GRAM);
        QuantityWeight convertedBack = converted.convertTo(WeightUnit.KILOGRAM);

        assertEquals(original.getValue(), convertedBack.getValue(), 1e-6);
    }

// 3. Weight Addition Tests

    @Test
    void testWeightAddition_SameUnit() {
        QuantityWeight first = new QuantityWeight(2.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(3.0, WeightUnit.KILOGRAM);

        QuantityWeight result = QuantityWeight.add(first, second);

        assertEquals(5.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    void testWeightAddition_KilogramAndGram() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(500.0, WeightUnit.GRAM);

        QuantityWeight result = QuantityWeight.add(first, second);

        assertEquals(1.5, result.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    void testWeightAddition_PoundAndKilogram() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.POUND);
        QuantityWeight second = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight result = QuantityWeight.add(first, second);

        assertEquals(
                1.0 + (1.0 / 0.453592),
                result.getValue(), 1e-6);
        assertEquals(WeightUnit.POUND, result.getUnit());
    }

    @Test
    void testWeightAddition_WithTargetGramUnit() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(500.0, WeightUnit.GRAM);

        QuantityWeight result = QuantityWeight.add(
                first, second, WeightUnit.GRAM);

        assertEquals(1500.0, result.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    @Test
    void testWeightAddition_WithTargetPoundUnit() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight result = QuantityWeight.add(
                first, second, WeightUnit.POUND);

        assertEquals(2.0 / 0.453592, result.getValue(), 1e-6);
        assertEquals(WeightUnit.POUND, result.getUnit());
    }

    @Test
    void testWeightAddition_ZeroValues() {
        QuantityWeight first = new QuantityWeight(0.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(0.0, WeightUnit.GRAM);

        QuantityWeight result = QuantityWeight.add(first, second);

        assertEquals(0.0, result.getValue(), 1e-6);
    }

    @Test
    void testWeightAddition_NegativeValues() {
        QuantityWeight first = new QuantityWeight(-2.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(-500.0, WeightUnit.GRAM);

        QuantityWeight result = QuantityWeight.add(first, second);

        assertEquals(-2.5, result.getValue(), 1e-6);
    }

    @Test
    void testWeightAddition_OriginalObjectsRemainUnchanged() {
        QuantityWeight first = new QuantityWeight(2.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(500.0, WeightUnit.GRAM);

        QuantityWeight.add(first, second);

        assertEquals(2.0, first.getValue(), 1e-6);
        assertEquals(500.0, second.getValue(), 1e-6);
    }

    @Test
    void testWeightAddition_TargetUnitDoesNotChangeOriginalObjects() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(500.0, WeightUnit.GRAM);

        QuantityWeight.add(first, second, WeightUnit.POUND);

        assertEquals(1.0, first.getValue(), 1e-6);
        assertEquals(500.0, second.getValue(), 1e-6);
    }

// 4. Validation Tests

    @Test
    void testWeightConstructor_WithNullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(1.0, null));
    }

    @Test
    void testWeightConstructor_WithNaNValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM));
    }

    @Test
    void testWeightConstructor_WithPositiveInfinity() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(Double.POSITIVE_INFINITY, WeightUnit.KILOGRAM));
    }

    @Test
    void testWeightConstructor_WithNegativeInfinity() {
        assertThrows(IllegalArgumentException.class,
                () -> new QuantityWeight(Double.NEGATIVE_INFINITY, WeightUnit.KILOGRAM));
    }

    @Test
    void testWeightConversion_WithNullTargetUnit() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertThrows(IllegalArgumentException.class,
                () -> weight.convertTo(null));
    }

    @Test
    void testWeightAddition_WithNullFirstMeasurement() {
        QuantityWeight second = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityWeight.add(null, second));
    }

    @Test
    void testWeightAddition_WithNullSecondMeasurement() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityWeight.add(first, null));
    }

// 5. Weight and Length Category Type-Safety Tests

    @Test
    void testWeightIsNotEqualToLength() {
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(weight, length);
    }

    @Test
    void testLengthIsNotEqualToWeight() {
        QuantityLength length = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityWeight weight = new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertNotEquals(length, weight);
    }

// 6. HashCode Tests

    @Test
    void testWeightHashCode_EqualMeasurements() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(1000.0, WeightUnit.GRAM);

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void testWeightHashCode_HashSetRemovesDuplicates() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(1000.0, WeightUnit.GRAM);

        java.util.HashSet<QuantityWeight> weights = new java.util.HashSet<>();

        weights.add(first);
        weights.add(second);

        assertEquals(1, weights.size());
    }

    // UC10: Generic Quantity Tests

    @Test
    void testGenericLengthEquality() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertEquals(first, second);
    }

    @Test
    void testGenericWeightEquality() {
        Quantity<WeightUnit> first =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        assertEquals(first, second);
    }

    @Test
    void testGenericLengthConversion() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(2.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                quantity.convertTo(LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void testGenericWeightConversion() {
        Quantity<WeightUnit> quantity =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> result =
                quantity.convertTo(WeightUnit.GRAM);

        assertEquals(1000.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    @Test
    void testGenericLengthAddition() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result = first.add(second);

        assertEquals(2.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    @Test
    void testGenericWeightAddition() {
        Quantity<WeightUnit> first =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> second =
                new Quantity<>(500.0, WeightUnit.GRAM);

        Quantity<WeightUnit> result = first.add(second);

        assertEquals(1.5, result.getValue(), 0.000001);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    @Test
    void testGenericAdditionWithTargetUnit() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                first.addWithTargetUnit(second, LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void testGenericQuantityDifferentCategoriesAreNotEqual() {
        Quantity<LengthUnit> length =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<WeightUnit> weight =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        assertNotEquals(length, weight);
    }

    @Test
    void testGenericQuantityHashCode() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertEquals(first.hashCode(), second.hashCode());
    }


}
