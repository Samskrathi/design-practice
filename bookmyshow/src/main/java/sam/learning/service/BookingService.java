package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import sam.learning.dto.BookingRequest;
import sam.learning.model.*;
import sam.learning.repository.BookingRepository;
import sam.learning.strategy.PricingStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class BookingService {

    private BookingRepository bookingRepository;
    private CustomerService customerService;
    private ShowService showService;
    private ShowSeatService showSeatService;
    private PricingStrategy pricingStrategies;

    public Booking createBooking(BookingRequest bookingRequest) {

        //validate customer id
        //validate showId
        //validate show seats
        //- if seats are available

        Customer customer = customerService.getCustomerInternal(bookingRequest.getCustomerId());
        if(customer == null) {
            throw new NoSuchElementException("Customer not found");
        }

        Show show = showService.getShowInternal(bookingRequest.getShowId());
        if(show == null) {
            throw new NoSuchElementException("Show not found");
        }

        List<ShowSeat> lockedSeats = getShowSeats(bookingRequest);

        Booking booking = Booking.builder()
                .show(show)
                .customer(customer)
                .showSeats(lockedSeats)
                .bookingDate(LocalDateTime.now())
                .bookingStatus(BookingStatus.PENDING)
                .build();

        Double amount = pricingStrategies.calculatePrice(booking);

        booking.setAmount(amount);

        return bookingRepository.save(booking);

        //update show seat status to locked
        //svae the show seats
        //save booking

    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public List<ShowSeat> getShowSeats(BookingRequest bookingRequest) {
        List<ShowSeat> showSeats = showSeatService.getShowSeats(bookingRequest.getShowSeatId());

        for(ShowSeat showSeat : showSeats) {
            if(showSeat.getStatus() != SeatStatus.FREE) {
                throw new NoSuchElementException("Seat is not free");
            }
        }

        List<ShowSeat> lockedSeats = showSeats.stream().map(showSeat ->
                ShowSeat.builder()
                        .status(SeatStatus.LOCKED)
                        .build())
                        .toList();

        showSeatService.saveAll(lockedSeats);
        return lockedSeats;
    }
}
