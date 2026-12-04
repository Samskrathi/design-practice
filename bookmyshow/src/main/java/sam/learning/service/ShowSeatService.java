package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.model.ShowSeat;
import sam.learning.repository.ShowSeatRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ShowSeatService {

    private ShowSeatRepository showSeatRepository;

    public void create(List<ShowSeat> showSeats) {
        showSeatRepository.saveAll(showSeats);
    }

    public List<ShowSeat> getShowSeats(List<Long> showIds) {
        return showSeatRepository.findAllById(showIds);
    }

    public void saveAll(List<ShowSeat> lockedSeats) {
        showSeatRepository.saveAll(lockedSeats);
    }
}
