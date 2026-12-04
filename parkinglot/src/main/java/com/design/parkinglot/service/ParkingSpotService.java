package com.design.parkinglot.service;

import com.design.parkinglot.generators.ParkingLotId;
import com.design.parkinglot.models.ParkingSpot;
import com.design.parkinglot.models.SpotStatus;
import com.design.parkinglot.models.VehicleType;
import com.design.parkinglot.repository.ParkingSpotRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ParkingSpotService {

    private ParkingSpotRepository parkingSpotRepository;

    public ParkingSpot createParkingSpot(ParkingSpot parkingSpot) {
        return parkingSpotRepository.save(parkingSpot);
    }

    public ParkingSpot allocateSpot(long parkingLotId, VehicleType vehicleType) {

        return parkingSpotRepository.getAvailableSpotForVehicleType(parkingLotId, vehicleType);

    }

    public void updateParkingSpot(ParkingSpot parkingSpot) {
        parkingSpotRepository.update(parkingSpot);
    }

    public ParkingSpot getParkingSpot(Long parkingSpotId) {
        return parkingSpotRepository.getParkingSpotById(parkingSpotId);
    }

}
