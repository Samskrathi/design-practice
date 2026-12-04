package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.dto.CreateShowRequest;
import sam.learning.exception.ShowNotFoundException;
import sam.learning.model.*;
import sam.learning.repository.ShowRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class ShowService {

    private ShowRepository showRepository;
    private ScreenService screenService;
    private MovieService movieService;
    private SeatService seatService;
    private ShowSeatService showSeatService;

    public Show getShow(Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new ShowNotFoundException(id));

    }

    public Show getShowInternal(Long id) {
        return showRepository.findById(id)
                .orElse(null);

    }

    public Show createShow(CreateShowRequest request) {

        Screen screen = screenService.getScreenInternal(request.getScreenId());
        if(screen == null) {
            throw new NoSuchElementException("Screen not found");
        }

        Movie movie = movieService.getMovie(request.getMovieId());
        if(movie == null) {
            throw new NoSuchElementException("Movie not found");
        }

        List<Seat> seats = seatService.getAll(request.getScreenId());


        Show show = Show.builder()
                .screen(screen)
                .movie(movie)
                .language(request.getLanguage().toString())
                .startTime(request.getStartTime())
                .build();

        List<ShowSeat> showSeats = seats.stream().map(
                seat -> ShowSeat.builder()
                        .seat(seat)
                        .show(show)
                        .status(SeatStatus.FREE)
                        .build()
        ).toList();

        showSeatService.create(showSeats);
        return show;

    }
}
