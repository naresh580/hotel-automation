package com.hotel.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelTest {

    @Test
    void hotelShouldCreateCorrectNumberOfFloors() {
        Hotel hotel = new Hotel(3, 1, 2);
        assertEquals(3, hotel.getFloors().size());
    }

    @Test
    void hotelFloorsShouldBeNumbered1Based() {
        Hotel hotel = new Hotel(2, 1, 1);
        assertEquals(1, hotel.getFloors().get(0).getFloorNumber());
        assertEquals(2, hotel.getFloors().get(1).getFloorNumber());
    }

    @Test
    void getFloorShouldReturnCorrectFloor() {
        Hotel hotel = new Hotel(3, 1, 2);
        assertEquals(2, hotel.getFloor(2).getFloorNumber());
    }

    @Test
    void shouldThrowForNonExistentFloor() {
        Hotel hotel = new Hotel(2, 1, 1);
        assertThrows(IllegalArgumentException.class, () -> hotel.getFloor(99));
    }

    @Test
    void shouldThrowForZeroFloors() {
        assertThrows(IllegalArgumentException.class, () -> new Hotel(0, 1, 1));
    }

    @Test
    void shouldThrowForNegativeFloors() {
        assertThrows(IllegalArgumentException.class, () -> new Hotel(-1, 1, 1));
    }

    @Test
    void floorListShouldBeImmutable() {
        Hotel hotel = new Hotel(2, 1, 1);
        assertThrows(UnsupportedOperationException.class,
                () -> hotel.getFloors().clear());
    }

    @Test
    void eachFloorShouldHaveCorrectCorridorCounts() {
        Hotel hotel = new Hotel(2, 2, 3);
        hotel.getFloors().forEach(floor -> {
            assertEquals(2, floor.getMainCorridorCount());
            assertEquals(3, floor.getSubCorridorCount());
        });
    }
}
