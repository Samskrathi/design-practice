package com.design.parkinglot.repository;

import com.design.parkinglot.models.Ticket;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TicketRepository {

    private static List<Ticket> tickets = new ArrayList<>();

    public Ticket save(Ticket ticket) {
        tickets.add(ticket);
        return ticket;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Ticket getTicketById(Long ticketId) {
        return tickets.stream().filter(ticket -> ticket.getId().equals(ticketId)).findFirst().orElse(null);
    }

}
