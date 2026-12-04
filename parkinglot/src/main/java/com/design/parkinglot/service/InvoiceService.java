package com.design.parkinglot.service;

import com.design.parkinglot.dto.CreateInvoiceRequest;
import com.design.parkinglot.models.Invoice;
import com.design.parkinglot.models.ParkingSpot;
import com.design.parkinglot.models.Ticket;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class InvoiceService {

    private TicketService ticketService;
    private ParkingSpotService parkingSpotService;
    private FeePayFactory feePayFactory;


    public Invoice createInvoice(CreateInvoiceRequest invoiceRequest) {


        Ticket ticket = ticketService.getTicket(invoiceRequest.getTicketId());
        if(ticket == null) {
            throw new RuntimeException("Ticket Not Found");
        }

        ParkingSpot spot = parkingSpotService.getParkingSpot(ticket.getSpotId());

        parkingSpotService.updateParkingSpot(spot);

        double amount = feePayFactory.get(ticket.getVehicle().getVehicleType())
                .calculateFee(ticket.getEntryTime(), invoiceRequest.getExitTime());


        return Invoice.builder()
                .ticket(ticket)
                .createdAt(LocalDateTime.now())
                .exitTime(invoiceRequest.getExitTime())
                .amount(amount)
                .build();



    }
}
