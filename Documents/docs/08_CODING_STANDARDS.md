# EventEase – Coding Standards

**Document:** 08_CODING_STANDARDS.md  
**Project:** EventEase – Event Booking and Management System  
**Version:** 1.0  
**Status:** Development Standards

---

## 1. General Coding Principles

All EventEase code must follow these principles:

- Readability and maintainability.
- Separation of concerns.
- Reusable components and services.
- Secure coding practices.
- Meaningful naming conventions.
- Avoid unnecessary duplication.
- Keep methods focused on one responsibility.
- Write tests for important business logic.
- Follow the approved project architecture.

AI-generated code must be reviewed and understood before acceptance.

---

## 2. Java Coding Standards

### 2.1 Naming Conventions

| Element | Convention | Example |
|---|---|---|
| Class | PascalCase | UserService |
| Interface | PascalCase | UserRepository |
| Method | camelCase | createBooking() |
| Variable | camelCase | bookingId |
| Constant | UPPER_SNAKE_CASE | MAX_TICKET_LIMIT |
| Package | lowercase | com.eventease.booking |

### 2.2 General Rules

- Use meaningful class and variable names.
- Avoid unnecessary abbreviations.
- Keep methods small and focused.
- Avoid deeply nested conditions.
- Use appropriate access modifiers.
- Avoid hardcoded secrets and configuration values.
- Use `BigDecimal` for monetary calculations.
- Use appropriate Java date and time types.
- Handle nullable values carefully.
- Use enums for fixed status values.

### 2.3 Object-Oriented Design

- Follow encapsulation.
- Use interfaces where they provide meaningful abstraction.
- Prefer composition over unnecessary inheritance.
- Apply SOLID principles where appropriate.
- Avoid creating unnecessary classes or abstractions.

---

## 3. Spring Boot Backend Standards

### 3.1 Layered Architecture

The backend follows:

Controller → Service → Repository → Database

### Controller

- Handles HTTP requests and responses.
- Uses request and response DTOs.
- Performs no complex business logic.
- Delegates operations to services.
- Uses appropriate HTTP status codes.

### Service

- Contains business logic.
- Validates business rules.
- Coordinates repository operations.
- Manages transaction boundaries.
- Does not depend on HTTP-specific controller behavior.

### Repository

- Handles database access.
- Uses Spring Data JPA.
- Contains only persistence-related operations.
- Avoids business logic.

### Entity

- Represents database tables.
- Defines relationships and constraints.
- Does not expose internal persistence details through APIs.

### DTO

- Separates API data from database entities.
- Validates incoming request fields.
- Exposes only necessary response fields.
- Avoids returning password hashes or sensitive information.

---

## 4. Dependency Injection

- Prefer constructor injection.
- Avoid field injection.
- Use Spring-managed beans.
- Avoid unnecessary manual object creation for Spring-managed components.

Example:

```java
@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
}
```

---

## 5. Validation and Exception Handling

### Validation

- Use Jakarta Bean Validation.
- Use `@Valid` for request validation.
- Validate email, phone number and password.
- Validate ticket quantity and price.
- Validate booking and event status.
- Enforce authorization and ownership.

### Exception Handling

- Implement centralized exception handling using `@RestControllerAdvice`.
- Use meaningful custom exceptions.
- Return consistent error responses.
- Never expose stack traces or internal database errors to clients.

---

## 6. Database and JPA Standards

- Use MySQL 8.
- Use Spring Data JPA and Hibernate.
- Use appropriate primary and foreign keys.
- Use unique constraints where required.
- Use `BigDecimal` for monetary values.
- Use appropriate transaction management.
- Avoid unnecessary database queries.
- Avoid exposing JPA entities directly.
- Use pagination for large result sets.
- Use database locking where concurrency protection is required.
- Do not store passwords or payment credentials in plain text.

### Transaction Requirements

Use `@Transactional` for operations requiring atomicity, including:

- Booking creation and inventory reservation.
- Seat reservation.
- Payment confirmation and booking updates.
- QR check-in.
- Refund state updates.

External payment gateway calls must be handled carefully because database transactions cannot roll back an external payment operation.

---

## 7. Spring Security Standards

