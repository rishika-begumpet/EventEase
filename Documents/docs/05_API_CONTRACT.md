# EventEase – API Contract

**Document:** 05_API_CONTRACT.md  
**Project:** EventEase – Event Booking and Management System  
**Version:** 1.0  
**Status:** Initial API Design

---

## 1. API Overview

EventEase uses REST APIs to connect the React frontend with the Spring Boot backend.

**Base URL:** `/api/v1`

**Data format:** JSON  
**Authentication:** JWT Bearer Token  
**Database:** MySQL 8  
**Architecture:** Modular Monolith

### 1.1 API Conventions

- Use HTTP methods according to REST conventions.
- Use JSON for requests and responses.
- Use DTOs instead of exposing database entities.
- Validate all incoming requests.
- Enforce authorization on the backend.
- Never expose passwords, password hashes or payment secrets.

### 1.2 Standard Response

Successful response:

```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {}
}
```

Error response:

```json
{
  "success": false,
  "message": "Validation failed",
  "errors": [
    {
      "field": "email",
      "message": "Invalid email address"
    }
  ]
}
```

---

## 2. Authentication APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/auth/register/customer` | Customer registration | Public |
| POST | `/auth/register/organizer` | Organizer registration | Public |
| POST | `/auth/login` | Login | Public |
| POST | `/auth/refresh` | Refresh access token | Valid refresh token |
| POST | `/auth/logout` | Logout | Authenticated |

### Rules

- Passwords must be hashed using BCrypt.
- Users cannot choose the ADMIN role during registration.
- Admin accounts are created by an authorized admin.
- Organizer accounts require admin verification before event publishing.
- JWT access tokens are short-lived.
- Refresh tokens use secure HttpOnly cookies with rotation and revocation.
- Blocked users cannot access protected operations.

---

## 3. User Management APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| GET | `/users/me` | View own profile | Authenticated |
| PUT | `/users/me` | Update profile | Authenticated |
| PATCH | `/users/me/password` | Change password | Authenticated |
| GET | `/users` | List users | Admin |
| GET | `/users/{userId}` | View user details | Admin |
| PATCH | `/users/{userId}/status` | Block or activate account | Admin |

Profile updates allow name and phone changes. Email changes are excluded from Version 1.

---

## 4. Event Management APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/events` | Create event | Organizer |
| GET | `/events` | Browse published events | Public |
| GET | `/events/{eventId}` | View event details | Public |
| PUT | `/events/{eventId}` | Update event | Event owner |
| DELETE | `/events/{eventId}` | Delete eligible draft | Event owner |
| POST | `/events/{eventId}/submit` | Submit for approval | Event owner |
| GET | `/organizer/events` | View own events | Organizer |
| PATCH | `/admin/events/{eventId}/approve` | Approve event | Admin |
| PATCH | `/admin/events/{eventId}/reject` | Reject event | Admin |
| PATCH | `/admin/events/{eventId}/suspend` | Suspend event | Admin |

### Event statuses

- DRAFT
- PENDING_APPROVAL
- PUBLISHED
- REJECTED
- SUSPENDED
- CANCELLED
- COMPLETED

### Rules

- New events are created as drafts.
- Admin approval is required before publication.
- Only approved organizers can submit events.
- Organizers can manage only their own events.
- Published event changes affecting important details may require reapproval.

---

## 5. Ticket Categories and Inventory APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/events/{eventId}/ticket-categories` | Create ticket category | Organizer |
| GET | `/events/{eventId}/ticket-categories` | View ticket categories | Public |
| PUT | `/ticket-categories/{id}` | Update category | Event owner |
| DELETE | `/ticket-categories/{id}` | Delete eligible category | Event owner |
| GET | `/events/{eventId}/availability` | Check availability | Public |
| POST | `/events/{eventId}/seats` | Create seats | Organizer |
| GET | `/events/{eventId}/seats` | View seat layout | Public |
| PATCH | `/seats/{seatId}/block` | Block seat | Event owner |
| PATCH | `/seats/{seatId}/unblock` | Unblock seat | Event owner |

### Rules

- Events support quantity-based or seat-selection booking.
- Organizers cannot reduce inventory below confirmed bookings.
- Blocked seats cannot be reserved.
- Inventory updates must use transactions and appropriate database locking.

---

## 6. Booking APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/bookings/quantity` | Create quantity booking | Customer |
| POST | `/bookings/seats` | Create seat booking | Customer |
| GET | `/bookings/me` | View booking history | Customer |
| GET | `/bookings/{bookingId}` | View booking details | Owner/Admin |
| POST | `/bookings/{bookingId}/cancel` | Request cancellation | Customer |
| GET | `/bookings/{bookingId}/status` | Check booking status | Owner/Admin |

### Booking rules

- Only authenticated customers can book.
- Backend calculates the final amount.
- Inventory is temporarily reserved for 10 minutes.
- Booking starts with `PENDING_PAYMENT`.
- Successful verified payment changes booking to `CONFIRMED`.
- Expired or failed reservations release inventory.
- Seat selection must prevent two customers reserving the same seat.
- All requested seats must be reserved together or none of them.
- Delayed payment success after reservation expiry must be reconciled safely and refunded when confirmation is no longer possible.

### Booking statuses

- PENDING_PAYMENT
- CONFIRMED
- EXPIRED
- CANCELLED
- REFUND_PENDING
- REFUNDED

---

## 7. Payment and Refund APIs

### 7.1 Payment APIs

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/payments/create-order` | Create Razorpay order | Customer |
| POST | `/payments/verify` | Verify payment | Customer |
| POST | `/payments/webhook` | Process Razorpay events | Razorpay |
| GET | `/payments/{paymentId}` | View payment details | Owner/Admin |
| GET | `/payments/booking/{bookingId}` | View payment attempts | Owner/Admin |

### Payment rules

- Razorpay test mode is used initially.
- Backend creates payment orders using the booking amount.
- Backend verifies Razorpay payment signatures.
- Webhook signatures must be verified using the raw request body.
- Webhook processing must be idempotent.
- Only verified successful payments can confirm bookings.
- Multiple payment attempts must be supported.
- Never store card numbers, CVV or UPI