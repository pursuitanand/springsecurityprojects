# Spring Security Projects

A collection of small Spring Security / Spring Cloud microservice demos, built up progressively from a
single secured app to a full OAuth2 Authorization Server + Resource Server setup fronting two business
services, with a React client consuming them.

## Projects

| Project | Description | Port |
|---|---|---|
| [firstapp](firstapp/README.md) | Minimal Spring Security starter app — default security config over a couple of REST endpoints | 8080 |
| [authserverlatest](authserverlatest/README.md) | OAuth2 Authorization Server (Spring Authorization Server) issuing JWTs, backed by MySQL-stored users/roles | 8080 |
| [resourceserverlatest](resourceserverlatest/README.md) | OAuth2 Resource Server validating JWTs issued by `authserverlatest` | 8090 |
| [couponservice](couponservice/README.md) | Coupon REST + Thymeleaf service with method-level (`@PreAuthorize`) role security | 9091 |
| [productservice](productservice/README.md) | Product REST service that calls `couponservice` for discount lookups | 9090 |
| [couponreactclient](couponreactclient/README.md) | React SPA frontend for the coupon/product APIs | 3000 |

## Architecture

```
                     ┌────────────────────┐
                     │  authserverlatest   │  (OAuth2 Authorization Server)
                     │      :8080          │
                     └─────────┬──────────┘
                                │ issues JWTs
                                ▼
   ┌────────────────┐   ┌──────────────────────┐
   │ couponreactclient│  │  resourceserverlatest │  (validates JWTs)
   │     :3000        │─▶│        :8090          │
   └────────────────┘   └───────────┬───────────┘
                                     │
                    ┌────────────────┴────────────────┐
                    ▼                                  ▼
          ┌──────────────────┐             ┌──────────────────┐
          │  couponservice     │◀────────────│  productservice    │
          │     :9091          │  looks up   │     :9090          │
          └──────────────────┘  coupons     └──────────────────┘
```

`firstapp` is a standalone learning sandbox and isn't part of this call chain.

## Prerequisites

- Java 21
- Maven (each service also ships `./mvnw` / `mvnw.cmd`, so a local Maven install isn't strictly required)
- MySQL running locally with a `mydb` schema (used by `authserverlatest`, `couponservice`, `productservice`, `resourceserverlatest`)
- Node.js + npm (for `couponreactclient`)

## Running locally

Start services in this order, since later ones depend on earlier ones being up:

1. MySQL, with a `mydb` schema created
2. `authserverlatest` (issues tokens)
3. `resourceserverlatest` (validates tokens against `authserverlatest`)
4. `couponservice` and `productservice` (business services; `productservice` calls `couponservice`)
5. `couponreactclient` (frontend)

Each Java service can be run with its Maven wrapper, e.g. from inside a project directory:

```
./mvnw spring-boot:run
```

See each project's own README for its specific configuration and endpoints.

## Security note

Several `application.properties` files in this repo currently contain plaintext database credentials.
Before pushing further changes, move these to environment variables or an untracked local properties
file (e.g. `application-local.properties`, excluded via `.gitignore`) rather than committing real
credentials.
