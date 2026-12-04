package sam.learning.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@Table(name = "bookings")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
public class Booking extends BaseModel{

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Show show;

    @ManyToMany
    private List<ShowSeat> showSeats =  new ArrayList<>();
    private Double amount;
    private BookingStatus bookingStatus;
    private LocalDateTime bookingDate;

}
