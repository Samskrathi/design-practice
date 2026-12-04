package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.exception.MovieNotFoundException;
import sam.learning.model.Movie;
import sam.learning.repository.MovieRepository;

@Service
@AllArgsConstructor
public class MovieService {

    private MovieRepository movieRepository;

    public Movie getMovie(Long id) {
         return movieRepository.findById(id).orElseThrow(
                 ()-> new MovieNotFoundException(id)
         );
    }

    public Movie getMovieInternal(Long id) {
        return movieRepository.findById(id).orElse(
                null
        );
    }

    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);

    }


}
