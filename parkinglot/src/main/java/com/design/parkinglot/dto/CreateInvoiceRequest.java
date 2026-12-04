package com.design.parkinglot.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CreateInvoiceRequest {

    private Long ticketId;
    private Long exitGateId;
    private LocalDateTime exitTime;

}
