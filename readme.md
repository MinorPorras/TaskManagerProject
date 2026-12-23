# Task Manager API

A RESTful task management API built with Java 21 and Spring Boot.

The project is designed to manage tasks, projects, categories, members and comments within a programming project.

## Project Purpose

Task Manager is a portfolio project developed to apply and consolidate backend development skills with Java and the Spring ecosystem.

It explores practical implementation patterns for REST APIs, relational data modeling, persistence, validation, exception handling and database migrations.

## Tech Stack

| Technology | Purpose |
| --- | --- |
| Java 21 | Backend development |
| Spring Boot | Application framework |
| Spring MVC | REST endpoints |
| Spring Data JPA | Persistence and repositories |
| Hibernate | JPA implementation |
| PostgreSQL | Relational database |
| Flyway | Database migrations |
| Jakarta Validation | Request validation |
| Springdoc OpenAPI | API documentation |
| Swagger UI | Interactive API documentation |
| Docker Compose | Local database environment |
| Maven | Build and dependency management |

## Features

### Implemented

- Category management
- Project management
- Member management
- Logical deletion and restoration
- Search by name
- Entity auditing
- DTO mapping
- Centralized and module-specific exception handling
- OpenAPI documentation for implemented endpoints
- Database schema migrations

### In Progress

- Task management
- Task relationships with projects, categories and members
- Task status management
- Filtering, sorting and pagination

### Planned

- Task comments
- Bulk task status updates
- Advanced filtering across related resources
- Expanded project details with associated tasks and members
- Automated tests for service, repository and controller behavior

## Task Statuses

| Status | Description |
| --- | --- |
| `PENDING` | The task is waiting to be started |
| `IN_PROGRESS` | The task is being worked on |
| `COMPLETED` | The task has been completed |
| `CANCELLED` | The task has been cancelled |

## Architecture

The application follows a layered structure organized by domain module.

```text
src/main/java/com/minor/taskmanagerproject/
├── category/
├── project/
├── member/
├── task/
├── common/
│   ├── exception/
│   └── persistence/
└── config/
```

Each module can contain its own controller, service, repository, entity, DTOs, mapper and exception handlers.

```text
HTTP Request
     |
     v
 Controller
     |
     v
  Service
     |
     v
 Repository
     |
     v
 PostgreSQL
```

## Data Model

The planned relationships follow this structure.

```mermaid
erDiagram
    PROJECT ||--o{ TASK : contains
    CATEGORY o|--o{ TASK : classifies
    MEMBER o|--o{ TASK : assigned_to
    TASK ||--o{ COMMENT : has
```

Each task belongs to one project. A task may have an assigned member and a category. Comments are planned as a separate resource associated with tasks.

## API Overview

| Resource | Base path | Status |
| --- | --- | --- |
| Categories | `/categories` | Implemented |
| Projects | `/projects` | Implemented |
| Members | `/members` | Implemented |
| Tasks | `/tasks` | In progress |
| Comments | `/comments` | Planned |

## Getting Started

### Requirements

- JDK 21
- Docker with Docker Compose

The project includes Maven Wrapper.

### 1. Clone the repository

```bash
git clone https://github.com/MinorPorras/TaskManagerProject.git
cd TaskManagerProject
```

### 2. Start PostgreSQL

```bash
docker compose up -d
```

Ensure that the database connection settings in `application.yaml` match the PostgreSQL configuration in `docker-compose.yaml`.

### 3. Run the application

On Windows

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux or macOS

```bash
./mvnw spring-boot:run
```

Flyway applies pending database migrations during application startup.

### 4. Explore the API

| Resource | URL |
| --- | --- |
| Swagger UI | <http://localhost:8080/swagger-ui.html> |
| OpenAPI JSON | <http://localhost:8080/v3/api-docs> |

Swagger UI provides an interactive interface for exploring and invoking documented endpoints.

### 5. Stop PostgreSQL

```bash
docker compose down
```

## Database Migrations

Database migrations are stored in

```text
src/main/resources/db/migration/
```

Flyway manages the schema history and applies versioned migrations in order.

## Roadmap

- [x] Configure Spring Boot and Maven
- [x] Configure PostgreSQL with Docker Compose
- [x] Establish the initial schema with Flyway
- [x] Implement category management
- [x] Implement project management
- [x] Implement member management
- [x] Configure auditing and exception handling
- [x] Integrate OpenAPI documentation
- [ ] Complete task endpoints and relationships
- [ ] Implement bulk task status updates
- [ ] Implement comment management
- [ ] Add advanced search and filtering
- [ ] Expand automated test coverage

## Project Status

Active development.

The API is evolving as additional modules and persistence scenarios are implemented. The project serves as a practical portfolio of Spring Boot backend development.
