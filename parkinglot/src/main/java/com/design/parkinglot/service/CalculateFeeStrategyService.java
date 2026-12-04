package com.design.parkinglot.service;

import com.design.parkinglot.models.VehicleType;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public interface CalculateFeeStrategyService {

    VehicleType getVehicleType();

    double calculateFee(LocalDateTime entryTime, LocalDateTime exitTime);
}
