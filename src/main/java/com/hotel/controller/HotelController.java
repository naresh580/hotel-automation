package com.hotel.controller;

import com.hotel.model.Floor;
import com.hotel.model.Hotel;
import com.hotel.model.SubCorridor;
import com.hotel.observer.MotionEvent;
import com.hotel.observer.MotionEventListener;
import com.hotel.service.HotelPrinter;
import com.hotel.strategy.PowerOptimizationStrategy;

public class HotelController implements MotionEventListener {

    private final Hotel hotel;
    private final PowerOptimizationStrategy strategy;
    private final HotelPrinter printer;

    public HotelController(
            Hotel hotel,
            PowerOptimizationStrategy strategy,
            HotelPrinter printer
    ) {
        this.hotel = hotel;
        this.strategy = strategy;
        this.printer = printer;
    }
    public void printState() {
        printer.print(hotel);
    }
    
    @Override
    public void onMotionDetected(MotionEvent event) {

        Floor floor = hotel.getFloor(event.getFloorNumber());
        SubCorridor corridor = floor.getSubCorridor(event.getSubCorridorNumber());

        corridor.activateMotion();

        strategy.optimize(floor);

        printer.print(hotel);
    }

    @Override
    public void onMotionCleared(MotionEvent event) {

        Floor floor = hotel.getFloor(event.getFloorNumber());
        SubCorridor corridor = floor.getSubCorridor(event.getSubCorridorNumber());

        corridor.clearMotion();

        strategy.optimize(floor);

        printer.print(hotel);
    }
}
