# Secure IT Asset API
## System Architecture Documentation

**Project:** Secure IT Asset API  
**Version:** 0.0.1-SNAPSHOT  
**Framework:** Spring Boot 4.2.0  
**Java:** 17  
**Database:** Oracle Database

---

## 1. Overview

Secure IT Asset API is a RESTful backend application designed to manage IT infrastructure assets.

The application supports asset management operations, including:

- Retrieving all IT assets.
- Retrieving asset details by ID.
- Retrieving server asset summaries.
- Creating new assets.
- Updating existing assets.
- Deleting assets.
- Authentication using JWT.
- Role-based access control using VIEWER and ADMIN roles.

The application uses a layered architecture to separate HTTP request handling, business logic, data access, and database persistence.

## 2. Technology Stack

| Component | Technology |
|---|---|
| Programming Language | Java 17 |
| Backend Framework | Spring Boot 4.2.0 |
| Persistence | Spring Data JPA |
| ORM | Hibernate |
| Database | Oracle Database |
| Security | Spring Security |
| Authentication | JWT |
| JWT Algorithm | HS256 |
| Password Hashing | BCrypt |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven Wrapper |
| API Testing | Postman |

## 3. Application Architecture

The application follows a layered architecture.

### 3.1 Architecture Layers

**Client Layer**

Postman or another HTTP client sends requests to the REST API.

**Security Layer**

Spring Security handles authentication and authorization.

Responsibilities:
- Validate JWT signatures.
- Extract user roles from the JWT `roles` claim.
- Apply access control rules.
- Reject unauthenticated and unauthorized requests.

**Controller Layer**

Handles incoming HTTP requests and returns HTTP responses.

Main components:
- `AuthController`
- `ItAssetController`

**Service Layer**

Contains application business logic.

Main components:
- `AuthService`
- `ItAssetService`

**Repository Layer**

Handles database access through Spring Data JPA.

Main component:
- `ItAssetRepository`

**Database Layer**

Oracle Database stores IT asset information in the `IT_ASSET` table under the `ITOPS` schema.

### 3.2 Request Flow

```text
HTTP Client
    |
    v
Spring Security Filter Chain
    |
    v
Controller
    |
    v
Service
    |
    v
Repository
    |
    v
Oracle Database
    |
    v
HTTP Response
```

## 4. Package Structure

```text
src/main/java/id/co/bni/secure_it_asset_api/
|
+-- config/
|   +-- JwtConfig.java
|   +-- SecurityConfig.java
|   +-- UserConfig.java
|
+-- controller/
|   +-- AuthController.java
|   +-- ItAssetController.java
|
+-- dto/
|   +-- LoginRequest.java
|   +-- LoginResponse.java
|
+-- entity/
|   +-- ItAsset.java
|
+-- repository/
|   +-- ItAssetRepository.java
|
+-- service/
|   +-- AuthService.java
|   +-- ItAssetService.java
|
+-- SecureItAssetApiApplication.java
```

## 5. Database Architecture

### 5.1 Database Configuration

- Database: Oracle Database
- Schema: ITOPS
- Main table: IT_ASSET
- JDBC Driver: Oracle JDBC (ojdbc17)

Hibernate schema generation is disabled through:

```properties
spring.jpa.hibernate.ddl-auto=none
```

The application expects the database schema to exist before startup.

### 5.2 IT_ASSET Table

| Column | Oracle Data Type | Description |
|---|---|---|
| ID | NUMBER | Primary key, generated identity |
| ASSET_CODE | VARCHAR2(30) | Unique asset identifier |
| ASSET_NAME | VARCHAR2(100) | Asset name |
| CATEGORY | VARCHAR2(50) | Asset category |
| BRAND | VARCHAR2(50) | Manufacturer |
| SERIAL_NUMBER | VARCHAR2(100) | Serial number |
| LOCATION | VARCHAR2(100) | Asset location |
| STATUS | VARCHAR2(20) | UP or DOWN |
| CREATED_AT | TIMESTAMP(6) | Creation timestamp |
| UPDATED_AT | TIMESTAMP(6) | Last update timestamp |

### 5.3 Database Constraints

- Primary key: ID
- Unique constraint: ASSET_CODE
- Check constraint: STATUS must be UP or DOWN.
- Required fields include ID, ASSET_CODE, ASSET_NAME, CATEGORY, STATUS, CREATED_AT, and UPDATED_AT.

The SQL files in `database/` represent a corrected schema and sample seed data for a fresh installation. They are not intended to be executed directly against the existing ITOPS database.

