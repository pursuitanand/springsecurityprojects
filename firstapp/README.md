# firstapp

Minimal Spring Boot + Spring Security starter project — the first step in this repo's progression,
used to explore Spring Security's default behavior over a couple of trivial REST endpoints before
moving on to the OAuth2 setup in `authserverlatest` / `resourceserverlatest`.

## Tech stack

- Spring Boot 3.4.1 (Java 21)
- Spring Security
- Spring Web

## Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/hello` | Returns a plain string, reachable once authenticated |
| GET | `/bye` | Returns a plain string, reachable once authenticated |

Security behavior is defined in `MySecurityConfig` — check that class for the exact rules currently in
effect (this project is a sandbox and its config changes as different Spring Security features are
explored).

## Running

```
./mvnw spring-boot:run
```

The app starts on the default port (8080). Since no datasource is configured, this project runs
standalone with no external dependencies.
