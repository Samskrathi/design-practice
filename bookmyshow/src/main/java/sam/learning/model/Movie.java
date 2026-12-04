package sam.learning.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "movies")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie extends BaseModel {

    private String title;

    @OneToMany(mappedBy = "movie")
    private List<Show> shows = new ArrayList<>();

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<Language> languages = new ArrayList<>();

    private Double rating;
    private String genre;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<Feature> features  = new ArrayList<>();
}
