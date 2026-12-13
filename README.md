# Applyd: Backend API

Rest API for **Applyd**, a job applications tracker. Built with Spring Boot, Spring Security and MySQL.

[![BACKEND CI](https://github.com/Idanm003/JobTracker-BE/actions/workflows/ci.yml/badge.svg)](https://github.com/Idanm003/JobTracker-BE/actions/workflows/ci.yml)

Frontend: [JobTracker-FE](https://github.com/Idanm003/JobTracker-FE)

## Tech stack

- Java 21, Spring Boot 4 (Web MVC, Security, Data JPA, Validation, Actuator)
- MySQL 8.4 with Flyway migrations
- Gradlew (wrapper included, nothing to install)
- JUnit 5, MockMvc, Testcontainers

## Run locally

Prerequisites: JDK 21 and Docker Desktop.

```bash
docker compose up -d
./gradlew bootRun
```

Check it: http://localhost:8080/api/health

## Run tests

```bash
./gradlew test
```
Docker must be running: Testcontainers starts its own MySQL for the tests.

## Configurations

| Variable                  | Default                              | Purpose              |
|---------------------------|--------------------------------------|----------------------|
| `DB_URL`                  | `jdbc:mysql://localhost:3306/applyd` | Database URL         |
| `DB_USER` / `DB_PASSWORD` | `applyd` / `applyd`                  | Database credentials |
| `PORT`                    | `8080`                               | HTTP port            |

## Roadmap

- [x] M1: Project setup, health check, security baseline, CI
- [ ] M2: Authentication (register, login, JWT)
- [ ] M3: Job applications + status history
- [ ] M4: Kanban board + archive
- [ ] M5: Interviews + follow-up flag
- [ ] M6: Dashboard statistics
- [ ] M7: Account settings + demo accounts
- [ ] M8: Polish + deployment