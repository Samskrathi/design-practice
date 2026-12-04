package com.design.parkinglot.service;

import com.design.parkinglot.models.Vehicle;
import com.design.parkinglot.models.VehicleType;
import com.design.parkinglot.repository.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class VehicleService {

    private VehicleRepository vehicleRepository;

    public Vehicle findOrCreate(String vehicleNumber, VehicleType vehicleType) {
        Vehicle vehicle = vehicleRepository.findById(vehicleNumber);
        if (vehicle == null) {
            return vehicleRepository.save(Vehicle.builder()
                    .vehicleNumber(vehicleNumber)
                    .vehicleType(vehicleType)
                    .build());
        }
        return vehicle;

    }
}
