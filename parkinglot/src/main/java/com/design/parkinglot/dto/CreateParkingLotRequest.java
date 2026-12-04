package com.design.parkinglot.dto;

import com.design.parkinglot.generators.ParkingFloorId;
import com.design.parkinglot.generators.ParkingLotId;
import com.design.parkinglot.generators.ParkingSpotId;
import com.design.parkinglot.models.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Collections;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class CreateParkingLotRequest {

    private String name;
    private String address;
    private Integer noOfFloors;
    private Integer noOfSpotsPerFloors;
    private Integer noOfEntryGates;
    private Integer noOfExitGates;

    public ParkingLot toParkingLot() {

        List<ParkingSpot> parkingSpots = Collections.nCopies(noOfSpotsPerFloors, ParkingSpot.mediumAvailable());
        parkingSpots.forEach(parkingSpot -> {parkingSpot.setFloorId(ParkingSpotId.nextId());});

        List<ParkingFloor> parkingFloors = Collections.nCopies(noOfFloors,
                ParkingFloor.builder()
                .parkingSpots(parkingSpots)
                        .paymentCounter(PaymentCounter.builder().build())
                        .build());
        parkingFloors.forEach(parkingFloor -> {parkingFloor.setFloorNumber(ParkingFloorId.nextId());});
        return ParkingLot
                .builder()
                .id(ParkingLotId.nextId())
                .name(name)
                .address(address)
                .floors(parkingFloors)
                .entryGates(Collections.nCopies(noOfEntryGates, EntryGate.builder().build()))
                .exitGates(Collections.nCopies(noOfExitGates, ExitGate.builder().build()))
                .build();

    }
}
