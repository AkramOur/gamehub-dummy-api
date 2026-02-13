# GameHub Dummy API (Spring Boot)

A tiny Spring Boot backend that serves **RAWG-like** endpoints using **in-memory dummy data**.

## Requirements
- Java 17
- Maven

## Run
```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8081/api`

Swagger UI: `http://localhost:8081/swagger`

## Endpoints

### Games
- `GET /api/games`
  - Query params:
    - `page` (1-based)
    - `page_size`
    - `search`
    - `ordering` (e.g. `-rating`, `rating`, `name`, `-released`, etc.)
    - `genres` (comma-separated slugs)
    - `platforms` (comma-separated slugs)
- `GET /api/games/{id}`
- `GET /api/games/{id}/screenshots`
- `GET /api/games/{id}/movies`

### Taxonomies
- `GET /api/genres`
- `GET /api/platforms`
- `GET /api/publishers`
- `GET /api/stores`

## Notes
- JSON keys are snake_case (configured via `spring.jackson.property-naming-strategy=SNAKE_CASE`).
- Data is generated deterministically on startup (same results each run).
