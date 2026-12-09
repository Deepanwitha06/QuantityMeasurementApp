package com.quantitymeasurement.exception;

/**
 * Runtime exception thrown when database persistence or schema operations fail.
 */
public class QuantityMeasurementPersistenceException
        extends RuntimeException {

    public QuantityMeasurementPersistenceException(String message) {
        super(message);
    }

    public QuantityMeasurementPersistenceException(
            String message,
            Throwable cause) {
        super(message, cause);
    }
}
