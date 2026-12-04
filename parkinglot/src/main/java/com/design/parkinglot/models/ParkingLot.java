package com.design.parkinglot.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Getter
@SuperBuilder
@AllArgsConstructor
public class ParkingLot extends BaseModel {

    public ParkingLot() {
        super();
    }
    private String name;
    private String address;
    private List<ParkingFloor> floors = new ArrayList<>();
    private List<Gate> entryGates = new ArrayList<>();
    private List<Gate> exitGates = new ArrayList<>();
    private DisplayBoard displayBoard;

}
