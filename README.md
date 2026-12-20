# Orders Platform

A backend portfolio project built with **Java 21 and Spring Boot 4**: an orders platform that grows, step by step, from a well-structured REST API into event-driven microservices.

> ðŸš§ Work in progress â€” built in public during an intensive phase from 21 December 2026 to 6 January 2027. Each roadmap item is checked only when the code is committed and tested.

## What it will do

- Manage users, a product catalogue, orders, simulated payments and notifications
- Expose a documented REST API (OpenAPI / Swagger UI)
- Secure endpoints with Spring Security and JWT
- Publish and consume domain events with Apache Kafka
- Run locally with Docker Compose, and later on Kubernetes with Helm

## Tech stack

| Area | Technology |
| --- | --- |
| Language / framework | Java 21, Spring Boot 4, Spring Framework 7 |
| Data | PostgreSQL, Spring Data JPA / Hibernate |
| Security | Spring Security, JWT, OAuth2 / OpenID Connect |
| Microservices | Spring Cloud Config, Eureka, Spring Cloud Gateway, Resilience4j |
| Messaging | Apache Kafka, Spring Cloud Stream |
| Testing | JUnit 5, Mockito, Testcontainers |
| DevOps | Docker, Docker Compose, Kubernetes, Helm, GitHub Actions |
| Observability | Prometheus, Grafana, structured logging |

## Roadmap

- [ ] Project skeleton: Spring Initializr, layered structure, first endpoint
- [ ] Orders REST API: CRUD, DTOs, validation, global error handling
- [ ] Persistence with PostgreSQL and JPA, database migrations
- [ ] Security: authentication and authorization with JWT
- [ ] API documentation with OpenAPI
- [ ] Unit and integration tests (JUnit, Mockito, Testcontainers)
- [ ] Docker Compose for the full local stack
- [ ] Split into microservices: Config Server, Eureka, API Gateway
- [ ] Resilience patterns with Resilience4j (circuit breaker, retries)
- [ ] Event-driven flow with Kafka (e.g. `OrderCreated` â†’ notification)
- [ ] Hexagonal architecture in one service
- [ ] Basic observability: metrics and dashboards
- [ ] Kubernetes deployment with Helm and CI with GitHub Actions

## Architecture

Planned flow of a request through the system (diagram updated as services are added):

```mermaid
flowchart LR
    Client --> Gateway[API Gateway]
    Gateway --> Orders[Orders service]
    Gateway --> Catalogue[Catalogue service]
    Orders --> DB[(PostgreSQL)]
    Orders -- OrderCreated event --> Kafka[(Kafka)]
    Kafka --> Notifications[Notifications service]
```

## Getting started

Requirements: JDK 21, Docker.

```bash
git clone https://github.com/melkiz5/orders-platform.git
cd orders-platform
docker compose up -d   # PostgreSQL and supporting services
./mvnw spring-boot:run
```

Then open the API documentation at `http://localhost:8080/swagger-ui.html`.

## Design decisions

Decisions are documented here as they are made, with the trade-offs considered:

- _To be filled in during development (e.g. why DTOs at the API boundary, how errors are modelled, where transactions live)._

## Author

**Mohamed El Karkri Izquierdo** â€” Computer Engineering graduate (Universidad de JaÃ©n), backend developer focused on Java and Spring Boot.

- LinkedIn: https://www.linkedin.com/in/mohamed-el-karkri-izquierdo-9a43211a4
