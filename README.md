# Intern & Batch Management System

This is a complete full-stack web application designed for managing Interns and their training Batches. The project consists of a Spring Boot backend and an Angular frontend, following a modern architecture.

## 🚀 Tech Stack

### Backend
- Java 21
- Spring Boot 3.2.x
- Spring Data JPA
- MySQL
- Lombok
- Validation
- Swagger OpenAPI

### Frontend
- Angular 17+ (Standalone Components)
- Angular Material
- Reactive Forms
- RxJS

---

## 📂 Project Architecture

```
intern-batch-management-system/
│
├── backend/                  # Spring Boot application
│   ├── src/main/java/com/example/internmanagement
│   │   ├── config/           # Swagger & CORS Config
│   │   ├── controller/       # REST APIs
│   │   ├── dto/              # Request/Response payloads
│   │   ├── entity/           # JPA Entities (Batch, Intern)
│   │   ├── exception/        # Global Exception Handler
│   │   ├── repository/       # Data Access Layer
│   │   └── service/          # Business Logic
│   └── pom.xml
│
└── frontend/                 # Angular application
    ├── src/app/
    │   ├── components/       # UI Components (Dashboard, Forms, Lists)
    │   ├── models/           # TypeScript Interfaces
    │   ├── services/         # HTTP Services
    │   └── app.component.ts  # Root Component
    └── package.json
```

---

## 🛠️ Installation Steps

### Prerequisites
- JDK 21
- Node.js (v18+)
- Angular CLI (`npm i -g @angular/cli`)
- Maven
- MySQL Server

### 1. Database Setup
1. Create a MySQL database named `intern_management`.
   *(Note: The application is configured to create the database if it doesn't exist, but creating it manually is safer).*
2. Execute the `schema.sql` and `sample_data.sql` scripts located in `backend/src/main/resources/` to seed the database.
3. Update `backend/src/main/resources/application.properties` with your MySQL username and password.

### 2. Run Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
The backend server will start at: `http://localhost:8080`

### 3. Run Frontend
```bash
cd frontend
npm install
ng serve
```
The frontend application will start at: `http://localhost:4200`

---

## 📚 API Documentation

Swagger OpenAPI is enabled for this project. Once the backend is running, you can access the API documentation at:
**[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

### Endpoints

**Interns:**
- `GET /api/interns` - Get all interns
- `GET /api/interns/{id}` - Get intern by ID
- `POST /api/interns` - Add a new intern
- `PUT /api/interns/{id}` - Update intern details
- `DELETE /api/interns/{id}` - Delete intern

**Batches:**
- `GET /api/batches` - Get all batches
- `GET /api/batches/{id}` - Get batch by ID
- `POST /api/batches` - Create a new batch

---

## 📸 Features

- **Auto ID Generation:** Intern IDs are automatically generated based on the ID Card Type (PREMIUM/FREE), joining date, and a sequential number (e.g., `EMP20260514-001`).
- **Batch Duration:** Batch end dates are automatically calculated to be exactly 6 months after the selected start date.
- **Validation:** Strict backend and frontend validation for emails, mobile numbers (10 digits), and mandatory fields.
- **Responsive UI:** Built with Angular Material including Sidenav, Data Tables with sorting/pagination, and responsive grid layouts.

---

*Note: Since this setup was generated in an automated sandbox environment, please ensure you run `npm install` and verify database credentials locally before starting the servers.*
