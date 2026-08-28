# Task Tracker API Reference

Base URL:

```text
http://localhost:8080
```

For protected APIs, send the JWT returned by register/login:

```http
Authorization: Bearer <token>
```

Task status values:

```text
OPEN, IN_PROGRESS, COMPLETED
```

## Authentication

### Register User

Creates a new user account and returns a JWT.

```http
POST /api/auth/register
Content-Type: application/json
```

Payload:

```json
{
  "email": "user@example.com",
  "password": "password123",
  "name": "User Name"
}
```

### Login

Authenticates a user and returns a JWT.

```http
POST /api/auth/login
Content-Type: application/json
```

Payload:

```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

### View Profile

Returns the authenticated user's profile.

```http
GET /api/auth/me
Authorization: Bearer <token>
```

Payload: none.

### Update Profile

Updates the authenticated user's personal information. Currently supports updating `name`.

```http
PUT /api/auth/me
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "name": "Updated User Name"
}
```

### Logout

Revokes the current JWT for this running application instance.

```http
POST /api/auth/logout
Authorization: Bearer <token>
```

Payload: none.

## Projects / Teams

### Create Project

Creates a project/team. The authenticated user becomes the project owner.

```http
POST /api/projects
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "name": "Backend Team",
  "description": "Project for backend task tracking"
}
```

### Get Project

Returns project details and members. The authenticated user must be a project member.

```http
GET /api/projects/{projectId}
Authorization: Bearer <token>
```

Payload: none.

Example:

```http
GET /api/projects/2cf4c94d-8e4a-4312-9a10-2bc80b7f6410
```

### Invite Member

Adds an existing user to a project by email. Only the project owner can invite members.

```http
POST /api/projects/{projectId}/invite
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "email": "member@example.com"
}
```

### Join Project

Adds the authenticated user as a project member.

```http
POST /api/projects/{projectId}/join
Authorization: Bearer <token>
```

Payload: none.

Note: in the current implementation, any authenticated user who knows a project ID can join that project.

## Tasks

### Create Task

Creates a task in a project. The authenticated user must be a project member. If `assigneeId` is provided, that user must also be a project member.

```http
POST /api/tasks
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "title": "Design task API",
  "description": "Create REST endpoints for task creation and assignment.",
  "dueDate": "2026-09-15",
  "projectId": "2cf4c94d-8e4a-4312-9a10-2bc80b7f6410",
  "assigneeId": "8c17b7b6-19cc-42b6-8d99-251e2c27a8c1"
}
```

`assigneeId` may be `null` or omitted.

### List / Filter / Search Tasks

Returns paginated tasks. With no filters, it returns tasks assigned to the authenticated user.

```http
GET /api/tasks
Authorization: Bearer <token>
```

Query parameters:

```text
projectId   optional UUID
assigneeId  optional UUID
status      optional OPEN | IN_PROGRESS | COMPLETED
q           optional search text for title or description
page        optional page number, default 0
size        optional page size, default 20, max 100
sort        optional createdAt | dueDate, default createdAt
```

Examples:

```http
GET /api/tasks
GET /api/tasks?status=OPEN
GET /api/tasks?projectId=2cf4c94d-8e4a-4312-9a10-2bc80b7f6410&status=IN_PROGRESS
GET /api/tasks?q=api&sort=dueDate&page=0&size=10
```

Payload: none.

### Get Task

Returns one task. The authenticated user must be a member of the task's project.

```http
GET /api/tasks/{taskId}
Authorization: Bearer <token>
```

Payload: none.

### Update Task

Updates task details, status, due date, and assignee. The authenticated user must be a member of the task's project.

```http
PUT /api/tasks/{taskId}
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "title": "Design task API",
  "description": "Update REST endpoints for task creation, filtering, and assignment.",
  "dueDate": "2026-09-20",
  "status": "IN_PROGRESS",
  "assigneeId": "8c17b7b6-19cc-42b6-8d99-251e2c27a8c1"
}
```

`assigneeId` may be `null`.

### Mark Task Completed

Marks a task as completed.

```http
PATCH /api/tasks/{taskId}/complete
Authorization: Bearer <token>
```

Payload: none.

### Delete Task

Deletes a task. Only the task creator or project owner can delete it.

```http
DELETE /api/tasks/{taskId}
Authorization: Bearer <token>
```

Payload: none.

## Comments

### List Task Comments

Returns comments for a task in oldest-first order. The authenticated user must be a member of the task's project.

```http
GET /api/tasks/{taskId}/comments
Authorization: Bearer <token>
```

Payload: none.

### Add Task Comment

Adds a comment to a task.

```http
POST /api/tasks/{taskId}/comments
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "content": "I started working on this task."
}
```

## Attachments

### List Task Attachments

Returns attachments for a task in newest-first order.

```http
GET /api/tasks/{taskId}/attachments
Authorization: Bearer <token>
```

Payload: none.

### Upload Task Attachment

Uploads a file attachment for a task. The multipart field name must be `file`.

```http
POST /api/tasks/{taskId}/attachments
Authorization: Bearer <token>
Content-Type: multipart/form-data
```

Payload:

```text
file=<binary file>
```

cURL example:

```bash
curl -X POST "http://localhost:8080/api/tasks/{taskId}/attachments" \
  -H "Authorization: Bearer <token>" \
  -F "file=@/path/to/file.pdf"
```

### Download Attachment

Downloads an attachment file. The authenticated user must be a member of the attachment task's project.

```http
GET /api/attachments/{attachmentId}/download
Authorization: Bearer <token>
```

Payload: none.

## Notifications

### List Notifications

Returns the latest 50 notifications for the authenticated user.

```http
GET /api/notifications
Authorization: Bearer <token>
```

Payload: none.

### WebSocket Notifications

Receives real-time notification messages over STOMP.

Endpoint:

```text
ws://localhost:8080/ws
```

Subscribe destination:

```text
/topic/notifications/{userId}
```

Payload: none for subscription.

## AI

### Generate Task Description / Summary

Generates task description or summary text from a user prompt. This endpoint requires authentication and only works when AI is enabled in configuration.

```http
POST /api/ai/generate
Authorization: Bearer <token>
Content-Type: application/json
```

Payload:

```json
{
  "input": "Create a task for implementing JWT login and registration."
}
```

If AI is disabled, the response will indicate that AI generation is disabled.
