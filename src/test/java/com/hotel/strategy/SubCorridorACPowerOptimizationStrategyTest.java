package com.hotel.strategy;

import com.hotel.constants.PowerConstants;
import com.hotel.model.Floor;
import com.hotel.model.SubCorridor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubCorridorACPowerOptimizationStrategyTest {

    private final SubCorridorACPowerOptimizationStrategy strategy =
            new SubCorridorACPowerOptimizationStrategy();

    @Test
    void shouldNotExceedBudgetAfterMotionInOneSubCorridor() {

        Floor floor = new Floor(1, 1, 2);

        SubCorridor activeCorridor = floor.getSubCorridors().get(1);

        // Simulate motion
        activeCorridor.getLight().turnOn();

        strategy.optimize(floor);

        int totalPower = floor.getCurrentPowerConsumption();
        int maxPower = floor.getMaxAllowedPowerConsumption();

        assertTrue(activeCorridor.getLight().isOn());

        // Power must remain within allowed budget
        assertTrue(totalPower <= maxPower);

        // At least one idle corridor AC should be OFF
        boolean anyIdleAcOff = floor.getSubCorridors()
                .stream()
                .filter(c -> c != activeCorridor)
                .anyMatch(c -> !c.getAc().isOn());

        assertTrue(anyIdleAcOff);
    }

    @Test
    void shouldTurnOffIdleSubCorridorACToRestoreBudget() {

        Floor floor = new Floor(1, 1, 2);

        SubCorridor activeCorridor = floor.getSubCorridors().get(0);

        activeCorridor.getLight().turnOn();

        strategy.optimize(floor);

        int totalPower = floor.getCurrentPowerConsumption();
        int maxPower = floor.getMaxAllowedPowerConsumption();

        assertTrue(totalPower <= maxPower);

        // Active corridor AC should remain ON
        assertTrue(activeCorridor.getAc().isOn());

        // Some other idle corridor AC should be OFF
        boolean idleAcOff = floor.getSubCorridors()
                .stream()
                .filter(c -> c != activeCorridor)
                .anyMatch(c -> !c.getAc().isOn());

        assertTrue(idleAcOff);
    }

    @Test
    void shouldKeepBudgetWithinLimitForMultipleSubCorridors() {

        Floor floor = new Floor(1, 1, 4);

        SubCorridor active1 = floor.getSubCorridors().get(0);
        SubCorridor active2 = floor.getSubCorridors().get(1);

        active1.getLight().turnOn();
        active2.getLight().turnOn();

        strategy.optimize(floor);

        int totalPower = floor.getCurrentPowerConsumption();
        int maxPower = floor.getMaxAllowedPowerConsumption();

        assertTrue(totalPower <= maxPower);

        assertTrue(active1.getLight().isOn());
        assertTrue(active2.getLight().isOn());

        long offAcCount = floor.getSubCorridors()
                .stream()
                .filter(c -> !c.getAc().isOn())
                .count();

        assertTrue(offAcCount >= 1);
    }

    @Test
    void shouldRestoreACsWhenNoExtraPowerConsumptionExists() {

        Floor floor = new Floor(1, 1, 2);
        SubCorridor sub1 = floor.getSubCorridors().get(0);

        sub1.getAc().turnOff();

        // Capture budget headroom BEFORE optimize runs
        int consumptionBeforeRestore = floor.getCurrentPowerConsumption();
        int maxPower = floor.getMaxAllowedPowerConsumption();
        boolean budgetPermitsRestore =
                (consumptionBeforeRestore + PowerConstants.SUB_CORRIDOR_AC_POWER) <= maxPower;

        strategy.optimize(floor);

        assertTrue(floor.getCurrentPowerConsumption() <= maxPower);

        if (budgetPermitsRestore) {
            assertTrue(sub1.getAc().isOn(), "AC should be restored when budget permits");
        }
    }

    @Test
    void shouldOptimizeEvenInDefaultState() {

        Floor floor = new Floor(1, 1, 2);

        strategy.optimize(floor);

        int totalPower = floor.getCurrentPowerConsumption();
        int maxPower = floor.getMaxAllowedPowerConsumption();

        assertTrue(totalPower <= maxPower);
    }

    @Test
    void shouldNotTurnOffACOfActiveCorridor() {

        Floor floor = new Floor(1, 1, 3);

        SubCorridor activeCorridor = floor.getSubCorridors().get(2);

        activeCorridor.getLight().turnOn();

        strategy.optimize(floor);

        assertTrue(activeCorridor.getAc().isOn());
    }

    @Test
    void shouldHandleSingleSubCorridorGracefully() {

        Floor floor = new Floor(1, 1, 1);

        SubCorridor onlySubCorridor = floor.getSubCorridors().get(0);

        onlySubCorridor.getLight().turnOn();

        strategy.optimize(floor);

        // Corridor should remain functional
        assertTrue(onlySubCorridor.getLight().isOn());

        // AC of active corridor should not be turned OFF
        assertTrue(onlySubCorridor.getAc().isOn());

    }
}