# 🏏 CricketVerse — Microservices Cricket Fan Platform

A production-grade, microservices-based cricket fan engagement platform built with **Java 17**, **Spring Boot 3**, and **Spring Cloud**. CricketVerse brings together live match tracking, team merchandise, fan subscriptions, news, and community engagement in a modern, scalable architecture.

---

## Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Services](#services)
- [Getting Started](#getting-started)
- [API Endpoints](#api-endpoints)
- [Event-Driven Communication](#event-driven-communication)
- [Infrastructure & DevOps](#infrastructure--devops)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [License](#license)

---

## Overview

CricketVerse is a full-featured cricket fan platform designed to demonstrate enterprise-level microservices architecture. It covers real-world patterns including service discovery, centralized configuration, API gateway routing, event-driven communication via Kafka, JWT-based authentication, Redis caching, WebSocket live updates, and containerized deployments.

### Key Features

- **Live Match Scores** — Ball-by-ball updates streamed via WebSocket to connected clients, with Redis-cached scoreboards and fan match predictions.
- **Team Merchandise Store** — Full product catalog with category-based browsing, cart/order management, and inventory tracking.
- **Team & Player Subscriptions** — Tiered subscription model (FREE / PREMIUM / VIP) for teams and players with configurable notification preferences.
- **News & Articles** — Publishing platform for cricket articles with tagging, commenting, and content moderation.
- **Team Updates** — Transfer news, auction results, player signings, coaching changes — all pushed to subscribers in real-time via Kafka.
- **Fan Engagement** — Community polls, fan voting, match predictions, and fantasy cricket points configuration.
- **Notifications** — Kafka-driven, event-based notification system delivering updates across subscriptions, scores, and news.

---

## Architecture

```
                              ┌──────────────────┐
                              │  Config Server    │
                              │   (Port 8888)     │
                              └────────┬─────────┘
                                       │
┌─────────────┐    ┌───────────────────┴────────────────────┐    ┌──────────────┐
│   Client    │───▶│            API Gateway (8080)           │◀──│   Eureka     │
│  (Browser)  │    │  JWT Auth │ Rate Limiting │ Routing     │   │  Registry    │
└─────────────┘    └───┬───┬───┬───┬────┬────┬───┬──────────┘   │  (8761)      │
                       │   │   │   │    │    │   │              └──────────────┘
              ┌────────┘   │   │   │    │    │   └────────┐
              ▼            ▼   ▼   ▼    ▼    ▼            ▼
         ┌────────┐  ┌──────┐ ┌──────┐ ┌───────┐ ┌──────────┐ ┌──────────────┐
         │ User   │  │ Team │ │Player│ │Merch  │ │Live Score│ │    News      │
         │Service │  │Svc   │ │Svc   │ │Svc    │ │Service   │ │   Service    │
         │ :8081  │  │:8082 │ │:8083 │ │:8084  │ │:8085     │ │   :8086     │
         └────────┘  └──────┘ └──────┘ └───────┘ └──────────┘ └──────────────┘
                                                       │
         ┌──────────────┐  ┌───────────────┐           │ WebSocket
         │ Subscription │  │ Notification  │           │
         │   Service    │  │   Service     │           │
         │   :8087      │  │   :8088       │           │
         └──────────────┘  └───────┬───────┘           │
                                   │                   │
                           ┌───────▼───────┐   ┌──────▼──────┐
                           │    Kafka      │   │    Redis    │
                           │  (Event Bus)  │   │   (Cache)   │
                           └───────────────┘   └─────────────┘
```

### Design Patterns Used

- **Service Registry & Discovery** — Eureka-based registration for dynamic service resolution
- **Centralized Configuration** — Spring Cloud Config Server for externalized config management
- **API Gateway** — Single entry point with JWT authentication, rate limiting, and request routing
- **Event-Driven Architecture** — Apache Kafka for asynchronous inter-service communication
- **Circuit Breaker** — Resilience4J fallback configuration for fault tolerance
- **CQRS-lite** — Separation of command and query responsibilities in subscription and score services
- **DTO Pattern** — Clean separation between API contracts and internal domain models via common-lib

---

## Tech Stack

| Layer              | Technology                                          |
|--------------------|-----------------------------------------------------|
| Language           | Java 17                                             |
| Framework          | Spring Boot 3.1.5, Spring Cloud 2022.0.4            |
| Service Discovery  | Netflix Eureka                                      |
| Configuration      | Spring Cloud Config Server                          |
| API Gateway        | Spring Cloud Gateway                                |
| Security           | Spring Security + JWT (JJWT 0.12.3)                 |
| Messaging          | Apache Kafka                                        |
| Caching            | Redis (Spring Data Redis)                           |
| Database           | PostgreSQL (Spring Data JPA / Hibernate)             |
| Real-time          | Spring WebSocket (STOMP over SockJS)                |
| Build              | Maven (multi-module)                                |
| Containerization   | Docker & Docker Compose                             |
| Documentation      | Springdoc OpenAPI (Swagger UI)                       |
| Monitoring         | Spring Boot Actuator                                |
| Logging            | SLF4J + Logback (structured JSON logging)           |
| Testing            | JUnit 5, Mockito                                    |

---

## Services

### Service Registry (`service-registry` — Port 8761)
Netflix Eureka server. All microservices register here on startup for dynamic discovery. Dashboard available at `http://localhost:8761`.

### Config Server (`config-server` — Port 8888)
Centralized configuration management. Serves application properties to all services from a single source. Supports profile-based configuration (`dev`, `prod`).

### API Gateway (`api-gateway` — Port 8080)
Single entry point for all client requests. Handles JWT-based authentication, per-route rate limiting, request routing to downstream services, circuit breaker fallbacks, and aggregated health checks across all registered services.

### Common Library (`common-lib`)
Shared module containing DTOs, Kafka event definitions, topic constants, domain events, and standardized error response formats used across all services.

### User Service (Port 8081)
Handles user registration, authentication (JWT token generation), profile management, and role-based access control. Supports `USER` and `ADMIN` roles.

**Entities:** `User` (with BCrypt-encrypted passwords, roles, profile data)

### Team Service (Port 8082)
Manages cricket teams (national and franchise), team updates (transfers, auctions, coaching changes), and publishes update events to Kafka for subscriber notification.

**Entities:** `Team`, `TeamUpdate`

### Player Service (Port 8083)
Player profiles and career statistics. Tracks batting/bowling averages, matches played, wickets, centuries, and current team assignments.

**Entities:** `Player`, `PlayerStats`

### Merchandise Service (Port 8084)
Full e-commerce module for team merchandise. Product catalog with categories (JERSEY, CAP, BAT, BALL, ACCESSORIES, MEMORABILIA), order management, and inventory tracking.

**Entities:** `Product`, `Order`, `OrderItem`

### Live Score Service (Port 8085)
Real-time match score tracking with WebSocket streaming. Supports ball-by-ball commentary, match state management (SCHEDULED → LIVE → COMPLETED), fan match predictions, and Redis-cached scoreboards.

**Entities:** `Match`, `BallByBall`, `FanPrediction`

### News Service (Port 8086)
Articles and news publishing platform. Supports categorized articles (MATCH_REPORT, TRANSFER_NEWS, OPINION, INTERVIEW, ANALYSIS), commenting system, and content moderation via publish status tracking.

**Entities:** `Article`, `Comment`

### Subscription Service (Port 8087)
Fan subscription management for teams and players. Three tiers (FREE, PREMIUM, VIP) with configurable notification preferences (EMAIL, PUSH, SMS, IN_APP). Handles subscription lifecycle including activation, deactivation, reactivation, and preference updates via PATCH endpoint.

**Entities:** `Subscription`

### Notification Service (Port 8088)
Kafka consumer that listens for domain events (team updates, score changes, news publications) and dispatches notifications to subscribers. Processes events asynchronously for scalable notification delivery.

---

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose
- Git

### Run with Docker Compose

```bash
# Clone the repository
git clone https://github.com/JaspreetRFSingh/cricketverse.git
cd cricketverse

# Build all modules
mvn clean package -DskipTests

# Start all services with infrastructure
docker-compose up --build
```

This starts PostgreSQL, Kafka (with Zookeeper), Redis, and all 10 microservices.

### Run Locally (Individual Services)

```bash
# 1. Start infrastructure
docker-compose up postgres kafka redis zookeeper

# 2. Start services in order
cd service-registry && mvn spring-boot:run
cd config-server && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run

# 3. Start business services (any order)
cd user-service && mvn spring-boot:run
cd team-service && mvn spring-boot:run
cd player-service && mvn spring-boot:run
# ... and so on
```

### Verify Setup

- Eureka Dashboard: `http://localhost:8761`
- Gateway Health: `http://localhost:8080/api/v1/health`
- Swagger UI: Available per-service at `/swagger-ui.html`
- Actuator: `http://localhost:{port}/actuator/health`

---

## API Endpoints

All endpoints are accessible through the API Gateway at `http://localhost:8080`.

### Authentication
| Method | Endpoint               | Description            |
|--------|------------------------|------------------------|
| POST   | `/api/v1/auth/register`| Register new user      |
| POST   | `/api/v1/auth/login`   | Login & get JWT token  |

### Users
| Method | Endpoint                       | Description           |
|--------|--------------------------------|-----------------------|
| GET    | `/api/v1/users/{id}`           | Get user profile      |
| PUT    | `/api/v1/users/{id}`           | Update user profile   |

### Teams
| Method | Endpoint                           | Description              |
|--------|------------------------------------|--------------------------|
| GET    | `/api/v1/teams`                    | List all teams           |
| GET    | `/api/v1/teams/{id}`               | Get team details         |
| POST   | `/api/v1/teams`                    | Create team (Admin)      |
| POST   | `/api/v1/teams/{id}/updates`       | Post team update         |
| GET    | `/api/v1/teams/{id}/updates`       | Get team updates         |

### Players
| Method | Endpoint                              | Description             |
|--------|---------------------------------------|-------------------------|
| GET    | `/api/v1/players`                     | List all players        |
| GET    | `/api/v1/players/{id}`                | Get player details      |
| POST   | `/api/v1/players`                     | Create player (Admin)   |
| GET    | `/api/v1/players/{id}/stats`          | Get player statistics   |
| GET    | `/api/v1/players/team/{teamId}`       | Get players by team     |

### Merchandise
| Method | Endpoint                              | Description             |
|--------|---------------------------------------|-------------------------|
| GET    | `/api/v1/merchandise/products`        | Browse products         |
| GET    | `/api/v1/merchandise/products/{id}`   | Product details         |
| POST   | `/api/v1/merchandise/products`        | Add product (Admin)     |
| POST   | `/api/v1/merchandise/orders`          | Place order             |
| GET    | `/api/v1/merchandise/orders/user/{id}`| User's orders           |
| GET    | `/api/v1/merchandise/products/team/{id}` | Products by team    |

### Live Scores
| Method | Endpoint                              | Description             |
|--------|---------------------------------------|-------------------------|
| GET    | `/api/v1/matches`                     | List matches            |
| GET    | `/api/v1/matches/{id}`                | Match details           |
| GET    | `/api/v1/matches/live`                | Live matches only       |
| POST   | `/api/v1/matches`                     | Create match (Admin)    |
| PUT    | `/api/v1/matches/{id}/score`          | Update score            |
| WS     | `/ws/live-score`                      | WebSocket live feed     |

### News & Articles
| Method | Endpoint                              | Description             |
|--------|---------------------------------------|-------------------------|
| GET    | `/api/v1/news/articles`               | List articles           |
| GET    | `/api/v1/news/articles/{id}`          | Article details         |
| POST   | `/api/v1/news/articles`               | Publish article         |
| GET    | `/api/v1/news/articles/category/{cat}`| Articles by category    |
| POST   | `/api/v1/news/articles/{id}/comments` | Add comment             |

### Subscriptions
| Method | Endpoint                                   | Description                  |
|--------|--------------------------------------------|------------------------------|
| POST   | `/api/v1/subscriptions`                    | Create subscription          |
| GET    | `/api/v1/subscriptions/user/{userId}`      | User's subscriptions         |
| GET    | `/api/v1/subscriptions/team/{teamId}`      | Team subscribers             |
| GET    | `/api/v1/subscriptions/player/{playerId}`  | Player subscribers           |
| DELETE | `/api/v1/subscriptions/{id}`               | Cancel subscription          |
| PATCH  | `/api/v1/subscriptions/{id}/preferences`   | Update notification prefs    |

### Fan Engagement
| Method | Endpoint                           | Description              |
|--------|------------------------------------|--------------------------|
| POST   | `/api/v1/polls`                    | Create poll              |
| POST   | `/api/v1/polls/{id}/vote`          | Cast vote                |
| GET    | `/api/v1/polls/{id}/results`       | Poll results             |

---

## Event-Driven Communication

CricketVerse uses Apache Kafka for asynchronous, event-driven communication between services.

### Kafka Topics

| Topic                           | Producer             | Consumer             | Purpose                                 |
|---------------------------------|----------------------|----------------------|-----------------------------------------|
| `cricketverse.team.updates`     | Team Service         | Notification Service | Team transfer/auction/coaching news     |
| `cricketverse.match.scores`     | Live Score Service   | Notification Service | Score updates for live matches          |
| `cricketverse.news.published`   | News Service         | Notification Service | New article publication alerts          |
| `cricketverse.subscriptions`    | Subscription Service | Notification Service | Subscription lifecycle events           |

### Event Flow Example

```
Team Service publishes "Player X transferred to Team Y"
        │
        ▼
   Kafka Topic: cricketverse.team.updates
        │
        ▼
Notification Service consumes event
        │
        ▼
Queries Subscription Service for Team Y subscribers
        │
        ▼
Dispatches notifications (email/push/SMS/in-app)
```

---

## Infrastructure & DevOps

### Docker Compose Services

The `docker-compose.yml` provisions the full stack:

- **PostgreSQL** — Primary database for all services (separate schemas per service)
- **Apache Kafka + Zookeeper** — Event streaming infrastructure
- **Redis** — Caching layer for live scores and session data
- **All 10 microservices** — Pre-configured with service discovery, config server, and inter-service communication

### Monitoring & Observability

- **Spring Boot Actuator** — Health checks, metrics, and environment info exposed on all services
- **Structured Logging** — JSON-formatted logs via Logback with correlation IDs for distributed tracing
- **Health Aggregation** — Gateway endpoint (`/api/v1/health`) aggregates health status from all registered services
- See `docs/MONITORING.md` for detailed observability guidelines

### Security

- **JWT Authentication** — Stateless token-based auth with configurable expiration
- **BCrypt Password Hashing** — Secure credential storage
- **Role-Based Access Control** — `USER` and `ADMIN` roles with endpoint-level authorization
- **Rate Limiting** — Configurable per-route rate limits at the gateway
- See `docs/SECURITY.md` for security architecture details

---

## Testing

```bash
# Run all tests
mvn test

# Run tests for a specific service
cd user-service && mvn test
cd team-service && mvn test
```

Unit tests cover service layer logic for user registration, team CRUD operations, and subscription management using JUnit 5 and Mockito.

---

## Project Structure

```
cricketverse/
├── pom.xml                          # Parent POM (dependency management)
├── docker-compose.yml               # Full stack orchestration
├── .gitignore
├── .dockerignore
├── LICENSE
├── README.md
├── docs/
│   ├── API_VERSIONING.md
│   ├── MONITORING.md
│   └── SECURITY.md
├── service-registry/                # Eureka Server
├── config-server/                   # Spring Cloud Config
├── api-gateway/                     # Gateway + Auth + Rate Limiting
├── common-lib/                      # Shared DTOs, Events, Constants
├── user-service/                    # Authentication & User Management
├── team-service/                    # Teams & Updates
├── player-service/                  # Players & Statistics
├── merchandise-service/             # Products & Orders
├── live-score-service/              # WebSocket Live Scores
├── news-service/                    # Articles & Comments
├── subscription-service/            # Fan Subscriptions
└── notification-service/            # Kafka-Driven Notifications
```

---

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'feat: add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

Please follow [Conventional Commits](https://www.conventionalcommits.org/) for commit messages.

---

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

**Built with ❤️ for cricket fans everywhere.**
