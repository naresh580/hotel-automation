package com.hotel.model;

public abstract class AbstractDevice implements Device {

    private DeviceState state;
    private final int powerConsumption;

    protected AbstractDevice(DeviceState initialState, int powerConsumption) {
        this.state = initialState;
        this.powerConsumption = powerConsumption;
    }

    @Override
    public void turnOn() {
        state = DeviceState.ON;
    }

    @Override
    public void turnOff() {
        state = DeviceState.OFF;
    }

    @Override
    public boolean isOn() {
        return state.isOn();
    }

    @Override
    public int getCurrentPowerConsumption() {
        return isOn() ? powerConsumption : 0;
    }

    @Override
    public DeviceState getState() {
        return state;
    }
}
