# HelpDesk

![CI](https://github.com/angel1715/helpdesk/actions/workflows/ci.yml/badge.svg)

Full stack support ticket system with role-based access.

![Login](docs/login.png)
![Tickets](docs/tickets.png)

## Features
- JWT authentication and BCrypt password hashing
- Roles: users see their own tickets; agents and admins see all of them
- Ticket status workflow with validated transitions
- Paginated REST API with consistent error responses
- Database migrations with Flyway
- Unit tests and CI with GitHub Actions

## Tech stack
Java 25 · Spring Boot 4 · Spring Security · JPA · PostgreSQL 18 · Angular 22 · Docker · Nginx

## Run it
Requires Docker.

```bash
git clone https://github.com/angel1715/helpdesk.git
cd helpdesk
docker compose up -d --build
```

Open http://localhost:8081

Register a user (bash):

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"demo@test.com","password":"Demo12345"}'
```

To make that user an agent (then log in again):

```bash
docker compose exec db psql -U helpdesk -d helpdesk \
  -c "UPDATE users SET role='AGENT' WHERE email='demo@test.com'"
```

## API
| Method | Endpoint | Access |
|---|---|---|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET, POST | /api/tickets | Authenticated |
| GET | /api/tickets/{id} | Owner or staff |
| PATCH | /api/tickets/{id}/status | Agent, admin |

## Roadmap
- Registration screen
- Integration and frontend tests
- Ticket comments and assignment

> The credentials in this repository are for local development only.