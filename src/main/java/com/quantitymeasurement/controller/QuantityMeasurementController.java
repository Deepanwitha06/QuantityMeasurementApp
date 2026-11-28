package com.quantitymeasurement.controller;

import com.quantitymeasurement.IMeasurable;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.model.QuantityModel;
import com.quantitymeasurement.service.QuantityMeasurementService;

public class QuantityMeasurementController {

    private final QuantityMeasurementService service;

    public QuantityMeasurementController(
            QuantityMeasurementService service) {
        this.service = service;
    }

    public <U extends IMeasurable> boolean compare(
            Quantity<U> first,
            Quantity<U> second) {
        return service.compare(first, second);
    }

    public <U extends IMeasurable> QuantityDTO convert(
            Quantity<U> quantity,
            U targetUnit) {

        Quantity<U> result = service.convert(quantity, targetUnit);

        return new QuantityDTO(
                result.getValue(),
                result.getUnit().getUnitName(),
                result.getUnit().getClass().getSimpleName()
        );
    }

    public <U extends IMeasurable> QuantityDTO add(
            Quantity<U> first,
            Quantity<U> second) {

        Quantity<U> result = service.add(first, second);

        return toDTO(result);
    }

    public <U extends IMeasurable> QuantityDTO add(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result = service.add(first, second, targetUnit);

        return toDTO(result);
    }

    public <U extends IMeasurable> QuantityDTO subtract(
            Quantity<U> first,
            Quantity<U> second) {

        Quantity<U> result = service.subtract(first, second);

        return toDTO(result);
    }

    public <U extends IMeasurable> QuantityDTO subtract(
            Quantity<U> first,
            Quantity<U> second,
            U targetUnit) {

        Quantity<U> result =
                service.subtract(first, second, targetUnit);

        return toDTO(result);
    }

    public <U extends IMeasurable> double divide(
            Quantity<U> first,
            Quantity<U> second) {
        return service.divide(first, second);
    }

    public QuantityModel toModel(QuantityDTO dto) {
        return new QuantityModel(
                dto.getValue(),
                dto.getUnit(),
                dto.getCategory()
        );
    }

    private <U extends IMeasurable> QuantityDTO toDTO(
            Quantity<U> quantity) {

        return new QuantityDTO(
                quantity.getValue(),
                quantity.getUnit().getUnitName(),
                quantity.getUnit().getClass().getSimpleName()
        );
    }
}