# resourceserverlatest

OAuth2 Resource Server that validates JWTs issued by [`authserverlatest`](../authserverlatest/README.md)
against its JWK Set endpoint, and exposes a coupon REST API behind that authentication.

## Tech stack

- Spring Boot 3.4.1 (Java 21)
- Spring Security + `spring-boot-starter-oauth2-resource-server` + `spring-security-oauth2-jose`
- Spring Data JPA + MySQL
- Jackson XML (`jackson-dataformat-xml`)

## Endpoints

| Method | Path | Description |
|---|---|---|
| POST | `/couponapi/coupons` | Create a coupon |
| GET | `/couponapi/coupons/{code}` | Fetch a coupon by code |

All endpoints require a valid JWT issued by `authserverlatest`.

## Configuration

`src/main/resources/application.properties` expects:

```
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=<your-password>
server.port=8090
spring.security.oauth2.resourceserver.jwt.jwk-set-uri=http://localhost:8080/oauth2/jwks
```

**Do not commit real credentials here** — use environment variables or an untracked local properties
file instead.

## Running

Requires `authserverlatest` to already be running on port 8080 (its JWK Set endpoint is queried to
validate incoming tokens), and MySQL running locally with a `mydb` schema.

Unlike the other services in this repo, this project has no `mvnw` wrapper checked in, so it needs a
local Maven install:

```
mvn spring-boot:run
```

Starts on port 8090.
