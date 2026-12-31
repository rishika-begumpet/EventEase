# EventEase – Database Design

## 1. Database Overview

**Database Name:** `eventease_db`  
**Database:** MySQL 8.0.46  
**Storage Engine:** InnoDB  
**Architecture:** Modular Monolith

The EventEase database manages users, events, tickets, bookings, payments, refunds, QR codes, check-ins, reviews, notifications and audit logs.

## 2. Database Tables

The database contains 16 main tables.

| No. | Table | Purpose |
|---|---|---|
| 1 | users | Stores customer, organizer and admin accounts |
| 2 | events | Stores event information |
| 3 | event_categories | Stores event categories |
| 4 | ticket_categories | Stores ticket types, prices and quantities |
| 5 | seats | Stores event seating information and reservation details |
| 6 | bookings | Stores customer bookings |
| 7 | booking_items | Stores ticket quantities and price snapshots |
| 8 | booking_seats | Connects bookings with selected seats |
| 9 | payments | Stores payment transactions |
| 10 | refunds | Stores refund requests and processing information |
| 11 | qr_codes | Stores booking QR-code information |
| 12 | check_ins | Stores successful event check-ins |
| 13 | event_images | Stores event image URLs |
| 14 | notifications | Stores user notifications |
| 15 | reviews | Stores customer ratings and reviews |
| 16 | audit_logs | Stores important platform activities |

## 3. Main Relationships

- One user can organize multiple events.
- One event category can contain multiple events.
- One event can have multiple ticket categories and seats.
- One customer can create multiple bookings.
- One event can receive multiple bookings.
- One booking can contain multiple booking items and booking seats.
- One ticket category can appear in multiple booking items.
- One booking can have multiple payment attempts.
- One payment can have multiple refund records.
- One booking has one QR code.
- One QR code can have zero or one successful check-in.
- One event can have multiple images and reviews.
- One user can create multiple reviews and notifications.
- Users can request refunds and authorized users can review them.
- Users can perform multiple check-ins and generate audit-log entries.

## 4. User and Security Design

Supported roles:

- CUSTOMER
- ORGANIZER
- ADMIN

Account statuses:

- ACTIVE
- BLOCKED
- PENDING_VERIFICATION

Passwords are stored as BCrypt hashes.

Admin accounts are created by authorized administrators. Public admin registration is not permitted.

## 5. Booking and Inventory Management

EventEase supports two booking modes:

1. Quantity-based booking.
2. Seat-selection booking.

Organizers select the booking mode for each event.

### Temporary reservation

The temporary reservation duration is 10 minutes.

The `seats` table contains:

- `reserved_booking_id`
- `reservation_expires_at`

The `reserved_booking_id` column references `bookings.booking_id` through the foreign key `fk_seat_reserved_booking`.

The backend must use database transactions and row-level locking to prevent two customers from reserving the same seat simultaneously.

Reservation lifecycle:

1. Customer selects a seat.
2. Backend checks availability.
3. Backend locks the seat record and creates a temporary reservation.
4. Reservation expires after 10 minutes if payment is not completed.
5. Successful payment confirms the booking.
6. Failed or expired reservations release the seat.

The backend must enforce these rules. Database columns alone do not implement the reservation lifecycle.

## 6. Booking Status

Supported booking statuses:

- PENDING_PAYMENT
- CONFIRMED
- EXPIRED
- CANCELLED
- REFUND_PENDING
- REFUNDED

Check-in status is managed separately through QR codes and check-in records.

## 7. Payment and Refund Management

Payment gateway: Razorpay.

Initial implementation will use Razorpay Test Mode.

Payment requirements:

- Backend-generated payment orders.
- Payment signature verification.
- Webhook verification.
- Idempotent payment processing.
- Multiple payment attempts where necessary.
- Refund tracking.

The application must never store card numbers, CVV values or UPI PINs.

## 8. QR Code and Check-in

Each confirmed booking receives one QR code.

QR codes must:

- Be uniquely associated with a booking.
- Be validated by the backend.
- Be usable only by authorized organizers.
- Reject cancelled, refunded and invalid bookings.
- Prevent duplicate check-ins.

Only successful check-ins are recorded in the check_ins table.

## 9. Customer Reviews

Reviews are included in Version 1.

Rules:

- Only authenticated customers can review.
- A customer must have a confirmed booking.
- The event must be completed.
- Rating must be between 1 and 5.
- One review per customer per event.
- Customers can edit or delete their own reviews.
- Administrators can moderate reviews.

## 10. Important Database Constraints

- Primary keys uniquely identify records.
- Foreign keys maintain referential integrity.
- User email addresses are unique.
- Booking references are unique.
- Payment gateway order IDs are unique.
- QR tokens are unique.
- One QR code per booking.
- One review per customer per event.
- Seat numbers are unique within an event.
- Booking item combinations are unique within a booking.
- Refund amounts must be positive.
- Rating values must be between 1 and 5.

## 11. Transaction and Concurrency Requirements

The backend must enforce:

- No duplicate active seat reservations.
- No ticket overselling.
- Atomic booking and inventory updates.
- Safe payment confirmation.
- Duplicate webhook protection.
- Duplicate QR check-in prevention.
- Correct release of expired reservations.

These requirements must be implemented and tested in the Spring Boot service layer using appropriate database transactions and locking.

## 12. Database Validation

Database validation performed in MySQL Workbench:

- Confirmed `eventease_db` schema.
- Verified the 16 expected tables.
- Inspected foreign-key relationships.
- Inspected indexes on booking_seats.
- Verified reservation columns in seats.
- Added and verified `fk_seat_reserved_booking`.

## 13. Development Notes

The database design is the reference for backend implementation.

Any future database changes must be documented and reflected in the database migration scripts.

The final implementation must be tested against the documented business rules, particularly booking concurrency, payment processing and reservation expiry.