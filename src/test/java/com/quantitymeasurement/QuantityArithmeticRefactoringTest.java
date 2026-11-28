
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

class QuantityArithmeticRefactoringTest {

    @Test
    void additionWorksAcrossMeasurementCategories() {
        Quantity<LengthUnit> length =
                new Quantity<>(2, LengthUnit.FEET);
        Quantity<WeightUnit> weight =
                new Quantity<>(2, WeightUnit.KILOGRAM);
        Quantity<VolumeUnit> volume =
                new Quantity<>(2, VolumeUnit.LITRE);

        assertEquals(4.0,
                length.add(new Quantity<>(2, LengthUnit.FEET)).getValue(),
                0.001);
        assertEquals(4.0,
                weight.add(new Quantity<>(2, WeightUnit.KILOGRAM)).getValue(),
                0.001);
        assertEquals(4.0,
                volume.add(new Quantity<>(2, VolumeUnit.LITRE)).getValue(),
                0.001);
    }

    @Test
    void subtractionWorksAcrossMeasurementCategories() {
        Quantity<LengthUnit> length =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<WeightUnit> weight =
                new Quantity<>(5, WeightUnit.KILOGRAM);
        Quantity<VolumeUnit> volume =
                new Quantity<>(5, VolumeUnit.LITRE);

        assertEquals(6.0,
                length.subtract(new Quantity<>(4, LengthUnit.FEET)).getValue(),
                0.001);
        assertEquals(3.0,
                weight.subtract(new Quantity<>(2, WeightUnit.KILOGRAM)).getValue(),
                0.001);
        assertEquals(3.0,
                volume.subtract(new Quantity<>(2, VolumeUnit.LITRE)).getValue(),
                0.001);
    }

    @Test
    void divisionWorksAcrossMeasurementCategories() {
        assertEquals(5.0,
                new Quantity<>(10, LengthUnit.FEET)
                        .divide(new Quantity<>(2, LengthUnit.FEET)),
                0.001);

        assertEquals(5.0,
                new Quantity<>(10, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(2, WeightUnit.KILOGRAM)),
                0.001);

        assertEquals(5.0,
                new Quantity<>(10, VolumeUnit.LITRE)
                        .divide(new Quantity<>(2, VolumeUnit.LITRE)),
                0.001);
    }

    @Test
    void additionSupportsExplicitTargetUnit() {
        Quantity<LengthUnit> first =
                new Quantity<>(1, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(12, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                first.addWithTargetUnit(second, LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 0.001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void subtractionSupportsExplicitTargetUnit() {
        Quantity<LengthUnit> first =
                new Quantity<>(2, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(6, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                first.subtract(second, LengthUnit.INCHES);

        assertEquals(18.0, result.getValue(), 0.001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    @Test
    void arithmeticOperationsRejectNullOperandsConsistently() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(10, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> quantity.add(null));

        assertThrows(IllegalArgumentException.class,
                () -> quantity.subtract(null));

        assertThrows(IllegalArgumentException.class,
                () -> quantity.divide(null));
    }

    @Test
    void arithmeticOperationsRejectDifferentCategories() {
        Quantity<LengthUnit> length =
                new Quantity<>(10, LengthUnit.FEET);

        Quantity rawWeight =
                new Quantity<>(2, WeightUnit.KILOGRAM);

        assertThrows(IllegalArgumentException.class,
                () -> length.add(rawWeight));

        assertThrows(IllegalArgumentException.class,
                () -> length.subtract(rawWeight));

        assertThrows(IllegalArgumentException.class,
                () -> length.divide(rawWeight));
    }

    @Test
    void targetUnitCannotBeNull() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> first.addWithTargetUnit(second, null));

        assertThrows(IllegalArgumentException.class,
                () -> first.subtract(second, null));
    }

    @Test
    void divisionByZeroStillThrowsArithmeticException() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(0, LengthUnit.FEET);

        assertThrows(ArithmeticException.class,
                () -> first.divide(second));
    }

    @Test
    void additionPreservesExistingPrecisionBehavior() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.111, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(1.111, LengthUnit.FEET);

        assertEquals(2.222, first.add(second).getValue(), 0.0001);
    }

    @Test
    void subtractionPreservesTwoDecimalRounding() {
        Quantity<LengthUnit> first =
                new Quantity<>(2.555, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertEquals(1.56, first.subtract(second).getValue(), 0.001);
    }

    @Test
    void arithmeticDoesNotModifyOriginalQuantities() {
        Quantity<LengthUnit> first =
                new Quantity<>(10, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(2, LengthUnit.FEET);

        first.add(second);
        first.subtract(second);
        first.divide(second);

        assertEquals(10.0, first.getValue(), 0.001);
        assertEquals(2.0, second.getValue(), 0.001);
    }

    @Test
    void arithmeticOperationEnumIsPrivate() {
        Class<?>[] nestedClasses = Quantity.class.getDeclaredClasses();

        Class<?> operationEnum = null;

        for (Class<?> nestedClass : nestedClasses) {
            if (nestedClass.getSimpleName().equals("ArithmeticOperation")) {
                operationEnum = nestedClass;
                break;
            }
        }

        assertNotNull(operationEnum);
        assertTrue(operationEnum.isEnum());
        assertTrue(Modifier.isPrivate(operationEnum.getModifiers()));
    }

    @Test
    void centralizedValidationHelperIsPrivate() {
        Method method = null;

        for (Method declaredMethod : Quantity.class.getDeclaredMethods()) {
            if (declaredMethod.getName().equals("validateArithmeticOperands")) {
                method = declaredMethod;
                break;
            }
        }

        assertNotNull(method);
        assertTrue(Modifier.isPrivate(method.getModifiers()));
    }

    @Test
    void centralizedArithmeticHelperIsPrivate() throws Exception {
        Method method = null;

        for (Method declaredMethod : Quantity.class.getDeclaredMethods()) {
            if (declaredMethod.getName().equals("performBaseArithmetic")) {
                method = declaredMethod;
                break;
            }
        }

        assertNotNull(method);
        assertTrue(Modifier.isPrivate(method.getModifiers()));
    }
}
