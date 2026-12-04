package com.design.parkinglot.service;

import java.time.Duration;
import java.time.LocalDateTime;

public abstract class HourlyPayStrategy implements CalculateFeeStrategyService{

    protected abstract int basePrice();
    protected abstract int pricePerHour();

    @Override
    public double calculateFee(LocalDateTime entry, LocalDateTime exit) {
        if (exit.isBefore(entry)) {
            throw new IllegalArgumentException("Exit time cannot be before entry time");
        }
        double hours = Duration.between(entry, exit).toMinutes() / 60.0;
        if (hours <= 1) return basePrice();
        return basePrice() + Math.ceil(hours - 1) * pricePerHour();
    }

}
