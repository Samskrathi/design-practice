package com.design.parkinglot.repository;

import com.design.parkinglot.models.ParkingSpot;
import com.design.parkinglot.models.SpotStatus;
import com.design.parkinglot.models.VehicleType;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ParkingSpotRepository {

    private static final List<ParkingSpot> parkingSpots = new ArrayList<>();

    public ParkingSpot save(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
        return parkingSpot;

    }

    public ParkingSpot getAvailableSpotForVehicleType(Long parkingLotId, VehicleType type) {

        return parkingSpots.stream().filter(parkingSpot -> parkingSpot.getParkingSpotId().equals(parkingLotId))
                .filter(parkingSpot -> parkingSpot.getVehicleType().equals(type))
                .filter(parkingSpot -> parkingSpot.getSpotStatus() == SpotStatus.FREE)
                .findFirst().orElse(null);
    }

    public void update(ParkingSpot parkingSpot) {

        for(ParkingSpot spot : parkingSpots) {
            if(spot.getParkingSpotId().equals(parkingSpot.getParkingSpotId())) {
                spot.setSpotStatus(parkingSpot.getSpotStatus());
            }
        }

    }

    public ParkingSpot getParkingSpotById(Long parkingSpotId) {
        return parkingSpots.stream().filter(parkingSpot -> parkingSpot.getParkingSpotId().equals(parkingSpotId)).findFirst().orElse(null);
    }

}
