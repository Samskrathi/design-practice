package sam.learning.strategy;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import sam.learning.model.Booking;
import sam.learning.model.SeatType;
import sam.learning.model.ShowSeat;

import java.util.List;

@Component
public class SeatBasedPricingStrategy implements PricingStrategy{

    @Override
    public Double calculatePrice(Booking booking) {
        List<ShowSeat> showSeats = booking.getShowSeats();
        return showSeats.stream().mapToDouble(
                seat -> getPrice(seat.getSeat().getSeatType())
        ).sum();
    }

    private static double getPrice(SeatType seatType) {

        switch (seatType) {
            case DIAMOND -> {
                return 500.0;
            }
            case GOLD -> {
                return 250.0;
            }
            case PLATINUM -> {
                return 750.0;
            }

        }

        throw new IllegalArgumentException("Invalid seat");


    }
}
