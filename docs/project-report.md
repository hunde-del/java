# To-Do List Management Web Application - Project Report

## Introduction

TaskFlow is a production-quality To-Do List Management web application built with Java Servlets, JSP, JDBC, MySQL, HTML5, CSS3, JavaScript, and Bootstrap. The objective is to provide authenticated users with a modern productivity dashboard where they can organize tasks, prioritize work, monitor deadlines, and track completion progress.

## System Architecture

The application follows the Model-View-Controller (MVC) pattern:

- **Model Layer:** `User`, `Task`, and `DashboardStats` represent domain data.
- **DAO Layer:** `UserDAO` and `TaskDAO` isolate database operations and use JDBC `PreparedStatement` objects to prevent SQL injection.
- **Controller Layer:** Servlets handle HTTP requests, validate input, coordinate DAO calls, and forward results to JSP views.
- **View Layer:** JSP pages and reusable includes render the Bootstrap-based interface.
- **Security Filter:** `AuthenticationFilter` redirects unauthenticated users to the login page and protects private routes.

## Database Design

### ER Diagram

```mermaid
erDiagram
    users ||--o{ tasks : owns
    users {
        int user_id PK
        varchar username UK
        varchar email UK
        varchar password_hash
        varchar full_name
        timestamp created_at
    }
    tasks {
        int task_id PK
        int user_id FK
        varchar task_title
        text task_description
        enum priority_level
        enum category
        date due_date
        enum completion_status
        timestamp created_at
        timestamp updated_at
    }
```

### Relationship Explanation

One user can own many tasks, while each task belongs to exactly one user. The `tasks.user_id` foreign key references `users.user_id` and uses `ON DELETE CASCADE` so a user's tasks are removed if the user account is deleted.

## Request Processing Flow

1. A user submits a JSP form, such as login, registration, profile, or task form.
2. The mapped servlet controller receives the HTTP request.
3. The controller validates and normalizes input.
4. The controller invokes a DAO method.
5. The DAO uses JDBC and `PreparedStatement` to query or update MySQL.
6. The DAO returns domain objects or operation status to the controller.
7. The controller stores data as request/session attributes.
8. The controller forwards to a JSP view or redirects after successful mutations.
9. The JSP renders the final response using Bootstrap components.

```text
JSP Form → Servlet Controller → DAO Layer → JDBC → MySQL Database → Response → JSP View
```

## Security Summary

- Passwords are hashed with PBKDF2-HMAC-SHA256 and per-password salts.
- SQL injection is mitigated through `PreparedStatement` parameters.
- Authenticated pages are protected by a servlet filter.
- Task edit/delete/status operations verify user ownership through `task_id` and `user_id` constraints.
- JSP output uses JSTL `<c:out>` for user-controlled content to reduce XSS exposure.
- Logout invalidates the active session.

## Screenshots Section

### Login

_Add screenshot of the login page here._

### Dashboard

_Add screenshot of the statistics dashboard, progress panel, and recent activities here._

### Task Management

_Add screenshot of the searchable/filterable task table and task form here._

### Reports

_Add screenshot of progress and priority distribution charts here._
