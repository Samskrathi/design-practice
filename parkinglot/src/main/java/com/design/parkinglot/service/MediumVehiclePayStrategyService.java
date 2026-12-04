package com.design.parkinglot.service;

import com.design.parkinglot.models.VehicleType;
import org.springframework.stereotype.Service;

@Service
public class MediumVehiclePayStrategyService extends HourlyPayStrategy {

    public VehicleType getVehicleType() { return VehicleType.MEDIUM; }

    @Override
    protected int basePrice() {
        return 80;
    }

    @Override
    protected int pricePerHour() {
        return 100;
    }
}
