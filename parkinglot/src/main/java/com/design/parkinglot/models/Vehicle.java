package com.design.parkinglot.models;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Getter
@Setter
public class Vehicle extends BaseModel{

    private String vehicleNumber;
    private VehicleType vehicleType;

}
