package com.design.parkinglot.service;

import com.design.parkinglot.models.VehicleType;
import org.springframework.stereotype.Service;

@Service
public class SmallVehiclePayStrategyService extends HourlyPayStrategy {

    public VehicleType getVehicleType() { return VehicleType.SMALL; }

    @Override
    protected int basePrice() {
        return 50;
    }

    @Override
    protected int pricePerHour() {
        return 80;
    }
}
