
#Ticket Booking Backend API

A Spring Boot REST API for movie ticket booking featuring stateless JWT authentication, roll-based access control, pessimistic row-level locking for concurrent seat reservations, automated expiration of stale bookings, and simulated payment processing with unit tests.

## Tech Stack
* **Language & Framework:** Java, Spring Boot, Spring Web, Spring Security, Spring Data JPA(Hibernate)
* **Database:** PostgreSQL
* **Authentication:** Stateless JWT(`BearerAuth`)
* **Documentation:** OpenAPI /Swagger UI (`springdoc-openapi`)
* **Testing:** JUnit 5, Mockito

## Key Engineering Highlights
* **Concurrent Seat Locking:** Uses PostgreSQL pessimistic row-level locking to prevent double booking when multiple user attempt to reserve the same seat simultaneously.
* **Automated Seat Cleanup (`@Scheduled`):** Periodically scans and expires stale `PENDING` bookings using `findAllByStatusAndBookingTimeBefore`, automatically releasing locked seats back to `AVAILABLE`.
* **Role-Based JWT Security:** Stateless `SecurityConfigurationChain` configuration where public `GET` routes (`\api\movies\**`, `\api\shows\**`, `/api/theatres/**`) and `/api/auth/**` are open, mutating catalog/screen routes require `ROLE_ADMIN` and protected endpoints require a valid JWT.
* **Payment Processing & Guards:**
    * Enforce user ownership (IDOR protection) so users can only pay for or view their own bookings.
    * Blocks duplicate payment(`existsByBookingIdAndPaymentStatus(bookingId, PaymentStatus.SUCCESS)`) and non-`PENDING` bookings.
    * Supports simulated success/decline flows, confirmation via `BookingService.isSimulateSuccess()` and failure reason tracking.
* **Unit Testing:** Isolated service-layer tests in `PaymentServiceTest` (JUnit 5 + Mockito) verifying double-payment guards, expired-booking checks, user-mismatch access denial, and booking confirmation without booting PostgreSQL or the Spring context.

## Architecture
Follows a standard layered Spring Boot architecture:
* `controller` -REST endpoints and request/response handling
* `service` -Business logic, transactional boundaries, and scheduled clean up
* `repository` - Spring Data JPA interfaces and custom queries
* `model` - JPA entities and enums (`User`, `Booking`, `Payment`, `BookingStatus`, `PaymentStatus`, `Role`)
* `dto` -Request/response payloads (`PaymentRequest`, `PaymentResponse`, `BookingResponse`)
* `config` - `SecurityConfig`, `JwtAuthenticationFilter`, and `OpenApiConfig`
* `exception` - Custom exceptions (e,g: `ResourceNotFoundException`, )

## API Exploration (Swagger UI)
1. Start the application locally.
2. Open **`http://localhost:8080/swagger-ui.html`** in your browser.
3. Call `POST /api/auth/login` to obtain a JWT Token
4. Click the **Authorize** button at the top right, paste your raw JWT token (without typing `Bearer`), and execute protected endpoints directly from UI.

## Running locally

### Prerequisites
* Java 27
* PostgreSQL running locally
* Maven

### Steps
1. Configure your PostgreSQL connection (`spring.datasource.url`, username, password) and JWT secret in `src/main/resources/application.properties` (or via environment variables).
2. Build and run the application:
    ```bash
    ./mvnw spring-boot:run