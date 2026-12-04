package sam.learning.service;

import org.springframework.stereotype.Service;
import sam.learning.model.Seat;
import sam.learning.repository.SeatRepository;

import java.util.List;

@Service
public class SeatService {

    private SeatRepository seatRepository;

    public List<Seat> saveAll(List<Seat> seats) {
        return seatRepository.saveAll(seats);
    }

    public List<Seat> getAll(Long screenId) {
        return seatRepository.findAllByHall_Id(screenId);
    }
}
