package eventease_backend.service.impl;

import eventease_backend.dto.EventRequest;
import eventease_backend.entity.Event;
import eventease_backend.entity.User;
import eventease_backend.repository.EventRepository;
import eventease_backend.repository.UserRepository;
import eventease_backend.service.EventService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import eventease_backend.entity.EventCategory;
import eventease_backend.repository.EventCategoryRepository;


@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final EventCategoryRepository eventCategoryRepository;

    public EventServiceImpl(
            EventRepository eventRepository,
            UserRepository userRepository, EventCategoryRepository eventCategoryRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.eventCategoryRepository = eventCategoryRepository;
    }

    @Override
    public Event createEvent(EventRequest request, String organizerEmail) {

        User organizer = userRepository.findByEmail(organizerEmail)
                .orElseThrow(() -> new RuntimeException("Organizer not found"));
        EventCategory category = eventCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Event category not found"));

        if (!Boolean.TRUE.equals(category.getIsActive())) {
            throw new RuntimeException("Selected event category is inactive");
        }

        Event event = new Event();

        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setVenue(request.getVenue());
        event.setCity(request.getCity());
        event.setEventDate(request.getEventDate());
        event.setStartTime(request.getStartTime());
        event.setEndTime(request.getEndTime());
        event.setTotalSeats(request.getTotalSeats());
        event.setAvailableSeats(request.getTotalSeats());
        event.setTicketPrice(request.getTicketPrice());

        event.setStatus("DRAFT");
        event.setBookingMode("QUANTITY");
        event.setOrganizer(organizer);
        event.setCategory(category);

        return eventRepository.save(event);
    }

    @Override
    public List<Event> getEventsByOrganizer(String organizerEmail) {

        return eventRepository.findByOrganizer_Email(organizerEmail);
    }

    @Override
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public Optional<Event> getEventById(Long eventId) {
        return eventRepository.findById(eventId);
    }

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public Event updateEvent(Long eventId, Event updatedEvent) {

        Event existingEvent = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        existingEvent.setTitle(updatedEvent.getTitle());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setVenue(updatedEvent.getVenue());
        existingEvent.setCity(updatedEvent.getCity());
        existingEvent.setEventDate(updatedEvent.getEventDate());
        existingEvent.setStartTime(updatedEvent.getStartTime());
        existingEvent.setEndTime(updatedEvent.getEndTime());
        existingEvent.setTotalSeats(updatedEvent.getTotalSeats());
        existingEvent.setAvailableSeats(updatedEvent.getAvailableSeats());
        existingEvent.setTicketPrice(updatedEvent.getTicketPrice());

        return eventRepository.save(existingEvent);
    }

    @Override
    public void deleteEvent(Long eventId) {
        eventRepository.deleteById(eventId);
    }
    @Override
    public List<Event> getPublishedEvents() {
        return eventRepository.findByStatusOrderByEventDateAsc("PUBLISHED");
    }

    @Override
    public Event publishEvent(Long eventId, String organizerEmail) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (!event.getOrganizer().getEmail().equals(organizerEmail)) {
            throw new RuntimeException("You are not authorized to publish this event");
        }

        if (!"DRAFT".equals(event.getStatus())) {
            throw new RuntimeException("Only draft events can be published");
        }

        if (!event.getEventDate().isAfter(java.time.LocalDate.now())) {
            throw new RuntimeException("Event date must be in the future");
        }

        if (event.getEndTime().isBefore(event.getStartTime())
                || event.getEndTime().equals(event.getStartTime())) {
            throw new RuntimeException("End time must be after start time");
        }

        event.setStatus("PUBLISHED");

        return eventRepository.save(event);
    }
}