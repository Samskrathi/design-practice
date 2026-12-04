package com.design.parkinglot.service;

import com.design.parkinglot.models.VehicleType;
import lombok.experimental.SuperBuilder;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class FeePayFactory {

    private final Map<VehicleType, CalculateFeeStrategyService> strategies =
            new EnumMap<>(VehicleType.class);

    public FeePayFactory(List<CalculateFeeStrategyService> all) {
        for (CalculateFeeStrategyService s : all) {
            if (strategies.put(s.getVehicleType(), s) != null) {
                throw new IllegalStateException("Duplicate fee strategy for " + s.getVehicleType());
            }
        }
    }

    public CalculateFeeStrategyService get(VehicleType type) {
        CalculateFeeStrategyService s = strategies.get(type);
        if (s == null) {
            throw new IllegalArgumentException("No fee strategy for " + type);
        }
        return s;
    }
}
