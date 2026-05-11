package com.hotel;

import com.hotel.controller.HotelController;
import com.hotel.model.Hotel;
import com.hotel.observer.MotionEvent;
import com.hotel.service.ConsoleHotelPrinter;
import com.hotel.strategy.SubCorridorACPowerOptimizationStrategy;

public class Main {
    public static void main(String[] args) {

        HotelController controller = new HotelController(
                new Hotel(2, 1, 2),
                new SubCorridorACPowerOptimizationStrategy(),
                new ConsoleHotelPrinter()
        );

        // Print default state first
        controller.printState();

        // Motion detected in Floor 1, Sub corridor 2
        controller.onMotionDetected(new MotionEvent(1, 2));

        // Motion cleared in Floor 1, Sub corridor 2
        controller.onMotionCleared(new MotionEvent(1, 2));
    }
}
