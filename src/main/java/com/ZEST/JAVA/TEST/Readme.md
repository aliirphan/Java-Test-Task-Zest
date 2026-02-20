

A Spring Boot REST API for managing products with full CRUD functionality.

---

## 🚀 Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- H2 (for testing)
- Swagger / OpenAPI
- JUnit 5 & Mockito
- Docker & Docker Compose

---

## 📂 Project Structure

com.zest.java.test

├── controller
├── service
├── repository
├── entity
├── dto
├── config
│ ├── swagger
│ └── security
└── integration


---

## 📌 Features

- Create Product
- Get Product by ID
- Get All Products
- Update Product
- Delete Product
- Swagger API Documentation
- Unit & Integration Testing
- Dockerized Setup

---

### 1️⃣ Clone the project


git clone <your-repo-url>
cd product-app


### 2️⃣ Configure MySQL

Update `application.yml`:


spring:
datasource:
url: jdbc:mysql://localhost:3306/product
username: root
password: Irphan@1234


### 3️⃣ Run Application


mvn spring-boot:run


Application runs at:


http://localhost:8080


---

## 📖 Swagger API Documentation

After starting application:


http://localhost:8080/swagger-ui.html


---

## 🧪 Run Tests

Uses:

- JUnit 5
- Mockito
- H2 In-Memory Database

---

## 🐳 Run With Docker

### 1️⃣ Build Jar


mvn clean package


### 2️⃣ Start Containers


docker-compose up --build


---

## 🐳 Services

| Service | Port |
|----------|------|
| Spring Boot App | 8080 |

---

## 🗄 Database

MySQL/H2 Database:


Database: product
Username: root
Password: Irphan@1234


---

## 📦 Docker Architecture


Browser
↓
Spring Boot Container (8080)



---

## 🔐 API Endpoints

| Method | Endpoint | Description |
|--------|----------|------------|
| POST | /api/products | Create product |
| GET | /api/products/{id} | Get by ID |
| GET | /api/products | Get all |
| PUT | /api/products/{id} | Update |
| DELETE | /api/products/{id} | Delete |

---

## 🧠 Best Practices Used

- Constructor Injection
- DTO Pattern
- Clean Architecture
- Proper Package Structure
- Separation of Config (Swagger, Security)
- Integration Testing
- Docker Multi-Container Setup

---

## 👨‍💻 Author

Zest Java Project

---
