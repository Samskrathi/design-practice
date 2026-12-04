package com.design.parkinglot.service;

import com.design.parkinglot.dto.CreateTicketRequest;
import com.design.parkinglot.generators.TicketId;
import com.design.parkinglot.models.ParkingSpot;
import com.design.parkinglot.models.SpotStatus;
import com.design.parkinglot.models.Ticket;
import com.design.parkinglot.repository.TicketRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class TicketService {

    private ParkingSpotService  parkingSpotService;
    private VehicleService vehicleService;
    private TicketRepository ticketRepository;


    public Ticket createTicket(CreateTicketRequest ticketRequest) {

        ParkingSpot parkingSpot = parkingSpotService.allocateSpot(ticketRequest.getParkingLotId(), ticketRequest.getVehicleType());

        if(parkingSpot == null) {
            throw new RuntimeException("Parking Spot is null");

        }
        parkingSpot.setSpotStatus(SpotStatus.OCCUPIED);

        parkingSpotService.updateParkingSpot(parkingSpot);

        Ticket ticket = Ticket.builder()
                .id(TicketId.nextId())
                .entryTime(LocalDateTime.now())
                .spotId(parkingSpot.getId())
                .vehicle(vehicleService.findOrCreate(ticketRequest.getVehicleNumber(), ticketRequest.getVehicleType()))
                .entryGateId(ticketRequest.getEntryGateId())
                .build();

        return ticketRepository.save(ticket);


    }

    public Ticket getTicket(Long ticketId) {

        return ticketRepository.getTicketById(ticketId);

    }
}
