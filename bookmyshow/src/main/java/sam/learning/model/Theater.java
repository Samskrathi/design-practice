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
@Table(name = "theaters")
@NoArgsConstructor
@AllArgsConstructor
public class Theater extends BaseModel {

    private String name;
    private String address;

    @OneToMany
    private List<Screen> screens = new ArrayList<>();

    @OneToMany
    private List<Show> shows  = new ArrayList<>();
}
