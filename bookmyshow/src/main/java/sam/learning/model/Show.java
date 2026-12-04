package sam.learning.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "shows")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Show extends BaseModel {

    @ManyToOne
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne
    private Screen screen;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String language;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<Feature> features = new ArrayList<>();

    @OneToMany(mappedBy = "show")
    private List<ShowSeat> showSeats = new ArrayList<>();
}
