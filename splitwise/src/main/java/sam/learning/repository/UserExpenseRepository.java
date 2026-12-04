package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sam.learning.model.UserExpense;

@Repository
public interface UserExpenseRepository extends JpaRepository<UserExpense, Long> {
}
