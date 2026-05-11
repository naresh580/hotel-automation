package com.hotel.model;

import com.hotel.constants.PowerConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CorridorTest {

    // --- MainCorridor ---

    @Test
    void mainCorridorLightShouldBeOnByDefault() {
        MainCorridor corridor = new MainCorridor(1);
        assertTrue(corridor.getLight().isOn());
    }

    @Test
    void mainCorridorACShouldBeOnByDefault() {
        MainCorridor corridor = new MainCorridor(1);
        assertTrue(corridor.getAc().isOn());
    }

    @Test
    void mainCorridorTypeShouldBeMain() {
        MainCorridor corridor = new MainCorridor(1);
        assertEquals(CorridorType.MAIN, corridor.getType());
    }

    @Test
    void mainCorridorPowerConsumptionWhenBothOn() {
        MainCorridor corridor = new MainCorridor(1);
        int expected = PowerConstants.LIGHT_POWER + PowerConstants.MAIN_CORRIDOR_AC_POWER;
        assertEquals(expected, corridor.getCurrentPowerConsumption());
    }

    @Test
    void mainCorridorCorridorNumberShouldBeCorrect() {
        MainCorridor corridor = new MainCorridor(3);
        assertEquals(3, corridor.getCorridorNumber());
    }

    // --- SubCorridor ---

    @Test
    void subCorridorLightShouldBeOffByDefault() {
        SubCorridor corridor = new SubCorridor(1);
        assertFalse(corridor.getLight().isOn());
    }

    @Test
    void subCorridorACShouldBeOnByDefault() {
        SubCorridor corridor = new SubCorridor(1);
        assertTrue(corridor.getAc().isOn());
    }

    @Test
    void subCorridorTypeShouldBeSub() {
        SubCorridor corridor = new SubCorridor(1);
        assertEquals(CorridorType.SUB, corridor.getType());
    }

    @Test
    void subCorridorPowerConsumptionWithLightOff() {
        SubCorridor corridor = new SubCorridor(1);
        assertEquals(PowerConstants.SUB_CORRIDOR_AC_POWER, corridor.getCurrentPowerConsumption());
    }

    @Test
    void subCorridorPowerConsumptionWithLightOn() {
        SubCorridor corridor = new SubCorridor(1);
        corridor.activateMotion();
        int expected = PowerConstants.LIGHT_POWER + PowerConstants.SUB_CORRIDOR_AC_POWER;
        assertEquals(expected, corridor.getCurrentPowerConsumption());
    }

    // --- Motion activate/clear ---

    @Test
    void activateMotionShouldTurnOnLight() {
        SubCorridor corridor = new SubCorridor(1);
        corridor.activateMotion();
        assertTrue(corridor.getLight().isOn());
    }

    @Test
    void clearMotionShouldTurnOffLight() {
        SubCorridor corridor = new SubCorridor(1);
        corridor.activateMotion();
        corridor.clearMotion();
        assertFalse(corridor.getLight().isOn());
    }

    @Test
    void clearMotionShouldRestoreAC() {
        SubCorridor corridor = new SubCorridor(1);
        corridor.getAc().turnOff();
        corridor.clearMotion();
        assertTrue(corridor.getAc().isOn());
    }

    @Test
    void mainCorridorActivateMotionShouldTurnOnLight() {
        MainCorridor corridor = new MainCorridor(1);
        corridor.getLight().turnOff(); // simulate light being off
        corridor.activateMotion();
        assertTrue(corridor.getLight().isOn());
    }

    @Test
    void mainCorridorClearMotionShouldTurnOffLight() {
        MainCorridor corridor = new MainCorridor(1);
        corridor.clearMotion();
        assertFalse(corridor.getLight().isOn());
    }
}
