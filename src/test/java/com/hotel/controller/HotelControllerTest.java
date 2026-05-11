package com.hotel.controller;

import com.hotel.model.*;
import com.hotel.observer.MotionEvent;
import com.hotel.service.HotelPrinter;
import com.hotel.strategy.SubCorridorACPowerOptimizationStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelControllerTest {

    private static final HotelPrinter NO_OP_PRINTER = hotel -> {};

    private Hotel hotel;
    private HotelController controller;

    @BeforeEach
    void setUp() {
        hotel = new Hotel(2, 1, 2);
        controller = new HotelController(
                hotel,
                new SubCorridorACPowerOptimizationStrategy(),
                NO_OP_PRINTER
        );
    }

    // --- Motion Detected ---

    @Test
    void shouldTurnOnSubCorridorLightWhenMotionDetected() {
        controller.onMotionDetected(new MotionEvent(1, 2));

        assertTrue(hotel.getFloor(1).getSubCorridor(2).getLight().isOn());
    }

    @Test
    void shouldNotAffectOtherFloorsWhenMotionDetectedOnFloor1() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        assertFalse(hotel.getFloor(2).getSubCorridor(1).getLight().isOn());
        assertFalse(hotel.getFloor(2).getSubCorridor(2).getLight().isOn());
    }

    @Test
    void shouldNotAffectOtherSubCorridorLightInSameFloor() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        assertFalse(hotel.getFloor(1).getSubCorridor(2).getLight().isOn());
    }

    @Test
    void mainCorridorLightShouldAlwaysBeOn() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        assertTrue(hotel.getFloor(1).getCorridors().stream()
                .filter(c -> c.getType() == CorridorType.MAIN)
                .allMatch(c -> c.getLight().isOn()));
    }

    // --- Power Optimization on Motion Detected ---

    @Test
    void shouldStayWithinPowerBudgetAfterMotionDetected() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        int budget = hotel.getFloor(1).getMaxAllowedPowerConsumption();
        assertTrue(hotel.getFloor(1).getCurrentPowerConsumption() <= budget,
                "Power should not exceed budget after optimization");
    }

    @Test
    void shouldTurnOffSubCorridorACWithLightOffFirst() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        // Sub corridor 2 has no motion (light off) — its AC should be turned off to save power
        assertFalse(hotel.getFloor(1).getSubCorridor(2).getAc().isOn(),
                "Sub corridor without motion should have AC off to save power");
    }

    @Test
    void motionSubCorridorACShouldRemainOn() {
        controller.onMotionDetected(new MotionEvent(1, 1));

        assertTrue(hotel.getFloor(1).getSubCorridor(1).getAc().isOn(),
                "Sub corridor with active motion should keep AC on");
    }

    // --- Motion Cleared ---

    @Test
    void shouldTurnOffSubCorridorLightWhenMotionCleared() {
        controller.onMotionDetected(new MotionEvent(1, 1));
        controller.onMotionCleared(new MotionEvent(1, 1));

        assertFalse(hotel.getFloor(1).getSubCorridor(1).getLight().isOn());
    }

    @Test
    void shouldTurnOnSubCorridorACWhenMotionCleared() {
        controller.onMotionDetected(new MotionEvent(1, 1));
        controller.onMotionCleared(new MotionEvent(1, 1));

        assertTrue(hotel.getFloor(1).getSubCorridor(1).getAc().isOn());
    }

    @Test
    void powerShouldBeWithinBudgetAfterMotionCleared() {
        controller.onMotionDetected(new MotionEvent(1, 1));
        controller.onMotionCleared(new MotionEvent(1, 1));

        int budget = hotel.getFloor(1).getMaxAllowedPowerConsumption();
        assertTrue(hotel.getFloor(1).getCurrentPowerConsumption() <= budget,
                "Power should be within budget after motion cleared");    }

    // --- Default State ---

    @Test
    void allMainCorridorLightsShouldBeOnByDefault() {
        hotel.getFloors().forEach(floor ->
                floor.getCorridors().stream()
                        .filter(c -> c.getType() == CorridorType.MAIN)
                        .forEach(c -> assertTrue(c.getLight().isOn(),
                                "Main corridor light should default to ON"))
        );
    }

    @Test
    void allSubCorridorLightsShouldBeOffByDefault() {
        hotel.getFloors().forEach(floor ->
                floor.getSubCorridors()
                        .forEach(sc -> assertFalse(sc.getLight().isOn(),
                                "Sub corridor light should default to OFF"))
        );
    }

    @Test
    void allACsShouldBeOnByDefault() {
        hotel.getFloors().forEach(floor ->
                floor.getCorridors()
                        .forEach(c -> assertTrue(c.getAc().isOn(),
                                "All ACs should default to ON"))
        );
    }

    // --- Power Budget ---

    @Test
    void powerBudgetShouldMatchFormula() {
        // Budget = (1 main * 15) + (2 sub * 10) = 35
        assertEquals(35, hotel.getFloor(1).getMaxAllowedPowerConsumption());
    }

    // --- Input Validation ---

    @Test
    void shouldThrowForInvalidFloorInMotionEvent() {
        assertThrows(IllegalArgumentException.class,
                () -> new MotionEvent(0, 1));
    }

    @Test
    void shouldThrowForInvalidSubCorridorInMotionEvent() {
        assertThrows(IllegalArgumentException.class,
                () -> new MotionEvent(1, 0));
    }

    @Test
    void shouldThrowForNonExistentFloor() {
        assertThrows(IllegalArgumentException.class,
                () -> controller.onMotionDetected(new MotionEvent(99, 1)));
    }

    @Test
    void shouldThrowForNonExistentSubCorridor() {
        assertThrows(IllegalArgumentException.class,
                () -> controller.onMotionDetected(new MotionEvent(1, 99)));
    }

    @Test
    void hotelShouldThrowForZeroFloors() {
        assertThrows(IllegalArgumentException.class, () -> new Hotel(0, 1, 1));
    }
}
