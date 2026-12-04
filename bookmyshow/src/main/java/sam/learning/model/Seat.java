package sam.learning.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "seats")
@NoArgsConstructor
@AllArgsConstructor
public class Seat extends BaseModel {

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatType seatType;
}
