# Spring Security 6 with JWT Authentication

## Project Overview
This project demonstrates secure REST API development using Spring Boot, Spring Security 6, and JSON Web Token (JWT) authentication.

It implements user registration, login, password encryption, JWT token validation, and role-based authorization.

## Technologies Used
- Java 17
- Spring Boot 3.5.7
- Spring Security 6
- Spring Data JPA
- MySQL 8
- JWT (JJWT 0.12.6)
- BCrypt Password Encoder
- Maven
- Postman

## Features
- User registration and login
- Password encryption using BCrypt
- JWT token generation and validation
- Stateless authentication
- Custom UserDetailsService
- JWT authentication filter using OncePerRequestFilter
- Role-based access control (USER and ADMIN)
- Custom JSON authentication error responses
- MySQL database integration

## Project Structure

```text
src/main/java/spring_security_jwt_auth/
├── config/
│   ├── SecurityConfig.java
│   ├── CustomAuthenticationEntryPoint.java
│   └── CustomAccessDeniedHandler.java
├── controller/
│   ├── AuthController.java
│   ├── TestController.java
│   ├── UserController.java
│   └── AdminController.java
├── dto/
├── entity/
├── repository/
├── security/
│   ├── JwtService.java
│   └── JwtAuthenticationFilter.java
└── service/
    ├── AuthService.java
    └── CustomUserDetailsService.java
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE spring_security_db;
```

Configure your database credentials in `application.properties` or through environment variables.

Set your MySQL password in PowerShell:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Do not commit real database passwords or secrets to GitHub.

## Running the Application

1. Clone the repository:

```bash
git clone https://github.com/deepika-codes12/spring-security-jwt-auth.git
```

2. Navigate to the project folder:

```bash
cd spring-security-jwt-auth
```

3. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register a new user | Public |
| POST | `/api/auth/login` | Authenticate user | Public |
| GET | `/api/test` | Test JWT authentication | Authenticated |
| GET | `/api/user/dashboard` | User dashboard | USER |
| GET | `/api/admin/dashboard` | Admin dashboard | ADMIN |

## Authentication Process

1. Register a user using the registration API.
2. Login using registered credentials.
3. Receive a JWT token.
4. Include the token in the Authorization header:

```text
Authorization: Bearer <your-jwt-token>
```

5. Access protected endpoints based on the user's role.

## Error Handling

- **401 Unauthorized:** Authentication token is missing or invalid.
- **403 Forbidden:** Authenticated user does not have the required role.

## Postman Testing

The repository includes the Postman collection:

`Spring Security JWT Authentication.postman_collection.json`

It contains requests for registration, login, JWT testing, user dashboard, and admin dashboard.

Import this collection into Postman to test the APIs.

## Author

Deepika

## Project

RabTech Academy – Task 5: Spring Security 6 with JWT Token Authentication
