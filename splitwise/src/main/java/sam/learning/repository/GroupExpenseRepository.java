package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sam.learning.model.GroupExpense;

@Repository
public interface GroupExpenseRepository extends JpaRepository<GroupExpense, Long> {
}
