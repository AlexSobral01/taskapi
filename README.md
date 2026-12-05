# Task API

A task management application built with **Java 17 and Spring Boot**. This project provides a REST API for managing tasks, along with a web interface built using Thymeleaf.

## Preview

<p align="center">
  <img src="demo/src/main/resources/static/preview.png" alt="Task API Preview">
</p>

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Thymeleaf
- H2 Database
- Maven
- Docker
- Docker Compose

## Features

- Create tasks
- Retrieve all tasks
- Update existing tasks
- Partially update tasks
- Delete tasks
- Web interface for task management
- RESTful API architecture
- Docker support for simplified deployment

## Architecture

The application follows a layered architecture:

```text
Controller → Service → Repository → Database
```

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains the application's business logic.
- **Repository:** Handles database operations through Spring Data JPA.

## Running Locally

### Requirements

- Java 17
- Git

Clone the repository:

```bash
git clone https://github.com/AlexSobral01/taskapi.git
```

Navigate to the project directory:

```bash
cd taskapi/demo
```

Run the application on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Or on Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application will be available at:

```text
http://localhost:8080
```

## Running with Docker

You can also run the application using Docker without manually installing Java or Maven.

### Requirements

- Docker
- Docker Compose

Build the image and start the application:

```bash
docker compose up --build
```

To run in the background:

```bash
docker compose up -d
```

To stop the application while keeping the container:

```bash
docker compose stop
```

To start it again:

```bash
docker compose start
```

To view application logs:

```bash
docker compose logs -f
```

To stop and remove the container:

```bash
docker compose down
```

The application will be available at:

```text
http://localhost:8080
```

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/task` | Retrieve all tasks |
| POST | `/api/task` | Create a task |
| PUT | `/api/task/{id}` | Update a task |
| PATCH | `/api/task/{id}` | Partially update a task |
| DELETE | `/api/task/{id}` | Delete a task |

## Database

This project uses the H2 in-memory database with Spring Data JPA.

Since the database is in-memory, its data is not preserved when the application is restarted.

---

**Developed as a learning project to explore Java, Spring Boot, REST APIs, database integration, Thymeleaf, and Docker.**