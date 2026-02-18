# Authentication & Authorization Study Project

This project is a Java application using **Spring Boot 3.4.2** developed for studying **Authentication and Authorization** with **Spring Security**. The architecture follows **Clean Architecture** and **Hexagonal Architecture (Ports and Adapters)** principles, ensuring decoupling between business logic and external technologies.

## 🚀 Technologies

- **Java 21**
- **Spring Boot 3.4.2**
- **Spring Security** (Basic Authentication and Access Control)
- **Gradle (Kotlin DSL)**
- **Jackson** (JSON Processing)
- **JUnit 5** (Testing)

## 🏗️ Architecture

The project is structured as follows:

- **`adapter`**: Incoming (Web/REST) and outgoing (In-memory persistence and Security) adapters.
- **`app`**: Application layer containing Use Cases (Interactors) and Port definitions (Interfaces).
- **`domain`**: Core business rules, domain models, and domain services.
- **`config`**: Spring configurations (Security and Dependency Injection).

## 🔐 Security and Authentication

The application uses **Basic Authentication** (Stateless). There are two pre-configured in-memory users for testing:

| User | Password | Role | Permissions |
| :--- | :--- | :--- | :--- |
| `andre` | `123` | `USER` | List courses (without seeing calculated value) |
| `joao` | `123` | `ADMIN` | List courses (with calculated value) and Create courses |

### Access Policies

- Only users with the `ADMIN` role can view the `value` field in the course list response.
- Only users with the `ADMIN` role can create new courses.

## 🛣️ Endpoints

### 📚 Courses

#### 1. List Courses
- **URL:** `GET /course`
- **Authentication:** Required (`USER` or `ADMIN`)
- **Description:** Returns the list of courses. If logged in as `ADMIN`, the `value` field will be populated based on a domain calculation (number of characters in the name).

#### 2. Create Course
- **URL:** `POST /course`
- **Authentication:** Required (`ADMIN`)
- **Request Body:**
```json
{
  "id": "2",
  "name": "Advanced Spring Security"
}
```

## 🛠️ How to Run

### Prerequisites
- Java 21+ installed.

### Running the application
```bash
./gradlew bootRun
```

The API will be available at `http://localhost:8080`.

### Running tests
```bash
./gradlew test
```

## 🧪 Call Examples (cURL)

**List as ADMIN (sees values):**
```bash
curl -u joao:123 http://localhost:8080/course
```

**List as USER (cannot see values):**
```bash
curl -u andre:123 http://localhost:8080/course
```

**Create course as ADMIN:**
```bash
curl -X POST -u joao:123 -H "Content-Type: application/json" -d '{"id":"2", "name":"New Course"}' http://localhost:8080/course
```
