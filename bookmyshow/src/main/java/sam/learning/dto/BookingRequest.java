package sam.learning.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class BookingRequest {
    private Long customerId;
    private Long showId;
    private List<Long> showSeatId ;
}
