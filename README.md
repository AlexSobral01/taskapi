# Task API

A task management application built with **Java and Spring Boot**, featuring a REST API and a web interface powered by Thymeleaf.

The project was developed to practice backend development, RESTful APIs, database integration, and the interaction between a Spring Boot backend and a web frontend.

## Technologies

- **Java**
- **Spring Boot**
- **Spring Data JPA**
- **H2 Database**
- **Thymeleaf**
- **HTML, CSS and JavaScript**
- **Maven**

## Features

- Create tasks.
- List all tasks.
- Update task information.
- Partially update tasks using PATCH.
- Delete tasks.
- Manage tasks through a web interface.
- Store task data using H2 and Spring Data JPA.

## Project Structure

```text
src/
├── main/
│   ├── java/com/taskapi/demo/
│   │   ├── controller/
│   │   │   ├── TaskController.java
│   │   │   └── PageController.java
│   │   ├── model/
│   │   │   └── Task.java
│   │   ├── repository/
│   │   │   └── TaskRepository.java
│   │   ├── service/
│   │   │   └── TaskService.java
│   │   └── DemoApplication.java
│   └── resources/
│       ├── static/
│       │   └── index.css
│       ├── templates/
│       │   └── index.html
│       └── application.properties
└── pom.xml
```

## Architecture

The application follows a layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
H2 Database
```

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains the application's business logic.
- **Repository:** Handles database operations through Spring Data JPA.
- **Model:** Represents the task entity.

<p align="center">
  <img src="demo/src/main/resources/static/preview.png" alt="Task API Preview">
</p>

## Running Locally

### Requirements

- Java 21 or compatible configured version.
- Git.

### Clone the repository

```bash
git clone https://github.com/AlexSobral01/taskapi.git
cd taskapi
```

### Run the application

On Windows:

```bash
.\mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The application will be available at:

```text
http://localhost:8080
```

## REST API

Base URL:

```text
http://localhost:8080/api/task
```

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/task` | Retrieve all tasks |
| POST | `/api/task` | Create a task |
| PATCH | `/api/task/{id}` | Partially update a task |

### Task Model

```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "completed": false
}
```

## Web Interface

The application also provides a web interface where users can create, edit, and delete tasks.

Access it through:

```text
http://localhost:8080
```

## Database

The project uses an H2 in-memory database with Spring Data JPA.

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

## License

This project was created for educational purposes and personal development.
