# couponservice

Coupon management service exposing both a REST API and a Thymeleaf-rendered UI, with method-level
security (`@PreAuthorize`) restricting write operations to admin users.

`productservice` calls into this service to look up coupons/discounts.

## Tech stack

- Spring Boot 3.4.1 (Java 21)
- Spring Security + Spring Web + Thymeleaf
- Spring Data JPA + MySQL

## Key classes

- `CouponController` — Thymeleaf-backed web UI
- `CouponRestController` — REST API (`/couponapi`)
- `UserController` — user-facing endpoints (registration/login for the Thymeleaf UI)

## Endpoints

| Method | Path | Access | Description |
|---|---|---|---|
| POST | `/couponapi/coupons` | `ROLE_ADMIN` only (`@PreAuthorize`) | Create a coupon |
| GET | `/couponapi/coupons/{code}` | Authenticated | Fetch a coupon by code |

## Configuration

`src/main/resources/application.properties` expects:

```
spring.application.name=couponservice
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=<your-password>
server.port=9091
```

**Do not commit real credentials here** — use environment variables or an untracked local properties
file instead.

## Running

```
./mvnw spring-boot:run
```

Starts on port 9091. Requires MySQL running locally with a `mydb` schema.
