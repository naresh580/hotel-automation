package com.hotel.strategy;

import com.hotel.constants.PowerConstants;
import com.hotel.model.Floor;
import com.hotel.model.SubCorridor;

import java.util.List;
import java.util.stream.Collectors;

public class SubCorridorACPowerOptimizationStrategy implements PowerOptimizationStrategy {

    @Override
    public void optimize(Floor floor) {

        // Step 1: Restore any previously-off ACs that can now fit within budget
        restoreEligibleACs(floor);

        // Step 2: Calculate excess after restoration
        int excessPower = floor.getCurrentPowerConsumption() - floor.getMaxAllowedPowerConsumption();

        if (excessPower <= 0) {
            return;
        }

        // Step 3: Turn off idle sub-corridor ACs to bring within budget
        List<SubCorridor> idleSubCorridors = floor.getSubCorridors()
                .stream()
                .filter(corridor -> !corridor.getLight().isOn())
                .filter(corridor -> corridor.getAc().isOn())
                .collect(Collectors.toList());

        for (SubCorridor corridor : idleSubCorridors) {
            if (excessPower <= 0) {
                break;
            }
            excessPower -= corridor.getAc().getCurrentPowerConsumption(); // capture BEFORE turning off
            corridor.getAc().turnOff();
        }
    }

    private void restoreEligibleACs(Floor floor) {
        int maxAllowedConsumption = floor.getMaxAllowedPowerConsumption();

        for (SubCorridor corridor : floor.getSubCorridors()) {

            boolean eligibleForRestore = !corridor.getLight().isOn()
                    && !corridor.getAc().isOn()
                    && floor.getCurrentPowerConsumption() + PowerConstants.SUB_CORRIDOR_AC_POWER
                    <= maxAllowedConsumption;

            if (eligibleForRestore) {
                corridor.getAc().turnOn();
            }
        }
    }
}
