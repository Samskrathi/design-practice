package com.design.parkinglot.models;

import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@SuperBuilder
public class Invoice extends BaseModel{

    private LocalDateTime exitTime;
    private Ticket ticket;
    private Double amount;
    private ExitGate exitGate;
    private Payment payment;

}
