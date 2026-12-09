# HelpDesk API

REST API for managing IT support tickets, built with Java, Spring Boot, and PostgreSQL.

## Stack

- **Java 21+** / **Spring Boot** (Web, Data JPA)
- **PostgreSQL 17** (Docker)
- **Maven** & **Lombok**

## Current Structure

```text
com.ruanoliveira.helpdesk.api
├── domain       # User and Ticket entities, plus Profile, TicketStatus, and TicketPriority enums
├── repository   # Spring Data JPA repositories
└── dto          # Request and response payloads using Java Records