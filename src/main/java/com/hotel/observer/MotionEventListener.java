package com.hotel.observer;

public interface MotionEventListener {

    void onMotionDetected(MotionEvent event);

    void onMotionCleared(MotionEvent event);
}
