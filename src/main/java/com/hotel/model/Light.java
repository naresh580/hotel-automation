package com.hotel.model;

import com.hotel.constants.PowerConstants;

public class Light extends AbstractDevice {

    public Light(DeviceState initialState) {
        super(initialState, PowerConstants.LIGHT_POWER);
    }

    @Override
    public String getName() {
        return "Light";
    }
}
