package com.quantitymeasurement.exception;

/**
 * Runtime exception thrown when a requested quantity measurement record cannot be found.
 */
public class QuantityMeasurementNotFoundException extends RuntimeException {

    public QuantityMeasurementNotFoundException(String message) {
        super(message);
    }
}
