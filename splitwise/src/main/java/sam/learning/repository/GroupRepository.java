package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sam.learning.model.Group;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
}
