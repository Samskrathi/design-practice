package sam.learning.dto;

import lombok.Data;
import sam.learning.model.Feature;
import sam.learning.model.Language;
import sam.learning.model.Movie;

import java.util.ArrayList;
import java.util.List;

@Data
public class MovieRequest {
    private String title;
    private Double rating;
    private List<Language> languages = new ArrayList<>();
    private String genre;
    private List<Feature> features  = new ArrayList<>();

    public Movie toMovie() {
        return Movie.builder()
                .title(title)
                .rating(rating)
                .languages(languages)
                .genre(genre)
                .features(features)
                .build();
    }

}
