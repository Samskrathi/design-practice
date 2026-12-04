package sam.learning.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tickets")
@NoArgsConstructor
@AllArgsConstructor
public class Ticket extends BaseModel {

    private String ticketID;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Theater theater;

    private double price;

    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus;
}
