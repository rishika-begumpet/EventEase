package eventease_backend.service;

import eventease_backend.entity.Event;
import java.util.List;
import java.util.Optional;
import eventease_backend.dto.EventRequest;
import java.util.List;

public interface EventService {

    Event createEvent(Event event);

    Optional<Event> getEventById(Long eventId);

    List<Event> getAllEvents();

    Event updateEvent(Long eventId, Event event);

    void deleteEvent(Long eventId);

    Event createEvent(EventRequest request, String organizerEmail);

    List<Event> getEventsByOrganizer(String organizerEmail);
    List<Event> getPublishedEvents();
    Event publishEvent(Long eventId, String organizerEmail);
}