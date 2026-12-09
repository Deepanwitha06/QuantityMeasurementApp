package com.quantitymeasurement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot application entrypoint for the Quantity Measurement REST & JPA service.
 */
@SpringBootApplication
public class QuantityMeasurementSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuantityMeasurementSpringBootApplication.class, args);
    }
}
