package sam.learning.model;

import jakarta.persistence.*;

@Entity
@Table(name = "group_expenses")
public class GroupExpense extends BaseModel {

    @OneToOne
    private Expense expense;

    @ManyToOne
    private Group group;
}
