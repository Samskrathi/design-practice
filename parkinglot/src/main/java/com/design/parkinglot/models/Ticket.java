package com.design.parkinglot.models;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@SuperBuilder
@Getter
public class Ticket extends BaseModel{

    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private Long spotId;
    private Long entryGateId;

}
