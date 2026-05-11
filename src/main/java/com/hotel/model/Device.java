package com.hotel.model;

public interface Device {
    void turnOn();
    void turnOff();
    boolean isOn();
    int getCurrentPowerConsumption();
    String getName();
    DeviceState getState();
}
