package com.quantitymeasurement.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

/**
 * Response DTO representing measurement record counts.
 */
@JacksonXmlRootElement(localName = "measurementCount")
public class MeasurementCountResponseDTO {

    private String operation;
    private long count;

    public MeasurementCountResponseDTO() {
    }

    public MeasurementCountResponseDTO(String operation, long count) {
        this.operation = operation;
        this.count = count;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }
}
