# authserverlatest

OAuth2 Authorization Server built on Spring Authorization Server. Issues JWTs to clients and exposes
the standard OAuth2 endpoints (`/oauth2/authorize`, `/oauth2/token`, `/oauth2/jwks`, etc.), backed by
users/roles stored in MySQL.

`resourceserverlatest` validates tokens issued by this service via its JWK Set endpoint.

## Tech stack

- Spring Boot 3.4.1 (Java 21)
- Spring Security + Spring Authorization Server
- Spring Data JPA + MySQL
- JWT signing via a local JKS keystore (`src/main/resources/jwtiscool.jks`)

## Key classes

- `AuthorizationServerConfiguration` — Spring Authorization Server setup (registered clients, token settings)
- `DefaultSecurityConfig` — form login / general security config for non-authorization-server endpoints
- `User`, `Role` (entities) + `UserRepo`, `RoleRepo` — JPA-backed user store
- `UserDetailsServiceImpl` — loads users from MySQL for authentication

## Configuration

`src/main/resources/application.properties` expects:

```
spring.datasource.url=jdbc:mysql://localhost:3306/mydb
spring.datasource.username=root
spring.datasource.password=<your-password>
keyFile=jwtiscool.jks
password=jwtiscool
alias=jwtiscool
providerUrl=http://localhost:8080
```

**Do not commit real credentials here** — use environment variables or an untracked local properties
file instead.

## Running

```
./mvnw spring-boot:run
```

Starts on port 8080 (matches `providerUrl`). Requires MySQL running locally with a `mydb` schema.
