
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityVolumeTest {

    @Test
    void givenSameVolumeUnits_whenCompared_thenShouldBeEqual() {
        Quantity<VolumeUnit> volume1 =
                new Quantity<>(5.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> volume2 =
                new Quantity<>(5.0, VolumeUnit.LITRE);

        assertEquals(volume1, volume2);
    }

    @Test
    void givenDifferentVolumeUnits_whenCompared_thenShouldBeEqual() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> millilitre =
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        assertEquals(litre, millilitre);
    }

    @Test
    void givenOneGallon_whenConvertedToLitre_thenShouldReturnCorrectValue() {
        Quantity<VolumeUnit> gallon =
                new Quantity<>(1.0, VolumeUnit.GALLON);

        Quantity<VolumeUnit> result =
                gallon.convertTo(VolumeUnit.LITRE);

        assertEquals(3.78541, result.getValue(), 0.000001);
        assertEquals(VolumeUnit.LITRE, result.getUnit());
    }

    @Test
    void givenOneLitre_whenConvertedToMillilitre_thenShouldReturn1000() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> result =
                litre.convertTo(VolumeUnit.MILLILITRE);

        assertEquals(1000.0, result.getValue(), 0.000001);
    }

    @Test
    void givenOneThousandMillilitres_whenConvertedToLitre_thenShouldReturnOne() {
        Quantity<VolumeUnit> millilitre =
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                millilitre.convertTo(VolumeUnit.LITRE);

        assertEquals(1.0, result.getValue(), 0.000001);
    }

    @Test
    void givenTwoVolumes_whenAdded_thenShouldReturnSumInFirstUnit() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> millilitre =
                new Quantity<>(500.0, VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result = litre.add(millilitre);

        assertEquals(1.5, result.getValue(), 0.000001);
        assertEquals(VolumeUnit.LITRE, result.getUnit());
    }

    @Test
    void givenTwoVolumes_whenAddedWithTargetUnit_thenShouldReturnSumInTargetUnit() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> millilitre =
                new Quantity<>(500.0, VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> result =
                litre.addWithTargetUnit(millilitre, VolumeUnit.MILLILITRE);

        assertEquals(1500.0, result.getValue(), 0.000001);
        assertEquals(VolumeUnit.MILLILITRE, result.getUnit());
    }

    @Test
    void givenOneGallonAndOneLitre_whenAdded_thenShouldReturnCorrectSum() {
        Quantity<VolumeUnit> gallon =
                new Quantity<>(1.0, VolumeUnit.GALLON);

        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> result = gallon.add(litre);

        assertEquals(1.264172, result.getValue(), 0.000001);
        assertEquals(VolumeUnit.GALLON, result.getUnit());
    }
}
