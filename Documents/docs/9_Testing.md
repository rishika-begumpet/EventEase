# 09 — TESTING STRATEGY

## 1. Objective

The objective of testing EventEase is to ensure that all features work as expected, business rules are correctly enforced, user data is protected, and the application is ready for deployment.

Testing will cover the frontend, backend, database, payment processing, booking workflows, and integration between components.

## 2. Testing Levels

### 2.1 Unit Testing
Test individual methods and components independently.

**Backend:**
- Service-layer business logic.
- Booking availability calculations.
- Ticket and seat calculations.
- Payment status handling.
- Review and rating validation.
- User authentication and authorization.

**Frontend:**
- Form validation.
- Component rendering.
- Input handling.
- Error and success messages.

### 2.2 Integration Testing
Verify communication between different application components.

Test:
- Controller-to-service communication.
- Service-to-repository communication.
- Backend-to-MySQL integration.
- Frontend-to-backend API integration.
- Payment gateway integration.
- QR code generation and validation.

### 2.3 System Testing
Test the complete EventEase application as a single system.

Verify:
- User registration and login.
- Event browsing and searching.
- Event booking.
- Payment processing.
- Booking confirmation.
- QR code generation.
- Booking cancellation.
- Organizer event management.
- Customer reviews and ratings.

### 2.4 User Acceptance Testing (UAT)
Verify that the application meets the expected requirements from the perspective of customers and organizers.

## 3. Functional Test Cases

### 3.1 Authentication
- Register with valid details.
- Reject duplicate email addresses.
- Reject invalid registration details.
- Login with valid credentials.
- Reject incorrect credentials.
- Verify role-based access.
- Test logout functionality.

### 3.2 Event Management
- Organizer creates an event.
- Validate mandatory event information.
- Organizer updates event details.
- Organizer publishes an event.
- Organizer unpublishes an event.
- Users can view published events.
- Users cannot book unpublished events.

### 3.3 Event Booking
- Book an event with available seats.
- Reject booking when seats are unavailable.
- Verify booking quantity and total price.
- Prevent duplicate booking submissions.
- Verify booking status.
- Test cancellation and seat restoration.

### 3.4 Concurrent Booking
- Multiple users attempt to book the same available seats.
- Verify that total confirmed bookings never exceed available capacity.
- Ensure database transactions maintain consistency.
- Verify that failed transactions do not leave partially completed bookings.

### 3.5 Payment Testing
Test both supported payment approaches.

**Online Payment:**
- Successful payment.
- Failed payment.
- Cancelled payment.
- Duplicate payment callback.
- Payment timeout.
- Verify payment status against booking status.

**Alternative Payment:**
- Verify the alternative payment workflow.
- Confirm booking only after the required payment verification.
- Prevent unauthorized payment confirmation.

Use payment gateway sandbox credentials during testing.

### 3.6 QR Code Testing
- Generate QR code after successful booking.
- Verify QR code contains the correct booking reference.
- Validate a legitimate QR code.
- Reject invalid QR codes.
- Reject duplicate check-in attempts.
- Reject cancelled booking QR codes.

### 3.7 Reviews and Ratings
- Submit a review for an eligible event.
- Validate rating range.
- Reject empty or invalid reviews.
- Verify event average rating calculation.
- Prevent unauthorized reviews.
- Verify review display.

## 4. Database Testing

Verify:
- Primary key constraints.
- Foreign key relationships.
- Unique constraints.
- NOT NULL constraints.
- Transaction rollback.
- Data consistency.
- Correct cascading behaviour.
- Prevention of duplicate records.

## 5. Security Testing

Verify:
- Passwords are securely hashed.
- Unauthorized users cannot access protected endpoints.
- Customers cannot access organizer-only features.
- Organizers cannot access administrator-only operations.
- API validation prevents invalid input.
- SQL injection protection.
- Authentication token validation.
- Sensitive payment information is not exposed.

## 6. Performance Testing

Evaluate:
- API response time.
- Event listing performance.
- Database query performance.
- Multiple simultaneous booking requests.
- Application behaviour under increased traffic.

Pay particular attention to concurrent booking operations.

## 7. Testing Tools

| Tool | Purpose |
|---|---|
| JUnit 5 | Java unit testing |
| Mockito | Mocking dependencies |
| Spring Boot Test | Backend integration testing |
| Postman | API testing |
| React Testing Library | Frontend component testing |
| MySQL | Database testing |
| Browser DevTools | Frontend debugging |
| Payment Sandbox | Payment workflow testing |

## 8. Bug Tracking

Every identified issue should be documented with:

- Bug ID.
- Description.
- Steps to reproduce.
- Expected result.
- Actual result.
- Severity.
- Status.

Bug statuses:

1. Open
2. In Progress
3. Fixed
4. Retesting
5. Closed

## 9. Deployment Readiness Checklist

Before deployment, verify:

- [ ] All critical unit tests pass.
- [ ] Backend integration tests pass.
- [ ] Frontend and backend integration works.
- [ ] Authentication and authorization work correctly.
- [ ] Event creation and publishing work.
- [ ] Booking and cancellation work.
- [ ] Concurrent booking scenarios pass.
- [ ] Payment workflows are verified.
- [ ] QR code generation and validation work.
- [ ] Customer reviews and ratings work.
- [ ] Database constraints are verified.
- [ ] Security checks are completed.
- [ ] No critical or high-severity bugs remain.
- [ ] Production environment configuration is verified.

## 10. Final Testing Goal

EventEase will be considered ready for deployment when all critical business workflows function correctly, important test cases pass, data integrity is maintained, and no unresolved critical security or functional issues remain.