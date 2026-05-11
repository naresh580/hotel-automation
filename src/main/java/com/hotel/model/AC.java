package com.hotel.model;

public class AC extends AbstractDevice {

    public AC(int powerConsumption) {
        super(DeviceState.ON, powerConsumption);
    }

    @Override
    public String getName() {
        return "AC";
    }
}
