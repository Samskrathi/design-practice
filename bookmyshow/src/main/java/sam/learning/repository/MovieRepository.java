package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
