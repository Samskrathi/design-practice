package com.design.parkinglot.dto;

import com.design.parkinglot.generators.ParkingLotId;
import com.design.parkinglot.models.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CreateTicketRequest {

    private Long parkingLotId;
    private VehicleType vehicleType;
    private String vehicleNumber;
    private Long entryGateId;

}
