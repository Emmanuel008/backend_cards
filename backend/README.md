Backend (Spring Boot)

Simple Spring Boot API with MySQL for card CRUD.

Prerequisites
- Java 17+
- Maven 3.9+
- MySQL with database `cards_db`
  - username: root
  - password: Emma@2025

Create database once:
```
CREATE DATABASE IF NOT EXISTS cards_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Run
```
cd backend
mvn spring-boot:run
```
API: http://localhost:8080

Endpoints
- GET /api/cards
- GET /api/cards/{id}
- POST /api/cards
- PUT /api/cards/{id}
- DELETE /api/cards/{id}

CORS allows http://localhost:3000 by default.

