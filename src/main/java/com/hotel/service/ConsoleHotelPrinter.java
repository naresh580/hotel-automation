package com.hotel.service;

import com.hotel.model.*;

public class ConsoleHotelPrinter implements HotelPrinter {

    @Override
    public void print(Hotel hotel) {

        for (Floor floor : hotel.getFloors()) {

            System.out.println("Floor " + floor.getFloorNumber());

            for (Corridor corridor : floor.getCorridors()) {
                String type = toTitleCase(corridor.getType().name());
                System.out.printf(
                        "%s corridor %d Light: %s AC: %s%n",
                        type,
                        corridor.getCorridorNumber(),
                        corridor.getLight().getState(),
                        corridor.getAc().getState()
                );
            }
        }
        System.out.println();
    }

    private String toTitleCase(String value) {
        if (value == null || value.isEmpty()) return value;
        return value.charAt(0) + value.substring(1).toLowerCase();
    }
}
