package com.quantitymeasurement.controller;

import com.quantitymeasurement.IMeasurable;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.dto.BinaryQuantityRequestDTO;
import com.quantitymeasurement.dto.ConversionRequestDTO;
import com.quantitymeasurement.dto.MeasurementCountResponseDTO;
import com.quantitymeasurement.dto.MeasurementResponseDTO;
import com.quantitymeasurement.dto.QuantityInputDTO;
import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.exception.QuantityMeasurementNotFoundException;
import com.quantitymeasurement.service.QuantityMeasurementService;
import com.quantitymeasurement.service.QuantityUnitResolver;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST API controller exposing quantity measurement operations and persisted history.
 * Supports JSON and XML content negotiation.
 */
@RestController
@RequestMapping("/api/v1/quantities")
@Tag(
        name = "Quantity Measurements",
        description = "REST endpoints for quantity comparison, conversion, arithmetic, and measurement history"
)
public class QuantityMeasurementRestController {

    private final QuantityMeasurementService service;
    private final QuantityUnitResolver unitResolver;

    public QuantityMeasurementRestController(
            QuantityMeasurementService service,
            QuantityUnitResolver unitResolver) {
        this.service = service;
        this.unitResolver = unitResolver;
    }

    @PostMapping(
            value = "/compare",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Compare two quantities for equivalence")
    public ResponseEntity<MeasurementResponseDTO> compare(
            @Valid @RequestBody BinaryQuantityRequestDTO request) {

        Quantity<IMeasurable> first = toQuantity(request.getFirstQuantity());
        Quantity<IMeasurable> second = toQuantity(request.getSecondQuantity());

        boolean equal = service.compare(first, second);

        return ResponseEntity.ok(new MeasurementResponseDTO(
                "COMPARE",
                equal ? 1.0 : 0.0,
                "boolean",
                first.getUnit().getClass().getSimpleName(),
                equal,
                equal ? "Quantities are equal" : "Quantities are not equal"
        ));
    }

    @PostMapping(
            value = "/convert",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Convert a quantity to a target unit")
    public ResponseEntity<MeasurementResponseDTO> convert(
            @Valid @RequestBody ConversionRequestDTO request) {

        Quantity<IMeasurable> source = toQuantity(request.getQuantity());
        IMeasurable targetUnit = unitResolver.resolveUnit(
                request.getTargetUnit(),
                request.getQuantity().getCategory());

        Quantity<IMeasurable> converted = service.convert(source, targetUnit);

        return ResponseEntity.ok(toQuantityResponse(
                "CONVERT", converted, "Conversion completed"));
    }

    @PostMapping(
            value = "/add",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Add two quantities (optionally specifying a target unit)")
    public ResponseEntity<MeasurementResponseDTO> add(
            @Valid @RequestBody BinaryQuantityRequestDTO request) {

        return executeArithmetic("ADD", request, true);
    }

    @PostMapping(
            value = "/subtract",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Subtract the second quantity from the first (optionally specifying a target unit)")
    public ResponseEntity<MeasurementResponseDTO> subtract(
            @Valid @RequestBody BinaryQuantityRequestDTO request) {

        return executeArithmetic("SUBTRACT", request, false);
    }

    @PostMapping(
            value = "/divide",
            consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Divide the first quantity by the second quantity")
    public ResponseEntity<MeasurementResponseDTO> divide(
            @Valid @RequestBody BinaryQuantityRequestDTO request) {

        Quantity<IMeasurable> first = toQuantity(request.getFirstQuantity());
        Quantity<IMeasurable> second = toQuantity(request.getSecondQuantity());
        unitResolver.validateSameCategory(first.getUnit(), second.getUnit(), null);

        double ratio = service.divide(first, second);

        return ResponseEntity.ok(new MeasurementResponseDTO(
                "DIVIDE",
                ratio,
                "ratio",
                first.getUnit().getClass().getSimpleName(),
                null,
                "Division completed"
        ));
    }

    @GetMapping(
            value = "/history",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Retrieve measurement history, optionally filtered by operation")
    public ResponseEntity<List<QuantityMeasurementEntity>> getHistory(
            @Parameter(description = "Optional operation filter (COMPARE, CONVERT, ADD, SUBTRACT, DIVIDE)")
            @RequestParam(required = false) String operation) {

        if (operation != null && !operation.isBlank()) {
            return ResponseEntity.ok(
                    service.getMeasurementsByOperation(operation.trim()));
        }
        return ResponseEntity.ok(service.getMeasurementHistory());
    }

    @GetMapping(
            value = "/history/operation/{operation}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Retrieve measurement history for a specific operation type")
    public ResponseEntity<List<QuantityMeasurementEntity>> getHistoryByOperation(
            @PathVariable String operation) {
        return ResponseEntity.ok(
                service.getMeasurementsByOperation(operation));
    }

    @GetMapping(
            value = "/history/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Retrieve a single measurement record by ID")
    public ResponseEntity<QuantityMeasurementEntity> getMeasurementById(
            @PathVariable String id) {

        QuantityMeasurementEntity entity = service.getMeasurementById(id)
                .orElseThrow(() -> new QuantityMeasurementNotFoundException(
                        "Quantity measurement not found with id: " + id));
        return ResponseEntity.ok(entity);
    }

    @GetMapping(
            value = "/count",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE}
    )
    @Operation(summary = "Count persisted measurement records, optionally filtered by operation")
    public ResponseEntity<MeasurementCountResponseDTO> getCount(
            @RequestParam(required = false) String operation) {

        if (operation != null && !operation.isBlank()) {
            String normalized = operation.trim().toUpperCase();
            return ResponseEntity.ok(new MeasurementCountResponseDTO(
                    normalized,
                    service.getMeasurementCountByOperation(normalized)));
        }
        return ResponseEntity.ok(new MeasurementCountResponseDTO(
                "ALL",
                service.getMeasurementCount()));
    }

    @DeleteMapping("/history/{id}")
    @Operation(summary = "Delete a measurement record by ID")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        if (service.getMeasurementById(id).isEmpty()) {
            throw new QuantityMeasurementNotFoundException(
                    "Quantity measurement not found with id: " + id);
        }
        service.deleteMeasurementById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/history")
    @Operation(summary = "Clear all persisted measurement records")
    public ResponseEntity<Void> deleteAll() {
        service.deleteAllMeasurements();
        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<MeasurementResponseDTO> executeArithmetic(
            String operation,
            BinaryQuantityRequestDTO request,
            boolean isAddition) {

        Quantity<IMeasurable> first = toQuantity(request.getFirstQuantity());
        Quantity<IMeasurable> second = toQuantity(request.getSecondQuantity());

        IMeasurable targetUnit = null;
        if (request.getTargetUnit() != null && !request.getTargetUnit().isBlank()) {
            targetUnit = unitResolver.resolveUnit(request.getTargetUnit(), null);
        }

        unitResolver.validateSameCategory(
                first.getUnit(), second.getUnit(), targetUnit);

        Quantity<IMeasurable> result;
        if (isAddition) {
            result = targetUnit == null
                    ? service.add(first, second)
                    : service.add(first, second, targetUnit);
        } else {
            result = targetUnit == null
                    ? service.subtract(first, second)
                    : service.subtract(first, second, targetUnit);
        }

        String message = isAddition
                ? "Addition completed"
                : "Subtraction completed";
        return ResponseEntity.ok(toQuantityResponse(operation, result, message));
    }

    private Quantity<IMeasurable> toQuantity(QuantityInputDTO dto) {
        return unitResolver.toQuantity(
                dto.getValue(),
                dto.getUnit(),
                dto.getCategory());
    }

    private MeasurementResponseDTO toQuantityResponse(
            String operation,
            Quantity<IMeasurable> quantity,
            String message) {

        return new MeasurementResponseDTO(
                operation,
                quantity.getValue(),
                quantity.getUnit().getUnitName(),
                quantity.getUnit().getClass().getSimpleName(),
                null,
                message
        );
    }
}
