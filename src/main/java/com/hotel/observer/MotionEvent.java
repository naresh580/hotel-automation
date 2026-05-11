package com.hotel.observer;

public class MotionEvent {

    private final int floorNumber;
    private final int subCorridorNumber;

    public MotionEvent(int floorNumber, int subCorridorNumber) {
        if (floorNumber <= 0) {
            throw new IllegalArgumentException("Floor number must be positive, got: " + floorNumber);
        }
        if (subCorridorNumber <= 0) {
            throw new IllegalArgumentException("Sub corridor number must be positive, got: " + subCorridorNumber);
        }
        this.floorNumber = floorNumber;
        this.subCorridorNumber = subCorridorNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public int getSubCorridorNumber() {
        return subCorridorNumber;
    }
}
