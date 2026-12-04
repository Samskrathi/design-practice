package sam.learning.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "expenses")
public class Expense extends BaseModel {
    private String description;
    private Double amount;
    private LocalDateTime creationDate;

    @ManyToMany
    private List<User> users = new ArrayList<>();

    @OneToMany(mappedBy = "expense")
    private List<UserExpense> paidBy;

    @OneToMany(mappedBy = "expense")
    private List<UserExpense> owedBy;

    @Enumerated(EnumType.STRING)
    private ExpenseStatus expenseStatus;

}
