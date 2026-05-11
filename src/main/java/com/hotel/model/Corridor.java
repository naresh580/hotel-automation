package com.hotel.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Corridor {

    private final int corridorNumber;
    private final List<Device> devices = new ArrayList<>();

    private Light light;
    private AC ac;

    protected Corridor(int corridorNumber) {
        this.corridorNumber = corridorNumber;
    }

    protected void addDevice(Device device) {
        devices.add(device);

        if (device instanceof Light corridorLight) {
            this.light = corridorLight;
        }

        if (device instanceof AC corridorAc) {
            this.ac = corridorAc;
        }
    }

    public int getCorridorNumber() {
        return corridorNumber;
    }

    public List<Device> getDevices() {
        return Collections.unmodifiableList(devices);
    }

    public Light getLight() {
        if (light == null) {
            throw new IllegalStateException("No light configured for corridor " + corridorNumber);
        }

        return light;
    }

    public AC getAc() {
        if (ac == null) {
            throw new IllegalStateException("No AC configured for corridor " + corridorNumber);
        }

        return ac;
    }

    public int getCurrentPowerConsumption() {
        return devices.stream()
                .mapToInt(Device::getCurrentPowerConsumption)
                .sum();
    }

    public void activateMotion() {
        getLight().turnOn();
    }

    public void clearMotion() {
        getLight().turnOff();
    }

    @Override
    public String toString() {
        return getType() + " corridor " + corridorNumber;
    }

    public abstract CorridorType getType();
}
