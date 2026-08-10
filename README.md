# Employee Management API

A production-oriented **RESTful Employee Management API** built with **Java and Spring Boot**, demonstrating modern backend engineering practices including layered architecture, Spring Data JPA, centralized exception handling, RESTful API design, and database persistence.

> 🚧 This project is actively evolving from a foundational Spring Boot service into a production-ready backend application.

---

## 🛠️ Tech Stack

| Technology          | Purpose                       |
| ------------------- | ----------------------------- |
| **Java**            | Application development       |
| **Spring Boot**     | Backend framework             |
| **Spring Web**      | REST API development          |
| **Spring Data JPA** | Data access layer             |
| **Hibernate**       | ORM                           |
| **H2 Database**     | Local development database    |
| **Maven**           | Build & dependency management |
| **JUnit**           | Testing                       |

---

## 🏗️ Architecture

The application follows a layered architecture that separates API handling, business logic, and data access.

```text
                    ┌──────────────┐
                    │    Client    │
                    └──────┬───────┘
                           │
                           ▼
                ┌─────────────────────┐
                │ Employee Controller │
                │     REST Layer      │
                └──────────┬──────────┘
                           │
                           ▼
                ┌─────────────────────┐
                │   Employee Service  │
                │   Business Logic    │
                └──────────┬──────────┘
                           │
                           ▼
                ┌─────────────────────┐
                │ Employee Repository │
                │     Data Access     │
                └──────────┬──────────┘
                           │
                           ▼
                ┌─────────────────────┐
                │    H2 Database      │
                └─────────────────────┘
```

### Exception Handling

Exceptions are handled centrally using a global exception handler.

```text
Request
   │
   ▼
Controller
   │
   ▼
Service
   │
   ├── Employee Found
   │       │
   │       ▼
   │    Response
   │
   └── Employee Not Found
           │
           ▼
   EmployeeNotFoundException
           │
           ▼
   GlobalExceptionHandler
           │
           ▼
      ErrorResponse
```

This keeps error handling consistent across the API instead of duplicating exception logic in individual controllers.

---

## ✨ Current Features

* Create employees
* Retrieve all employees
* Retrieve an employee by ID
* Update employee information
* Delete employees
* Spring Data JPA persistence
* H2 in-memory database
* Layered architecture
* Custom `EmployeeNotFoundException`
* Centralized exception handling
* Structured error responses
* RESTful HTTP status codes
* Maven-based project configuration

---

## 🔌 REST API

| Method   | Endpoint          | Description             |
| -------- | ----------------- | ----------------------- |
| `GET`    | `/employees`      | Retrieve all employees  |
| `GET`    | `/employees/{id}` | Retrieve employee by ID |
| `POST`   | `/employees`      | Create a new employee   |
| `PUT`    | `/employees/{id}` | Update an employee      |
| `DELETE` | `/employees/{id}` | Delete an employee      |

### Create Employee

**Request**

```http
POST /employees
Content-Type: application/json
```

```json
{
  "name": "John Smith",
  "department": "Engineering",
  "salary": 95000
}
```

**Response**

```json
{
  "id": 1,
  "name": "John Smith",
  "department": "Engineering",
  "salary": 95000
}
```

---

## 🗄️ Database

The application currently uses an **H2 in-memory database** for local development.

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:employee-db
    driver-class-name: org.h2.Driver
    username: sa
    password:

  jpa:
    hibernate:
      ddl-auto: create
    show-sql: true
```

This allows the application to run without requiring an external database.

A future version will introduce **PostgreSQL** for production-style persistence.

---

## 📁 Project Structure

```text
employee-api/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com.example.employee_api/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── EmployeeController.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   └── Employee.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── EmployeeRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── EmployeeService.java
│   │   │       │
│   │   │       └── exception/
│   │   │           ├── EmployeeNotFoundException.java
│   │   │           ├── ErrorResponse.java
│   │   │           └── GlobalExceptionHandler.java
│   │   │
│   │   └── resources/
│   │       └── application.yaml
│   │
│   └── test/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## ▶️ Running Locally

### Prerequisites

* Java 17+
* Maven 3.9+ (optional — Maven Wrapper is included)

### Clone

```bash
git clone <repository-url>
cd employee-api
```

### Run

**Linux / macOS**

```bash
./mvnw spring-boot:run
```

**Windows**

```cmd
mvnw.cmd spring-boot:run
```

The application starts on:

```text
http://localhost:8083
```

---

## 🧪 Testing

Run the test suite using Maven:

**Linux / macOS**

```bash
./mvnw test
```

**Windows**

```cmd
mvnw.cmd test
```

The project currently contains the Spring Boot test foundation. Additional unit and integration tests will be added as the application evolves.

---

## 🚀 Roadmap

The goal is to evolve this project from a basic CRUD service into a production-oriented backend system.

### API & Application

* [ ] DTO layer
* [ ] Bean validation
* [ ] Pagination and sorting
* [ ] Advanced employee search
* [ ] Filtering and querying
* [ ] API versioning

### Testing

* [ ] Mockito unit tests
* [ ] Service-layer testing
* [ ] Controller tests
* [ ] Integration tests
* [ ] Testcontainers

### API Documentation

* [ ] Swagger / OpenAPI
* [ ] API examples
* [ ] Error response documentation

### Database & Performance

* [ ] PostgreSQL
* [ ] Database migrations
* [ ] Index optimization
* [ ] Query optimization
* [ ] Transaction management

### Production Engineering

* [ ] Docker
* [ ] GitHub Actions CI/CD
* [ ] Spring Boot Actuator
* [ ] Structured logging
* [ ] Externalized configuration
* [ ] Health checks
* [ ] AWS deployment

### Architecture

* [ ] Security / authentication
* [ ] Role-based authorization
* [ ] Caching
* [ ] Observability
* [ ] Production deployment architecture

---

## 🎯 Engineering Focus

This project is being developed as a practical backend engineering exercise with an emphasis on:

* **Clean architecture**
* **REST API design**
* **Database interaction**
* **Exception handling**
* **Automated testing**
* **Performance**
* **Cloud deployment**
* **Production readiness**
* **Scalable backend architecture**

The objective is not simply to implement CRUD operations, but to progressively evolve the application using patterns and practices used in real-world backend systems.

---

## 👨‍💻 Author

**Ronish Panjwani**

Senior Java / Full Stack Software Engineer
