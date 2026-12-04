package com.design.parkinglot.controller;

import com.design.parkinglot.dto.CreateParkingLotRequest;
import com.design.parkinglot.models.ParkingLot;
import com.design.parkinglot.service.ParkingLotService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/parking-lot")
@AllArgsConstructor
public class ParkingLotController {

    private ParkingLotService parkingLotService;

    //create parkinglot
    @PostMapping
    public ParkingLot createParkingLot(@RequestBody CreateParkingLotRequest createParkingLotRequest) {
        ParkingLot parkingLot = createParkingLotRequest.toParkingLot();
        parkingLotService.createParkingLot(parkingLot);
        return parkingLot;
    }

    @GetMapping("/{id}")
    public ParkingLot getParkingLot(@PathVariable("id") Long id) {
        return parkingLotService.getParkingLot(id);

    }
}
