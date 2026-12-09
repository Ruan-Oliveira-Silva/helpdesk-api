# HelpDesk API

A RESTful API for managing IT support tickets, built with **Java** and **Spring Boot** following clean layered architecture principles.

## Tech Stack

- **Language:** Java 21+
- **Framework:** Spring Boot (Spring Web, Spring Data JPA)
- **Database:** PostgreSQL 17 (via Docker)
- **Utilities:** Lombok, Java Records (DTOs)
- **Build Tool:** Maven

## Architecture

The project follows a layered architecture to separate responsibilities and protect domain entities:

```text
com.ruanoliveira.helpdesk.api
├── domain       # JPA entities and business enums (User, Ticket, Profile, TicketStatus, TicketPriority)
├── repository   # Spring Data JPA interfaces
├── dto          # Immutable Java Records for request/response payloads
├── service      # Business rules and validations (in progress)
└── controller   # REST endpoints (planned)