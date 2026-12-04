package com.design.parkinglot.generators;

import java.util.concurrent.atomic.AtomicLong;

public class ParkingLotId {
    private static final AtomicLong idCounter = new AtomicLong();

    public static Long nextId() {
        return idCounter.getAndIncrement();
    }
}
