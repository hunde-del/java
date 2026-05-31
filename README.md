# TaskFlow - To-Do List Management Web Application

A Java Servlet/JSP MVC application for authenticated task management with dashboard statistics, profile management, filtering, sorting, and secure JDBC/MySQL persistence.

## Technology Stack

- Java 11
- Java Servlets 4.0 and JSP/JSTL
- JDBC with MySQL Connector/J
- MySQL 8+
- HTML5, CSS3, JavaScript
- Bootstrap 5 and Bootstrap Icons
- Maven WAR packaging

## Features

- User registration, login, logout, profile update, and secure password change
- PBKDF2 password hashing before database storage
- Session-based authentication filter for private pages
- Dashboard cards for total, pending, completed, high-priority, due-today, and overdue tasks
- Completion progress bar, priority distribution panel, and recent activities
- Task create, list, edit, delete, and one-click status toggle
- Search by title/description, filter by priority/status/due date, and sort by newest/oldest/due date/priority
- Task categories: Personal, Work, Study, Other
- Responsive Bootstrap UI with sticky navigation, sidebar, cards, badges, and confirmation modal

## Getting Started

1. Create and seed the database:

   ```bash
   mysql -u root -p < database/schema.sql
   ```

2. Configure database credentials if they differ from defaults:

   ```bash
   export TODO_DB_URL='jdbc:mysql://localhost:3306/todo_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
   export TODO_DB_USER='root'
   export TODO_DB_PASSWORD='root'
   ```

3. Build the WAR:

   ```bash
   mvn clean package
   ```

4. Deploy `target/todo-management.war` to a Servlet 4 container such as Apache Tomcat 9.

## Demo Accounts

The SQL seed creates two accounts. Both use this password:

```text
Demo@1234
```

- `demo@example.com` / `Demo@1234`
- `student@example.com` / `Demo@1234`

## Documentation

- SQL script: `database/schema.sql`
- Project report: `docs/project-report.md`
