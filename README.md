# 📋 Task Manager ✨
*A Simple Task Management RESTful API*

Welcome to **Task Manager**, a Java Spring Boot application that powers a task management system with a PostgreSQL database running in Docker Compose. Create, manage, and track tasks and users with a clean REST API, complete with validation and error handling. 🚀

---

## 🚀 Overview
TaskMaster is a RESTful API for managing tasks and user information, built with Spring Boot and backed by a PostgreSQL database. It supports CRUD operations, stores task timestamps in UTC, and associates tasks with users, including their timezone. 🕒

---

## ✨ Features
- **📋 Task Management**: Create, read, update, and delete tasks with fields like title, description, status, and assigned user.
- **👤 User Management**: Add, update, and delete users with first name, last name, timezone, and active status.
- **✅ Validation**: Ensures mandatory fields (task title, assigned user) and valid status values ("Pending", "In Progress", "Completed").
- **🚫 Error Handling**: Returns clear HTTP status codes (e.g., 404 for not found, 400 for validation errors).
- **🐳 Dockerized Database**: PostgreSQL runs in a Docker Compose container for easy setup.
- **🧪 Unit Tests**: Covers all CRUD operations with JaCoCo for test coverage reports.

---

## 🧰 Tech Stack
### Backend
- **Spring Boot (Java)**: For RESTful API development. ☕
- **Spring Data JPA**: For database interactions with PostgreSQL.
- **PostgreSQL**: Relational database for storing tasks and users. 🗄️
### Tools
- **Docker Compose**: Manages the PostgreSQL database container. 🐳
- **Maven**: Dependency management and build tool. 🛠️
- **JUnit**: For unit testing CRUD operations.

---

## 📂 Project Structure
```
task-master/
├── src/
│   ├── main/java/com/example/taskmaster/
│   │   ├── controller/    # REST controllers for tasks and users
│   │   ├── entity/       # Task and User entities
│   │   ├── repository/   # JPA repositories
│   │   ├── service/      # Business logic
│   │   ├── exception/    # Custom exceptions
│   ├── resources/
│   │   ├── application.properties  # Database and server config
│   ├── test/java/        # Unit tests
├── docker-compose.yml    # Docker Compose for PostgreSQL
├── pom.xml              # Maven dependencies
├── README.md            # Project documentation
```

---

## 🛠️ Prerequisites
- **Java**: OpenJDK 11 or later (`java -version` to verify). ☕
- **Maven**: Included with the project (`mvn -v` to verify). 🛠️
- **Docker & Docker Compose**: For the PostgreSQL database (`docker-compose --version`). 🐳
- **Postman**: For testing API endpoints. 📬
- **Git**: For cloning the repository. 🌐

---

## 🚀 Project Setup
### 1. Clone the Repository
```bash
git clone <your-repository-url>
cd task-master
```

### 2. Set Up PostgreSQL with Docker Compose 🐳
- Start the database:
  ```bash
  docker-compose up -d
  ```

### 3. Configure Spring Boot ⚙️
- Update `src/main/resources/application.properties`:
  ```properties
  spring.datasource.url=jdbc:postgresql://localhost:5432/taskmanager
  spring.datasource.username=admin
  spring.datasource.password=password
  spring.jpa.hibernate.ddl-auto=update
  server.port=8080
  ```


### 4. Run the Application
- Build the project:
  ```bash
  mvn clean install
  ```
- Start the application:
  ```bash
  mvn spring-boot:run
  ```
- Access at `http://localhost:8080`. 🌐

---

## 🌐 REST API Endpoints
### Tasks 📋
- **POST /api/tasks**: Create a task
  - Request: `{ "title": "Task", "description": "Details", "status": "Pending", "assignedTo": 1 }`
  - Response: Created task details
- **GET /api/tasks**: List all tasks
- **GET /api/tasks/{id}**: Get task by ID
- **PUT /api/tasks/{id}**: Update task
  - Request: `{ "title": "Updated Task", "description": "New Details", "status": "In Progress", "assignedTo": 1 }`
- **DELETE /api/tasks/{id}**: Delete task

### Users 👤
- **POST /api/users**: Create a user
  - Request: `{ "firstName": "John", "lastName": "Doe", "timezone": "America/New_York", "isActive": true }`
- **PUT /api/users/{id}**: Update user
- **DELETE /api/users/{id}**: Delete user

---

## 🧪 Testing
- **Unit Tests**: Run with:
  ```bash
  mvn test
  ```
- **Coverage Report**: Generate with:
  ```bash
  mvn jacoco:report
  ```
  View at `target/site/jacoco/index.html`. 📊
- **API Testing**: Use Postman to test endpoints. See video walkthrough: `<Google Drive link or similar>`. 📬
- **Sample Test**:
  - Create a user via POST `/api/users`.
  - Create a task with `assignedTo` set to the user’s ID.
  - Verify task retrieval includes user’s timezone.

---

## 📝 Notes
- **Time Zone**: Task `createdAt` and `updatedAt` are stored in UTC; user timezone is included in responses. 🕒
- **Validation**: Task `title` and `assignedTo` are mandatory; `status` restricted to "Pending", "In Progress", "Completed". ✅
- **Error Handling**: Returns 404 for not found, 400 for invalid inputs. 🚫
- **Docker**: Stop with `docker-compose down` or `docker-compose down -v` to clear data. 🛑

---
**Happy Task Managing!** 📋✨
