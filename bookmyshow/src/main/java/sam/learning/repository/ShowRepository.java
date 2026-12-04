package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.Show;

public interface ShowRepository extends JpaRepository<Show, Long> {
}
