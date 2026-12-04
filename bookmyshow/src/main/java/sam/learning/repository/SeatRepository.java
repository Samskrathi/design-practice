package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.Seat;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findAllByHall_Id(Long hallId);
}
