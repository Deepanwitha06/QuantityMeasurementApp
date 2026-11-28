package com.quantitymeasurement.controller;

import com.quantitymeasurement.LengthUnit;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.repository.InMemoryQuantityMeasurementRepository;
import com.quantitymeasurement.repository.QuantityMeasurementRepository;
import com.quantitymeasurement.service.QuantityMeasurementService;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementControllerTest {

    private QuantityMeasurementController controller;
    private QuantityMeasurementRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryQuantityMeasurementRepository();

        QuantityMeasurementService service =
                new QuantityMeasurementServiceImpl(repository);

        controller = new QuantityMeasurementController(service);
    }

    @Test
    void testCompareEqualMeasurements() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertTrue(controller.compare(first, second));
    }

    @Test
    void testConvertInchesToFeet() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(12.0, LengthUnit.INCHES);

        QuantityDTO result =
                controller.convert(quantity, LengthUnit.FEET);

        assertEquals(1.0, result.getValue(), 0.0001);
        assertEquals("FEET", result.getUnit());
    }

    @Test
    void testAddition() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        QuantityDTO result = controller.add(first, second);

        assertEquals(2.0, result.getValue(), 0.0001);
    }

    @Test
    void testSubtraction() {
        Quantity<LengthUnit> first =
                new Quantity<>(2.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(12.0, LengthUnit.INCHES);

        QuantityDTO result = controller.subtract(first, second);

        assertEquals(1.0, result.getValue(), 0.0001);
    }

    @Test
    void testDivision() {
        Quantity<LengthUnit> first =
                new Quantity<>(2.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertEquals(2.0, controller.divide(first, second), 0.0001);
    }

    @Test
    void testMeasurementIsSavedInRepository() {
        Quantity<LengthUnit> first =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> second =
                new Quantity<>(1.0, LengthUnit.FEET);

        controller.add(first, second);

        assertEquals(1, repository.findAll().size());
        assertEquals(
                "ADD",
                repository.findAll().get(0).getOperation()
        );
    }
}