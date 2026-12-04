package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
