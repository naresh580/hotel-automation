package com.hotel.model;

import com.hotel.constants.PowerConstants;

public class SubCorridor extends Corridor {

    public SubCorridor(int corridorNumber) {
        super(corridorNumber);

        addDevice(new Light(DeviceState.OFF));
        addDevice(new AC(PowerConstants.SUB_CORRIDOR_AC_POWER));
    }

    @Override
    public void clearMotion() {
        super.clearMotion();
        getAc().turnOn();
    }

    @Override
    public CorridorType getType() {
        return CorridorType.SUB;
    }
}
