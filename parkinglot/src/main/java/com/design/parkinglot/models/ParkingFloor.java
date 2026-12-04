package com.design.parkinglot.models;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@SuperBuilder
@Getter
@Setter
public class ParkingFloor extends BaseModel{

    private Long floorNumber;

    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    private DisplayBoard displayBoard;

    private PaymentCounter paymentCounter;

}
