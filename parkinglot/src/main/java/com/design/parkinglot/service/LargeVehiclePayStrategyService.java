package com.design.parkinglot.service;

import com.design.parkinglot.models.VehicleType;

public class LargeVehiclePayStrategyService extends HourlyPayStrategy {

    public VehicleType getVehicleType() { return VehicleType.LARGE; }

    @Override
    protected int basePrice() {
        return 100;
    }

    @Override
    protected int pricePerHour() {
        return 120;
    }
}
