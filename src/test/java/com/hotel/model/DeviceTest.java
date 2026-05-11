package com.hotel.model;

import com.hotel.constants.PowerConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeviceTest {

    // --- Light ---

    @Test
    void lightShouldReportCorrectNameAndInitialState() {
        Light light = new Light(DeviceState.ON);
        assertEquals("Light", light.getName());
        assertTrue(light.isOn());
    }

    @Test
    void lightStartingOffShouldBeOff() {
        Light light = new Light(DeviceState.OFF);
        assertFalse(light.isOn());
    }

    @Test
    void lightShouldConsumeNoPowerWhenOff() {
        Light light = new Light(DeviceState.OFF);
        assertEquals(0, light.getCurrentPowerConsumption());
    }

    @Test
    void lightShouldConsumePowerWhenOn() {
        Light light = new Light(DeviceState.ON);
        assertEquals(PowerConstants.LIGHT_POWER, light.getCurrentPowerConsumption());
    }

    @Test
    void lightShouldToggleOnAndOff() {
        Light light = new Light(DeviceState.OFF);
        light.turnOn();
        assertTrue(light.isOn());
        light.turnOff();
        assertFalse(light.isOn());
    }

    // --- AC ---

    @Test
    void acShouldDefaultToOn() {
        AC ac = new AC(PowerConstants.MAIN_CORRIDOR_AC_POWER);
        assertTrue(ac.isOn());
    }

    @Test
    void acShouldReportCorrectName() {
        AC ac = new AC(PowerConstants.SUB_CORRIDOR_AC_POWER);
        assertEquals("AC", ac.getName());
    }

    @Test
    void mainCorridorACPowerConsumptionWhenOn() {
        AC ac = new AC(PowerConstants.MAIN_CORRIDOR_AC_POWER);
        assertEquals(PowerConstants.MAIN_CORRIDOR_AC_POWER, ac.getCurrentPowerConsumption());
    }

    @Test
    void subCorridorACPowerConsumptionWhenOn() {
        AC ac = new AC(PowerConstants.SUB_CORRIDOR_AC_POWER);
        assertEquals(PowerConstants.SUB_CORRIDOR_AC_POWER, ac.getCurrentPowerConsumption());
    }

    @Test
    void acShouldConsumeNoPowerWhenOff() {
        AC ac = new AC(PowerConstants.MAIN_CORRIDOR_AC_POWER);
        ac.turnOff();
        assertEquals(0, ac.getCurrentPowerConsumption());
    }

    @Test
    void deviceStateShouldReflectOnOff() {
        Light light = new Light(DeviceState.ON);
        assertEquals(DeviceState.ON, light.getState());
        light.turnOff();
        assertEquals(DeviceState.OFF, light.getState());
    }
}
