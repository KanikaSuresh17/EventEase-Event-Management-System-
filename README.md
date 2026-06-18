# EventEase -Event Management System

## 📌 Overview
EventEase is a Spring Boot REST API project for managing users, events, and event registrations. It demonstrates CRUD operations, JPA entity relationships, DTOs, validation, exception handling, and PostgreSQL integration.

## 🚀 Technologies Used
- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Jakarta Validation
- Postman

## 📂 Features
- Create User
- Create Event
- Register User for an Event
- View Registrations by Event
- DTO Mapping
- Global Exception Handling
- Input Validation

## 🏗️ Project Structure
- **controller** – REST APIs
- **domain** – JPA Entities
- **dto** – Request & Response DTOs
- **repository** – JPA Repositories
- **service/serviceimpl** – Business Logic
- **mapper** – Entity ↔ DTO Conversion
- **exception** – Custom & Global Exception Handling

## 🗄️ Database
Database: **PostgreSQL**

```sql
CREATE DATABASE eventease;
```

Configure your database credentials in `application.properties`.

## ▶️ Run the Project

```bash
mvn clean install
mvn spring-boot:run
```

## 📬 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/users` | Create User |
| POST | `/event` | Create Event |
| POST | `/registrations` | Register User for Event |
| GET | `/registrations/event/{eventId}` | Get Registrations by Event |

## 📖 Learning Outcomes
- Spring Boot REST APIs
- JPA Entity Mapping
- Repository Pattern
- DTO Pattern
- Validation
- Exception Handling
- PostgreSQL Integration
- Postman API Testing
