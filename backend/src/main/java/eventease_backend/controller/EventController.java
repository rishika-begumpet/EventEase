package eventease_backend.controller;

import eventease_backend.dto.EventRequest;
import eventease_backend.dto.EventResponse;
import eventease_backend.entity.Event;
import eventease_backend.service.EventService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventResponse> createEvent(
            @Valid @RequestBody EventRequest request,
            Principal principal) {

        Event event = eventService.createEvent(
                request, principal.getName());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(convertToResponse(event));
    }

    @GetMapping("/my-events")
    public ResponseEntity<List<EventResponse>> getMyEvents(
            Principal principal) {

        List<EventResponse> events = eventService
                .getEventsByOrganizer(principal.getName())
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(events);
    }

    @GetMapping("/published")
    public ResponseEntity<List<EventResponse>> getPublishedEvents() {

        List<EventResponse> events = eventService.getPublishedEvents()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(events);
    }
    @PostMapping("/{eventId}/publish")
    public ResponseEntity<EventResponse> publishEvent(
            @PathVariable Long eventId,
            Principal principal) {

        Event publishedEvent = eventService.publishEvent(
                eventId, principal.getName());

        return ResponseEntity.ok(convertToResponse(publishedEvent));
    }
    private EventResponse convertToResponse(Event event) {

        EventResponse response = new EventResponse();

        response.setEventId(event.getEventId());
        response.setTitle(event.getTitle());
        response.setDescription(event.getDescription());
        response.setVenue(event.getVenue());
        response.setCity(event.getCity());
        response.setEventDate(event.getEventDate());
        response.setStartTime(event.getStartTime());
        response.setEndTime(event.getEndTime());
        response.setTotalSeats(event.getTotalSeats());
        response.setAvailableSeats(event.getAvailableSeats());
        response.setTicketPrice(event.getTicketPrice());
        response.setStatus(event.getStatus());
        response.setCategoryId(event.getCategory().getCategoryId());
        response.setCategoryName(event.getCategory().getCategoryName());
        response.setOrganizerId(event.getOrganizer().getUserId());
        response.setCreatedAt(event.getCreatedAt());

        return response;
    }

}