## 6. Authentication Architecture

The application implements JWT-based authentication.

### 6.1 Login Flow

```text
Client
  |
  | POST /api/auth/login
  v
AuthController
  |
  v
AuthService
  |
  v
AuthenticationManager
  |
  v
InMemoryUserDetailsManager
  |
  v
Password Verification (BCrypt)
  |
  v
JWT Encoder (HS256)
  |
  v
JWT Response
```

### 6.2 JWT Claims

The application generates tokens containing:

- `iss`: secure-it-asset-api
- `sub`: authenticated username
- `iat`: issued-at timestamp
- `exp`: expiration timestamp
- `roles`: user roles

The signing algorithm is HS256 using a configured symmetric secret.

### 6.3 User Roles

| Role | Description |
|---|---|
| VIEWER | Read-only access |
| ADMIN | Full asset management access |

User accounts are currently configured through `InMemoryUserDetailsManager`.

Passwords are encoded using BCrypt.

## 7. Authorization Rules

The application uses role-based access control.

| HTTP Method | Endpoint | VIEWER | ADMIN |
|---|---|---|---|
| GET | /api/assets | Allowed | Allowed |
| GET | /api/assets/{id} | Allowed | Allowed |
| GET | /api/assets/summary | Allowed | Allowed |
| POST | /api/assets | Denied | Allowed |
| PUT | /api/assets/{id} | Denied | Allowed |
| DELETE | /api/assets/{id} | Denied | Allowed |

Authentication behavior:

- Missing or invalid JWT: HTTP 401 Unauthorized.
- Valid JWT with insufficient role: HTTP 403 Forbidden.
- Valid JWT with permitted role: request proceeds.

The `/api/auth/**` endpoints are publicly accessible to support login.

## 8. REST API Endpoints

Base URL:

```text
http://localhost:8080
```

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/login | Authenticate user |
| GET | /api/assets | Retrieve all assets |
| GET | /api/assets/summary | Retrieve server summary |
| GET | /api/assets/{id} | Retrieve asset by ID |
| POST | /api/assets | Create asset |
| PUT | /api/assets/{id} | Update asset |
| DELETE | /api/assets/{id} | Delete asset |

## 9. Validation and Error Handling

The `ItAsset` entity uses Jakarta Bean Validation.

Validation includes:

- Asset code must not be blank.
- Asset name must not be blank.
- Category must not be blank.
- Status must be either UP or DOWN.
- String fields must respect their configured maximum lengths.

The API uses HTTP status codes including:

| Status | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 204 | Resource deleted |
| 400 | Invalid request or validation failure |
| 401 | Authentication required or invalid |
| 403 | Insufficient permissions |
| 404 | Asset not found |

## 10. Configuration and Environment Variables

The application uses environment variables for sensitive configuration.

| Variable | Purpose |
|---|---|
| SPRING_DATASOURCE_URL | Oracle JDBC URL |
| SPRING_DATASOURCE_USERNAME | Database username |
| SPRING_DATASOURCE_PASSWORD | Database password |
| APP_JWT_SECRET | JWT signing secret |
| APP_JWT_EXPIRATION | Intended JWT expiration configuration |

The `.env.example` file provides configuration placeholders.

Spring Boot does not automatically load `.env` files. Environment variables must be provided through the operating system or another configuration mechanism.

## 11. Security Considerations and Known Limitations

The current implementation is a local development and learning implementation.

The following items require further work before production deployment:

1. JWT tokens are currently issued by the application itself rather than an external Identity Provider.
2. JWT issuer validation has not been configured.
3. JWT audience validation has not been configured.
4. Token expiration is currently hardcoded to 86,400 seconds in `AuthService`.
5. User accounts are stored in memory rather than a centralized identity management system.
6. The application uses a symmetric HS256 signing key.
7. Automated integration and security tests require expansion.

These limitations should be addressed before production use or integration with an enterprise Identity Provider.

## 12. Deployment Architecture

The current local development environment consists of:

- Spring Boot application running on port 8080.
- Oracle Database running inside Docker.
- Oracle database service: FREEPDB1.
- Application database schema: ITOPS.

The database is accessed through JDBC.

The application does not automatically create or modify database tables because Hibernate DDL generation is disabled.

## 13. Conclusion

Secure IT Asset API implements a layered REST API architecture with Oracle Database persistence, JWT authentication, and role-based authorization.

The architecture separates application responsibilities into configuration, controller, service, repository, and entity components.

The current implementation provides a foundation for secure IT asset management while identifying additional security and integration work required before production deployment.