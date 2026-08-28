# Task Tracker Backend — Java / Spring Boot

A production-style REST backend for collaborative task tracking. It includes:

- Spring Boot + Java 21 + Maven
- PostgreSQL + Spring Data JPA
- BCrypt password hashing
- JWT authentication
- User profile management
- Projects/teams, membership and owner invitations
- Task CRUD, assignment, completion, filtering, sorting, pagination and search
- Comments
- File attachments stored outside the database
- In-app notifications
- WebSocket/STOMP notification channel
- Optional generative-AI endpoint compatible with a local Ollama-style `/api/generate` endpoint
- Validation and centralized error handling
- Docker Compose for PostgreSQL

## Run

Requirements: Java 21, Maven 3.9+, Docker.

```bash
docker compose up -d
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

Set a real JWT secret in production:

```bash
export JWT_SECRET='a-long-random-secret-at-least-32-characters'
```

Uploads are stored under `./uploads` by default. Override with `UPLOAD_DIR`.

## Authentication

Register/login returns a JWT. Send it on protected requests:

```text
Authorization: Bearer <token>
```

Logout is stateless: the client should delete its token. For stronger immediate revocation, add a token blacklist/refresh-token rotation layer.

## API overview

### Auth
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/auth/me`
- `PUT /api/auth/me`
- `POST /api/auth/logout`

### Projects
- `POST /api/projects`
- `GET /api/projects/{id}`
- `POST /api/projects/{id}/invite`
- `POST /api/projects/{id}/join`

### Tasks
- `POST /api/tasks`
- `GET /api/tasks?projectId=&assigneeId=&status=&q=&page=&size=&sort=`
- `GET /api/tasks/{id}`
- `PUT /api/tasks/{id}`
- `PATCH /api/tasks/{id}/complete`
- `DELETE /api/tasks/{id}`

By default, `GET /api/tasks` with no filters returns tasks assigned to the authenticated user.

### Collaboration
- `GET /api/tasks/{taskId}/comments`
- `POST /api/tasks/{taskId}/comments`
- `GET /api/tasks/{taskId}/attachments`
- `POST /api/tasks/{taskId}/attachments` as multipart field `file`
- `GET /api/attachments/{attachmentId}/download`

### Notifications
- `GET /api/notifications`
- WebSocket/STOMP endpoint: `/ws`
- Subscribe to `/topic/notifications/{userId}` after authentication.

### AI
- `POST /api/ai/generate`
- Disabled by default. Set `AI_ENABLED=true`, `AI_ENDPOINT`, and `AI_MODEL`.

## Example request flow

1. Register two users.
2. User A creates a project.
3. User A invites User B by email.
4. User A creates a task and assigns it to User B.
5. User B lists tasks and receives an assignment notification.
6. User B comments, uploads an attachment, and marks the task complete.

## Production hardening still recommended

- Use Flyway/Liquibase instead of `ddl-auto: update`.
- Store uploads in S3/object storage rather than local disk.
- Add refresh tokens and server-side revocation for immediate logout.
- Add rate limiting, audit logging, malware scanning for uploads, and stricter CORS.
- Add integration tests with Testcontainers PostgreSQL.
- Add OpenAPI/Swagger documentation.
- Use a managed AI provider or secured internal inference service for production AI calls.
