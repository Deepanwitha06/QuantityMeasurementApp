
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureMeasurementTest {

    @Test
    void testCelsiusToFahrenheitConversion() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(100, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                celsius.convertTo(TemperatureUnit.FAHRENHEIT);

        assertEquals(212.0, fahrenheit.getValue(), 0.001);
    }

    @Test
    void testFahrenheitToCelsiusConversion() {
        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> celsius =
                fahrenheit.convertTo(TemperatureUnit.CELSIUS);

        assertEquals(0.0, celsius.getValue(), 0.001);
    }

    @Test
    void testCelsiusToKelvinConversion() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> kelvin =
                celsius.convertTo(TemperatureUnit.KELVIN);

        assertEquals(273.15, kelvin.getValue(), 0.001);
    }

    @Test
    void testKelvinToCelsiusConversion() {
        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(273.15, TemperatureUnit.KELVIN);

        Quantity<TemperatureUnit> celsius =
                kelvin.convertTo(TemperatureUnit.CELSIUS);

        assertEquals(0.0, celsius.getValue(), 0.001);
    }

    @Test
    void testFahrenheitToKelvinConversion() {
        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> kelvin =
                fahrenheit.convertTo(TemperatureUnit.KELVIN);

        assertEquals(273.15, kelvin.getValue(), 0.001);
    }

    @Test
    void testEqualTemperaturesInDifferentUnits() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(273.15, TemperatureUnit.KELVIN);

        assertEquals(celsius, fahrenheit);
        assertEquals(celsius, kelvin);
    }

    @Test
    void testNegativeFortyCelsiusEqualsFahrenheit() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(-40, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(-40, TemperatureUnit.FAHRENHEIT);

        assertEquals(celsius, fahrenheit);
    }

    @Test
    void testTemperatureAdditionNotSupported() {
        Quantity<TemperatureUnit> first =
                new Quantity<>(20, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(30, TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.add(second)
        );
    }

    @Test
    void testTemperatureSubtractionNotSupported() {
        Quantity<TemperatureUnit> first =
                new Quantity<>(30, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(20, TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.subtract(second)
        );
    }

    @Test
    void testTemperatureDivisionNotSupported() {
        Quantity<TemperatureUnit> first =
                new Quantity<>(30, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(10, TemperatureUnit.CELSIUS);

        assertThrows(
                UnsupportedOperationException.class,
                () -> first.divide(second)
        );
    }

    @Test
    void testTemperatureDoesNotSupportArithmetic() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertFalse(TemperatureUnit.FAHRENHEIT.supportsArithmetic());
        assertFalse(TemperatureUnit.KELVIN.supportsArithmetic());
    }

    @Test
    void testLengthSupportsArithmeticByDefault() {
        assertTrue(LengthUnit.FEET.supportsArithmetic());
    }

    @Test
    void testWeightSupportsArithmeticByDefault() {
        assertTrue(WeightUnit.KILOGRAM.supportsArithmetic());
    }

    @Test
    void testTemperatureOperationValidation() {
        UnsupportedOperationException exception =
                assertThrows(
                        UnsupportedOperationException.class,
                        () -> TemperatureUnit.CELSIUS
                                .validateOperationSupport("addition")
                );

        assertTrue(exception.getMessage().contains("Temperature"));
    }

    @Test
    void testTemperatureRoundTripConversion() {
        Quantity<TemperatureUnit> original =
                new Quantity<>(25, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> converted =
                original.convertTo(TemperatureUnit.FAHRENHEIT)
                        .convertTo(TemperatureUnit.CELSIUS);

        assertEquals(25.0, converted.getValue(), 0.001);
    }
}
