package com.hotel.model;

import com.hotel.constants.PowerConstants;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Floor {

    private final int floorNumber;
    private final List<Corridor> corridors = new ArrayList<>();

    public Floor(int floorNumber, int mainCorridors, int subCorridors) {
        if (floorNumber <= 0) {
            throw new IllegalArgumentException("Floor number must be positive");
        }

        this.floorNumber = floorNumber;

        for (int i = 1; i <= mainCorridors; i++) {
            corridors.add(new MainCorridor(i));
        }

        for (int i = 1; i <= subCorridors; i++) {
            corridors.add(new SubCorridor(i));
        }
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<Corridor> getCorridors() {
        return Collections.unmodifiableList(corridors);
    }

    public List<SubCorridor> getSubCorridors() {
        List<SubCorridor> result = new ArrayList<>();

        for (Corridor corridor : corridors) {
            if (corridor instanceof SubCorridor) {
                result.add((SubCorridor) corridor);
            }
        }

        return result;
    }

    public int getMaxAllowedPowerConsumption() {
        return (getMainCorridorCount() * PowerConstants.MAIN_CORRIDOR_AC_POWER)
                + (getSubCorridorCount() * PowerConstants.SUB_CORRIDOR_AC_POWER);
    }

    public int getCurrentPowerConsumption() {
        return corridors.stream()
                .mapToInt(Corridor::getCurrentPowerConsumption)
                .sum();
    }

    public int getMainCorridorCount() {
        return (int) corridors.stream()
                .filter(c -> c.getType() == CorridorType.MAIN)
                .count();
    }

    public int getSubCorridorCount() {
        return (int) corridors.stream()
                .filter(c -> c.getType() == CorridorType.SUB)
                .count();
    }

    public SubCorridor getSubCorridor(int number) {
        return getSubCorridors().stream()
                .filter(sc -> sc.getCorridorNumber() == number)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Sub corridor not found"));
    }
}
