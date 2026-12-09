
package com.quantitymeasurement;

public class QuantityMeasurementApp {

    // UC1: Feet Measurement Equality
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Feet feet = (Feet) obj;

            return Double.compare(this.value, feet.value) == 0;
        }
    }

    // UC2: Inches Measurement Equality
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }

            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            Inches inches = (Inches) obj;

            return Double.compare(this.value, inches.value) == 0;
        }
    }

    // UC5: Length Conversion using raw values
    public static double demonstrateLengthConversion(
            double value, LengthUnit sourceUnit, LengthUnit targetUnit) {

        QuantityLength quantity =
                new QuantityLength(value, sourceUnit);

        QuantityLength convertedQuantity =
                quantity.convertTo(targetUnit);

        System.out.println("Converted Measurement: " + convertedQuantity);

        return convertedQuantity.getValue();
    }

    // UC5: Length Conversion using an existing object
    public static double demonstrateLengthConversion(
            QuantityLength quantity, LengthUnit targetUnit) {

        QuantityLength convertedQuantity =
                quantity.convertTo(targetUnit);

        System.out.println("Converted Measurement: " + convertedQuantity);

        return convertedQuantity.getValue();
    }

    // UC5: Length Equality
    public static boolean demonstrateLengthEquality(
            QuantityLength first, QuantityLength second) {

        boolean result = first.equals(second);

        System.out.println("Measurements Equal: " + result);

        return result;
    }

    // UC5: Length Comparison using raw values
    public static boolean demonstrateLengthComparison(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit) {

        QuantityLength first =
                new QuantityLength(firstValue, firstUnit);

        QuantityLength second =
                new QuantityLength(secondValue, secondUnit);

        return demonstrateLengthEquality(first, second);
    }

    // UC6: Length Addition
    public static QuantityLength demonstrateLengthAddition(
            QuantityLength first, QuantityLength second) {

        QuantityLength result = QuantityLength.add(first, second);

        System.out.println("Addition Result: " + result);

        return result;
    }

    // UC6: Length Addition using raw values
    public static QuantityLength demonstrateLengthAddition(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit) {

        QuantityLength result = QuantityLength.add(
                firstValue, firstUnit,
                secondValue, secondUnit);

        System.out.println("Addition Result: " + result);

        return result;
    }

    // UC7: Length Addition with target unit
    public static QuantityLength demonstrateLengthAddition(
            QuantityLength first,
            QuantityLength second,
            LengthUnit targetUnit) {

        QuantityLength result =
                QuantityLength.add(first, second, targetUnit);

        System.out.println("Addition Result: " + result);

        return result;
    }

    // UC7: Length Addition using raw values and target unit
    public static QuantityLength demonstrateLengthAddition(
            double firstValue, LengthUnit firstUnit,
            double secondValue, LengthUnit secondUnit,
            LengthUnit targetUnit) {

        QuantityLength result = QuantityLength.add(
                firstValue, firstUnit,
                secondValue, secondUnit,
                targetUnit);

        System.out.println("Addition Result: " + result);

        return result;
    }

    // UC9: Weight Equality Demonstration
    public void demonstrateWeightEquality(
            QuantityWeight first, QuantityWeight second) {

        System.out.println("Weight Equality: " + first.equals(second));
    }

    // UC9: Weight Conversion Demonstration
    public QuantityWeight demonstrateWeightConversion(
            QuantityWeight weight, WeightUnit targetUnit) {

        QuantityWeight result = weight.convertTo(targetUnit);

        System.out.println("Weight Conversion: " + result);

        return result;
    }

    // UC9: Weight Addition Demonstration
    public QuantityWeight demonstrateWeightAddition(
            QuantityWeight first, QuantityWeight second) {

        QuantityWeight result = QuantityWeight.add(first, second);

        System.out.println("Weight Addition: " + result);

        return result;
    }

    // UC9: Weight Addition with Target Unit
    public QuantityWeight demonstrateWeightAddition(
            QuantityWeight first,
            QuantityWeight second,
            WeightUnit targetUnit) {

        QuantityWeight result =
                QuantityWeight.add(first, second, targetUnit);

        System.out.println("Weight Addition with Target Unit: " + result);

        return result;
    }

    // UC10: Generic Equality for all measurement categories
    public static boolean demonstrateEquality(
            Quantity<?> first, Quantity<?> second) {

        boolean result = first.equals(second);

        System.out.println("Measurements Equal: " + result);

        return result;
    }

    // UC10: Generic Unit Conversion
    public static <U extends IMeasurable> Quantity<U>
    demonstrateConversion(Quantity<U> quantity, U targetUnit) {

        Quantity<U> result = quantity.convertTo(targetUnit);

        System.out.println("Converted Measurement: " + result);

        return result;
    }

    // UC10: Generic Addition in the first operand's unit
    public static <U extends IMeasurable> Quantity<U>
    demonstrateAddition(Quantity<U> first, Quantity<U> second) {

        Quantity<U> result = first.add(second);

        System.out.println("Addition Result: " + result);

        return result;
    }

    // UC10: Generic Addition with an explicit target unit
    public static <U extends IMeasurable> Quantity<U>
    demonstrateAddition(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result =
                first.addWithTargetUnit(second, targetUnit);

        System.out.println("Addition Result: " + result);

        return result;
    }
    // UC12: Generic Subtraction in the first operand's unit
    public static <U extends IMeasurable> Quantity<U>
    demonstrateSubtraction(Quantity<U> first, Quantity<U> second) {

        Quantity<U> result = first.subtract(second);

        System.out.println("Subtraction Result: " + result);

        return result;
    }

    // UC12: Generic Subtraction with an explicit target unit
    public static <U extends IMeasurable> Quantity<U>
    demonstrateSubtraction(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result = first.subtract(second, targetUnit);

        System.out.println("Subtraction Result: " + result);

        return result;
    }

    // UC12: Generic Division
    public static <U extends IMeasurable> double
    demonstrateDivision(Quantity<U> first, Quantity<U> second) {

        double result = first.divide(second);

        System.out.println("Division Result: " + result);

        return result;
    }


    public static void main(String[] args) {

        com.quantitymeasurement.repository.QuantityMeasurementRepository
                repository =
                com.quantitymeasurement.config
                        .QuantityMeasurementRepositoryFactory
                        .createRepository();

        com.quantitymeasurement.service.QuantityMeasurementService
                service =
                new com.quantitymeasurement.service
                        .QuantityMeasurementServiceImpl(repository);

        com.quantitymeasurement.controller.QuantityMeasurementController
                controller =
                new com.quantitymeasurement.controller
                        .QuantityMeasurementController(service);

        System.out.println("Quantity Measurement Application Started");
        System.out.println("N-Tier Architecture Initialized Successfully");
        System.out.println("Repository Initialized: "
                + repository.getClass().getSimpleName());
    }

}
