package com.hotel.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Hotel {

    private final List<Floor> floors = new ArrayList<>();

    public Hotel(int floorsCount, int mainCorridors, int subCorridors) {

        if (floorsCount <= 0) {
            throw new IllegalArgumentException("Invalid floor count");
        }

        for (int i = 1; i <= floorsCount; i++) {
            floors.add(new Floor(i, mainCorridors, subCorridors));
        }
    }

    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }

    public Floor getFloor(int floorNumber) {
        return floors.stream()
                .filter(f -> f.getFloorNumber() == floorNumber)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Floor not found"));
    }
}
