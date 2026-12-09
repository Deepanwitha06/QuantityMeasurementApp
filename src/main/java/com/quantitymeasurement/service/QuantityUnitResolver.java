package com.quantitymeasurement.service;

import com.quantitymeasurement.IMeasurable;
import com.quantitymeasurement.LengthUnit;
import com.quantitymeasurement.Quantity;
import com.quantitymeasurement.TemperatureUnit;
import com.quantitymeasurement.VolumeUnit;
import com.quantitymeasurement.WeightUnit;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Resolves string unit names and optional categories into domain {@link IMeasurable}
 * unit constants and {@link Quantity} instances.
 */
@Component
public class QuantityUnitResolver {

    private static final Map<String, IMeasurable> UNIT_REGISTRY = buildRegistry();

    private static Map<String, IMeasurable> buildRegistry() {
        Map<String, IMeasurable> registry = new LinkedHashMap<>();
        registerAll(registry, LengthUnit.values());
        registerAll(registry, WeightUnit.values());
        registerAll(registry, VolumeUnit.values());
        registerAll(registry, TemperatureUnit.values());
        return Map.copyOf(registry);
    }

    private static void registerAll(
            Map<String, IMeasurable> registry,
            IMeasurable[] units) {
        for (IMeasurable unit : units) {
            registry.put(unit.getUnitName().toUpperCase(Locale.ROOT), unit);
        }
    }

    public IMeasurable resolveUnit(String unitName, String category) {
        if (unitName == null || unitName.isBlank()) {
            throw new IllegalArgumentException("Unit name must not be blank");
        }

        String normalizedUnit = unitName.trim().toUpperCase(Locale.ROOT);
        IMeasurable resolved = UNIT_REGISTRY.get(normalizedUnit);
        if (resolved == null) {
            throw new IllegalArgumentException("Unsupported unit: " + unitName);
        }

        if (category != null && !category.isBlank()) {
            validateCategory(resolved, category);
        }

        return resolved;
    }

    public Quantity<IMeasurable> toQuantity(
            Double value,
            String unitName,
            String category) {

        if (value == null || !Double.isFinite(value)) {
            throw new IllegalArgumentException("Quantity value must be finite");
        }

        IMeasurable unit = resolveUnit(unitName, category);
        return new Quantity<>(value, unit);
    }

    public void validateSameCategory(
            IMeasurable first,
            IMeasurable second,
            IMeasurable targetUnit) {

        if (!first.getClass().equals(second.getClass())) {
            throw new IllegalArgumentException(
                    "Cannot perform operation across different measurement categories: "
                            + first.getClass().getSimpleName()
                            + " and "
                            + second.getClass().getSimpleName());
        }

        if (targetUnit != null && !first.getClass().equals(targetUnit.getClass())) {
            throw new IllegalArgumentException(
                    "Target unit belongs to a different measurement category: "
                            + targetUnit.getClass().getSimpleName());
        }
    }

    private void validateCategory(IMeasurable unit, String category) {
        String actualSimpleName = unit.getClass().getSimpleName();
        String shortName = actualSimpleName.replace("Unit", "");
        String normalizedInput = category.trim();

        if (!actualSimpleName.equalsIgnoreCase(normalizedInput)
                && !shortName.equalsIgnoreCase(normalizedInput)) {
            throw new IllegalArgumentException(
                    "Unit '" + unit.getUnitName()
                            + "' does not belong to category '" + category + "'");
        }
    }
}
