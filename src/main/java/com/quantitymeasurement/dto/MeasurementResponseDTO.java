package com.quantitymeasurement.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.time.LocalDateTime;

/**
 * Response DTO returned by quantity measurement REST endpoints in JSON or XML format.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JacksonXmlRootElement(localName = "measurementResponse")
public class MeasurementResponseDTO {

    private String operation;
    private double resultValue;
    private String resultUnit;
    private String category;
    private Boolean equal;
    private String message;
    private LocalDateTime timestamp;

    public MeasurementResponseDTO() {
    }

    public MeasurementResponseDTO(
            String operation,
            double resultValue,
            String resultUnit,
            String category,
            Boolean equal,
            String message) {
        this.operation = operation;
        this.resultValue = resultValue;
        this.resultUnit = resultUnit;
        this.category = category;
        this.equal = equal;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public double getResultValue() {
        return resultValue;
    }

    public void setResultValue(double resultValue) {
        this.resultValue = resultValue;
    }

    public String getResultUnit() {
        return resultUnit;
    }

    public void setResultUnit(String resultUnit) {
        this.resultUnit = resultUnit;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Boolean getEqual() {
        return equal;
    }

    public void setEqual(Boolean equal) {
        this.equal = equal;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
