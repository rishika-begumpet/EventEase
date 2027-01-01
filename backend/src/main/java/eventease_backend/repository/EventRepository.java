package eventease_backend.repository;

import eventease_backend.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByOrganizer_Email(String email);
    List<Event> findByStatusOrderByEventDateAsc(String status);
}