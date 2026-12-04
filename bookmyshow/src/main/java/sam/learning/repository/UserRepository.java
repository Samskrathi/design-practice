package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sam.learning.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
