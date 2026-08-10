\# Employee Management API



A RESTful Employee Management API built with \*\*Java and Spring Boot\*\*, demonstrating clean backend development practices including layered architecture, REST endpoints, Spring Data JPA, H2 database integration, validation, and centralized exception handling.



\## 🚀 Tech Stack



\* \*\*Java 17+\*\*

\* \*\*Spring Boot\*\*

\* \*\*Spring Data JPA\*\*

\* \*\*Hibernate\*\*

\* \*\*H2 Database\*\*

\* \*\*Maven\*\*

\* \*\*REST API\*\*

\* \*\*JUnit\*\*

\* \*\*Eclipse / IntelliJ IDEA\*\*



\## 🏗️ Architecture



The application follows a layered Spring Boot architecture:



```text

&#x20;                   Client

&#x20;                     │

&#x20;                     ▼

&#x20;            ┌─────────────────┐

&#x20;            │ EmployeeController│

&#x20;            └────────┬────────┘

&#x20;                     │

&#x20;                     ▼

&#x20;            ┌─────────────────┐

&#x20;            │ EmployeeService │

&#x20;            └────────┬────────┘

&#x20;                     │

&#x20;                     ▼

&#x20;            ┌─────────────────┐

&#x20;            │ EmployeeRepository│

&#x20;            └────────┬────────┘

&#x20;                     │

&#x20;                     ▼

&#x20;            ┌─────────────────┐

&#x20;            │ H2 Database     │

&#x20;            └─────────────────┘

```



\### Exception Handling



The API uses centralized exception handling:



```text

Controller

&#x20;   │

&#x20;   ▼

Service

&#x20;   │

&#x20;   ├── Employee Found → Response

&#x20;   │

&#x20;   └── Employee Not Found

&#x20;             │

&#x20;             ▼

&#x20;   GlobalExceptionHandler

&#x20;             │

&#x20;             ▼

&#x20;       ErrorResponse

```



\## ✨ Features



\* Create an employee

\* Retrieve all employees

\* Retrieve employee by ID

\* Update employee information

\* Delete an employee

\* Employee persistence using Spring Data JPA

\* H2 in-memory database

\* Centralized exception handling

\* Custom `EmployeeNotFoundException`

\* RESTful HTTP status codes

\* Unit test foundation



\## 📁 Project Structure



```text

employee-api

│

├── src

│   ├── main

│   │   ├── java

│   │   │   └── com.example.employee\_api

│   │   │       ├── controller

│   │   │       │   └── EmployeeController.java

│   │   │       │

│   │   │       ├── model

│   │   │       │   └── Employee.java

│   │   │       │

│   │   │       ├── repository

│   │   │       │   └── EmployeeRepository.java

│   │   │       │

│   │   │       ├── service

│   │   │       │   └── EmployeeService.java

│   │   │       │

│   │   │       └── exception

│   │   │           ├── EmployeeNotFoundException.java

│   │   │           ├── ErrorResponse.java

│   │   │           └── GlobalExceptionHandler.java

│   │   │

│   │   └── resources

│   │       └── application.yaml

│   │

│   └── test

│       └── java

│

├── pom.xml

└── README.md

```



\## 🔌 API Endpoints



| Method   | Endpoint          | Description             |

| -------- | ----------------- | ----------------------- |

| `GET`    | `/employees`      | Retrieve all employees  |

| `GET`    | `/employees/{id}` | Retrieve employee by ID |

| `POST`   | `/employees`      | Create a new employee   |

| `PUT`    | `/employees/{id}` | Update an employee      |

| `DELETE` | `/employees/{id}` | Delete an employee      |



\## 🧪 Example Request



\### Create Employee



```http

POST /employees

Content-Type: application/json

```



```json

{

&#x20; "name": "John Smith",

&#x20; "department": "Engineering",

&#x20; "salary": 95000

}

```



\### Example Response



```json

{

&#x20; "id": 1,

&#x20; "name": "John Smith",

&#x20; "department": "Engineering",

&#x20; "salary": 95000

}

```



\## 🗄️ Database



The application currently uses an \*\*H2 in-memory database\*\* for local development and testing.



Example configuration:



```yaml

spring:

&#x20; datasource:

&#x20;   url: jdbc:h2:mem:employee-db

&#x20;   driver-class-name: org.h2.Driver

&#x20;   username: sa

&#x20;   password:



&#x20; jpa:

&#x20;   hibernate:

&#x20;     ddl-auto: create

&#x20;   show-sql: true

```



\## ▶️ Running the Application



Clone the repository:



```bash

git clone <repository-url>

cd employee-api

```



Run using Maven:



```bash

./mvnw spring-boot:run

```



On Windows:



```cmd

mvnw.cmd spring-boot:run

```



The application runs on:



```text

http://localhost:8083

```



\## 🧪 Running Tests



Run:



```bash

./mvnw test

```



Windows:



```cmd

mvnw.cmd test

```



\## 🔮 Planned Improvements



This project is intentionally being evolved toward a production-style backend service.



Planned enhancements include:



\* \[ ] Swagger / OpenAPI documentation

\* \[ ] Mockito unit testing

\* \[ ] Integration testing

\* \[ ] Bean validation

\* \[ ] DTO layer

\* \[ ] Pagination and sorting

\* \[ ] Advanced employee search

\* \[ ] PostgreSQL support

\* \[ ] Docker containerization

\* \[ ] GitHub Actions CI/CD

\* \[ ] Spring Boot Actuator

\* \[ ] Structured logging

\* \[ ] AWS deployment

\* \[ ] Production-ready configuration



\## 🎯 Purpose



This project is part of my backend engineering practice focused on building \*\*production-oriented Java/Spring Boot services\*\*, with an emphasis on REST APIs, database design, testing, cloud deployment, and scalable backend architecture.



\## 👨‍💻 Author



\*\*Ronish Panjwani\*\*



Senior Java / Full Stack Software Engineer



