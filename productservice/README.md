# productservice

Product catalog REST service. When looking up a product's effective price, it calls out to
[`couponservice`](../couponservice/README.md) to resolve any applicable discount.

## Tech stack

- Spring Boot 3.4.1 (Java 21)
- Spring Web
- Spring Data JPA + MySQL

## Endpoints

| Method | Path | Description |
|---|---|---|
| POST | `/productapi/products` | Create a product |

## Configuration

`src/main/resources/application.properties` expects:

```
spring.application.name=productservice
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=<your-password>
server.port=9090
couponService.url=http://localhost:9091/couponapi/coupons/
```

**Do not commit real credentials here** — use environment variables or an untracked local properties
file instead.

## Running

Requires `couponservice` to already be running on port 9091, and MySQL running locally with a `mydb`
schema.

```
./mvnw spring-boot:run
```

Starts on port 9090.
