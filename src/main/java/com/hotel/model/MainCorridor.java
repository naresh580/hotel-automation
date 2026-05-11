package com.hotel.model;

import com.hotel.constants.PowerConstants;

public class MainCorridor extends Corridor {

    public MainCorridor(int corridorNumber) {
        super(corridorNumber);

        addDevice(new Light(DeviceState.ON));
        addDevice(new AC(PowerConstants.MAIN_CORRIDOR_AC_POWER));
    }

    @Override
    public CorridorType getType() {
        return CorridorType.MAIN;
    }
}
