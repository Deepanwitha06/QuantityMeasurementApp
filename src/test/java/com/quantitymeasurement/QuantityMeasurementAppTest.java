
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
}
