package com.design.parkinglot.repository;

import com.design.parkinglot.models.Vehicle;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class VehicleRepository {

    private final List<Vehicle> vehicles = new ArrayList<>();

    public Vehicle findById(String vehicleId) {
        return vehicles.stream().filter(v -> v.getVehicleNumber().equals(vehicleId)).findFirst().orElse(null);

    }

    public Vehicle save(Vehicle vehicle) {
        vehicles.add(vehicle);
        return vehicle;
    }
}
