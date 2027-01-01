package eventease_backend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

    @Entity
    @Table(name = "events")
    @Getter
    @Setter
    public class Event {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "event_id")
        private Long eventId;

        @Column(nullable = false, length = 150)
        private String title;

        @Column(columnDefinition = "TEXT")
        private String description;

        @Column(nullable = false, length = 150)
        private String venue;

        @Column(nullable = false, length = 100)
        private String city;

        @Column(name = "event_date", nullable = false)
        private LocalDate eventDate;

        @Column(name = "start_time", nullable = false)
        private LocalTime startTime;

        @Column(name = "end_time", nullable = false)
        private LocalTime endTime;

        @Column(name = "total_seats", nullable = false)
        private Integer totalSeats;

        @Column(name = "available_seats", nullable = false)
        private Integer availableSeats;

        @Column(name = "ticket_price", nullable = false, precision = 10, scale = 2)
        private BigDecimal ticketPrice;

        @Column(nullable = false, length = 20)
        private String status = "DRAFT";
        @Column(name = "booking_mode", nullable = false, length = 20)
        private String bookingMode = "QUANTITY";

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "category_id", nullable = false)
        private EventCategory category;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "organizer_id", nullable = false)
        private User organizer;

        @CreationTimestamp
        @Column(name = "created_at", updatable = false)
        private LocalDateTime createdAt;

        @UpdateTimestamp
        @Column(name = "updated_at")
        private LocalDateTime updatedAt;
    }

