package com.design.parkinglot.service;

import com.design.parkinglot.models.ParkingLot;
import com.design.parkinglot.repository.ParkingLotRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ParkingLotService {

    private ParkingLotRepository parkingLotRepository;

    public void createParkingLot(ParkingLot parkingLot) {
        parkingLotRepository.save(parkingLot);
    }

    public ParkingLot getParkingLot(Long parkingSpotId) {
        return parkingLotRepository.get(parkingSpotId);
    }





}
