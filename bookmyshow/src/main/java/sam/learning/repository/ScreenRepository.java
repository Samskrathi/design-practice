package sam.learning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sam.learning.model.Screen;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
}
