package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.ShowSeat;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {
}
