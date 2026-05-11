package com.hotel.model;

public enum DeviceState {
    ON, OFF;

    public boolean isOn() {
        return this == ON;
    }
}