- Use BCrypt for password hashing.
- Use JWT for authentication.
- Enforce role-based authorization.
- Validate JWT signatures and expiration.
- Protect organizer and admin endpoints.
- Do not trust frontend role information.
- Secure refresh tokens.
- Never log tokens, passwords or payment secrets.
- Use environment variables for secrets.

---

## 8. React Frontend Standards

### 8.1 Naming Conventions

| Element | Convention | Example |
|---|---|---|
| Component | PascalCase | EventCard.jsx |
| Page | PascalCase | LoginPage.jsx |
| Hook | camelCase with use | useAuth.js |
| Function | camelCase | handleLogin() |
| Variable | camelCase | eventList |
| Constant | UPPER_SNAKE_CASE | API_BASE_URL |

### 8.2 Component Standards

- Use functional components.
- Use React Hooks appropriately.
- Keep components focused and reusable.
- Avoid unnecessarily large components.
- Use props for component communication.
- Avoid unnecessary state duplication.
- Handle loading, empty and error states.
- Use controlled forms where appropriate.

### 8.3 Frontend Folder Structure

```text
src/
├── components/
├── pages/
├── layouts/
├── services/
├── hooks/
├── context/
├── routes/
├── utils/
├── assets/
├── App.jsx
└── main.jsx
```

### 8.4 API Integration

- Use Axios for backend communication.
- Keep API calls in service files.
- Configure a reusable Axios instance.
- Handle authentication and token refresh centrally.
- Handle API errors consistently.
- Never connect React directly to MySQL.
- Never expose backend secrets in frontend code.

---

## 9. API Development Standards

- Follow REST conventions.
- Use `/api/v1` as the API version prefix.
- Use JSON for request and response bodies.
- Use DTOs.
- Validate all incoming data.
- Use meaningful HTTP status codes.
- Document APIs using Swagger/OpenAPI.
- Enforce ownership and role permissions.
- Use pagination for collection endpoints.
- Make webhook processing idempotent.

---

## 10. Testing Standards

### Backend

- JUnit 5 for unit testing.
- Mockito for mocking dependencies.
- Spring Boot Test for integration testing.
- Test service business logic.
- Test controller validation and responses.
- Test repository operations.
- Test authorization and security.
- Test concurrency-sensitive booking workflows.

### Frontend

- Test important component behavior.
- Test form validation.
- Test navigation and protected routes.
- Test API success and failure states.
- Test booking and payment user journeys.

Tests must not depend on real payment transactions.

---

## 11. Git and GitHub Standards

### Branches

- `main` – stable production-ready code.
- `develop` – ongoing integration.
- `feature/*` – individual feature development.

### Commit Message Format

Use meaningful commit messages.

Examples:

```text
feat: implement customer registration
fix: resolve duplicate seat reservation
test: add booking service tests
docs: update API contract
refactor: improve event service structure
```

### Git Rules

- Commit completed logical tasks.
- Avoid committing secrets.
- Avoid committing generated build files.
- Push changes regularly.
- Review changes before merging into develop or main.

---

## 12. Security Standards

- Never store plaintext passwords.
- Never expose JWT secrets.
- Never store card numbers, CVV or UPI PIN.
- Validate user ownership on the backend.
- Prevent unauthorized access.
- Validate uploaded files.
- Use HTTPS in production.
- Store secrets in environment variables or secure secret management.
- Do not log sensitive customer or payment information.

---

## 13. AI-Assisted Development Standards

Codex must:

1. Read relevant documentation before implementation.
2. Follow the approved architecture and coding standards.
3. Implement only the assigned task.
4. Avoid changing unrelated files.
5. Explain important implementation decisions.
6. Include appropriate validation and tests.
7. Identify assumptions and unresolved issues.
8. Never invent successful test results.
9. Report commands executed and their actual outcomes.
10. Stop after completing the assigned task.

The developer must review, understand, run and verify generated code before accepting it.

---

## 14. Definition of Done

Code is accepted only when:

- It follows project architecture.
- Naming and formatting are consistent.
- Validation and security rules are implemented.
- Tests pass.
- No unrelated functionality is broken.
- Documentation is updated.
- Changes are reviewed.
- Git changes are committed and pushed.

**End of Coding Standards – Version 1.0**