package com.hotel.model;

import com.hotel.constants.PowerConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FloorTest {

    private Floor floor;

    @BeforeEach
    void setUp() {
        floor = new Floor(1, 1, 2); // 1 main, 2 sub
    }

    @Test
    void floorShouldHaveCorrectTotalCorridorCount() {
        assertEquals(3, floor.getCorridors().size());
    }

    @Test
    void floorShouldHaveCorrectMainCorridorCount() {
        assertEquals(1, floor.getMainCorridorCount());
    }

    @Test
    void floorShouldHaveCorrectSubCorridorCount() {
        assertEquals(2, floor.getSubCorridorCount());
    }

    @Test
    void floorShouldReturnCorrectFloorNumber() {
        Floor f = new Floor(3, 1, 1);
        assertEquals(3, f.getFloorNumber());
    }

    @Test
    void shouldThrowForNonPositiveFloorNumber() {
        assertThrows(IllegalArgumentException.class, () -> new Floor(0, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Floor(-1, 1, 1));
    }

    @Test
    void maxAllowedPowerShouldMatchFormula() {
        // (1 * 15) + (2 * 10) = 35
        int expected = (1 * PowerConstants.MAIN_CORRIDOR_AC_POWER)
                + (2 * PowerConstants.SUB_CORRIDOR_AC_POWER);
        assertEquals(expected, floor.getMaxAllowedPowerConsumption());
    }

    @Test
    void defaultPowerConsumptionShouldAccountForAllDefaultOnDevices() {
        // Main: light ON (5) + AC ON (15) = 20
        // Sub1: light OFF (0) + AC ON (10) = 10
        // Sub2: light OFF (0) + AC ON (10) = 10
        // Total default = 40
        assertEquals(40, floor.getCurrentPowerConsumption());
    }

    @Test
    void getSubCorridorByNumberShouldReturnCorrectCorridor() {
        SubCorridor sc = floor.getSubCorridor(2);
        assertEquals(2, sc.getCorridorNumber());
        assertEquals(CorridorType.SUB, sc.getType());
    }

    @Test
    void shouldThrowWhenSubCorridorNotFound() {
        assertThrows(IllegalArgumentException.class, () -> floor.getSubCorridor(99));
    }

    @Test
    void getSubCorridorsShouldReturnOnlySubCorridors() {
        floor.getSubCorridors().forEach(sc ->
                assertEquals(CorridorType.SUB, sc.getType()));
    }

    @Test
    void corridorListShouldBeImmutable() {
        assertThrows(UnsupportedOperationException.class,
                () -> floor.getCorridors().clear());
    }
}
