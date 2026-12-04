package com.design.parkinglot.controller;

import com.design.parkinglot.dto.CreateTicketRequest;
import com.design.parkinglot.models.Ticket;
import com.design.parkinglot.service.TicketService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/tickets")
@AllArgsConstructor
public class TicketController {

    private TicketService ticketService;

    @PostMapping
    public Ticket createTicket(@RequestBody CreateTicketRequest ticketRequest) {
        return ticketService.createTicket(ticketRequest);

    }


}
