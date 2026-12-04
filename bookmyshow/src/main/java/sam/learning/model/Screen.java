package sam.learning.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "screens")
@NoArgsConstructor
@AllArgsConstructor
public class Screen extends BaseModel {

    private String screenNumber;

    @OneToMany
    private List<Seat> seats = new ArrayList<>();
}
