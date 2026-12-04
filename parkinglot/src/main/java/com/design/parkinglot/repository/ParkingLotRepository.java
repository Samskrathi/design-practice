package com.design.parkinglot.repository;

import com.design.parkinglot.models.ParkingLot;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class ParkingLotRepository {

    private List<ParkingLot> parkingLots;


    public ParkingLot save(ParkingLot parkingLot) {
        parkingLots.add(parkingLot);
        return parkingLot;
    }

    public List<ParkingLot> getAll() {
        return parkingLots;
    }

    public ParkingLot get(Long id) {
        return parkingLots.stream().filter(item -> Objects.equals(item.getId(), id)).findFirst().orElse(null);
    }
}
