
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

}
