package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sam.learning.dto.MovieRequest;
import sam.learning.model.Movie;
import sam.learning.service.MovieService;

@RestController
@RequestMapping("/movie")
@AllArgsConstructor
public class MovieController {

    private MovieService movieService;

    @GetMapping("/{id}")
    public Movie getMovie(@PathVariable Long id) {
        return movieService.getMovie(id);

    }

    @PostMapping
    public Movie createMovie(@RequestBody MovieRequest movieRequest) {
        return movieService.createMovie(movieRequest.toMovie());
    }
}
