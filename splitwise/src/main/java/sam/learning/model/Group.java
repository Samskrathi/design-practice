package sam.learning.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Getter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_groups")
public class Group extends BaseModel{

    private String name;

    @ManyToMany
    private List<User> members;

    @ManyToOne
    private User createBy;

    @ManyToMany
    private List<User> admins;
}
