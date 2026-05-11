package com.hotel.observer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MotionEventTest {

    @Test
    void shouldStoreFloorAndSubCorridorNumber() {
        MotionEvent event = new MotionEvent(2, 3);
        assertEquals(2, event.getFloorNumber());
        assertEquals(3, event.getSubCorridorNumber());
    }

    @Test
    void shouldThrowForZeroFloorNumber() {
        assertThrows(IllegalArgumentException.class, () -> new MotionEvent(0, 1));
    }

    @Test
    void shouldThrowForNegativeFloorNumber() {
        assertThrows(IllegalArgumentException.class, () -> new MotionEvent(-1, 1));
    }

    @Test
    void shouldThrowForZeroSubCorridorNumber() {
        assertThrows(IllegalArgumentException.class, () -> new MotionEvent(1, 0));
    }

    @Test
    void shouldThrowForNegativeSubCorridorNumber() {
        assertThrows(IllegalArgumentException.class, () -> new MotionEvent(1, -5));
    }

    @Test
    void shouldAcceptMinimumValidValues() {
        assertDoesNotThrow(() -> new MotionEvent(1, 1));
    }
}
