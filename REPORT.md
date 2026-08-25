# Online Food Ordering System - Project Report

## 1. Introduction

### 1.1 Background
The Online Food Ordering System is a web-based application designed to connect customers with restaurants and accept orders through a centralized backend API. It is built using Spring Boot, Spring Data JPA, Spring Security, and MySQL.

### 1.2 Objective
The goal of the project is to provide a fully functional backend for a food ordering platform with order management, authentication, REST APIs, and documentation support.

### 1.3 Scope
The system aims to support:
- Customer registration and login
- JWT-based authentication
- Public order placement
- Order retrieval and deletion
- Restaurant and menu management support through API layers
- API documentation through OpenAPI/Swagger

## 2. Literature Review

### 2.1 Online Food Ordering Systems
Online food ordering systems have become a standard digital service, enabling customers to browse restaurants, order food, and pay online. They typically include user registration, menu browsing, order processing, and admin controls.

### 2.2 Spring Boot for Backend Systems
Spring Boot is a Java framework that simplifies the creation of production-ready applications. It provides auto-configuration, embedded servers, and integration with Spring Data, Security, and Web.

### 2.3 JWT Authentication
JSON Web Tokens (JWT) are widely used for stateless authentication. JWT allows clients to receive a signed token after login and present that token in subsequent requests.

### 2.4 REST API Design
RESTful APIs separate concerns into resources and HTTP methods, making web services easier to consume and extend. Good API design uses endpoints such as GET, POST, PUT, and DELETE with meaningful path names.

## 3. System Analysis And Requirements

### 3.1 Functional Requirements
1. User registration and login
2. Token-based authentication
3. Save food orders
4. Fetch all food orders
5. Delete an order by ID
6. Protected profile endpoints for authenticated users

### 3.2 Non-functional Requirements
1. Secure authentication using JWT
2. High maintainability through modular code
3. Scalability via Spring Boot and JPA
4. API documentation with OpenAPI/Swagger
5. Database persistence using MySQL

### 3.3 System Actors
- Customer: Registers, logs in, and places orders.
- API Consumer: Uses endpoints to read/write order data.
- System Admin: Manages API and monitors security.

### 3.4 Constraints
- The backend must be compatible with Spring Boot 3.4.0.
- The system should support Java 17.
- Existing legacy `/orders` endpoints remain public to preserve test compatibility.

## 4. System Design

### 4.1 Architecture Overview
The system uses a layered architecture with Controller, Service, Repository, and Model layers.

#### 4.1.1 Application Layers
- Controller Layer: Handles HTTP requests
- Service Layer: Business logic and validation
- Repository Layer: Database access via Spring Data JPA
- Model Layer: Domain entities and DTOs

### 4.2 Component Diagram
```mermaid
flowchart TB
  subgraph Web
    C[Client]
  end
  subgraph Backend
    API[REST Controllers]
    S[Service Layer]
    R[Repository Layer]
    DB[(MySQL Database)]
    Sec[Security/JWT]
  end
  C -->|HTTP Request| API
  API --> S
  S --> R
  R --> DB
  API --> Sec
```

### 4.3 UML Class Diagram
```mermaid
classDiagram
    class FoodOrder {
        +Long id
        +Long customerId
        +Long restaurantId
        +BigDecimal totalPrice
        +OrderStatus status
        +String restaurantName
        +String cuisineType
        +String menuItemName
        +String menuItemDescription
        +Double menuItemPrice
        +Integer quantity
        +String orderStatus
        +OrderStatus getStatus()
        +void setStatus(OrderStatus status)
        +void setOrderStatus(String orderStatus)
    }
    class FoodOrderRepository {
        +List<FoodOrder> findByCustomerId(Long customerId)
        +List<FoodOrder> findByRestaurantId(Long restaurantId)
    }
    class FoodOrderService {
        +FoodOrder placeOrder(FoodOrder order)
        +List<FoodOrder> getCustomerOrders()
        +List<FoodOrder> getRestaurantOrders()
        +Optional<FoodOrder> updateStatus(Long id, String status)
        +void deleteOrder(Long id)
        +FoodOrder saveOrder(FoodOrder order)
        +List<FoodOrder> getAllOrders()
    }
    class FoodOrderController {
        +ResponseEntity<FoodOrder> saveOrder(FoodOrder order)
        +ResponseEntity<List<FoodOrder>> getAllOrders()
        +ResponseEntity<Void> deleteOrder(Long id)
    }
    class AuthController {
        +ResponseEntity<JwtResponse> register(RegisterRequest request)
        +ResponseEntity<JwtResponse> login(LoginRequest request)
    }
    class UserProfileController {
        +Map<String,Object> getUserProfile(Authentication authentication)
        +Map<String,Object> getStatus(Authentication authentication)
    }
    class JwtUtil {
        +String generateToken(String subject, Role role)
        +String extractSubject(String token)
        +boolean isValid(String token)
    }
    class SecurityConfig {
        +SecurityFilterChain securityFilterChain(HttpSecurity http)
        +PasswordEncoder passwordEncoder()
    }

    FoodOrderController --> FoodOrderService
    AuthController --> AuthService
    UserProfileController --> Authentication
    FoodOrderService --> FoodOrderRepository
    FoodOrderRepository --> FoodOrder
```

### 4.4 Architectural Diagram
```mermaid
flowchart LR
  Client -->|REST calls| Controllers
  Controllers --> Services
  Services --> Repositories
  Repositories --> Database
  Controllers --> Security
  Security --> JwtUtil
```

### 4.5 Sequence Diagram
```mermaid
sequenceDiagram
  participant Client
  participant Controller
  participant Service
  participant Repository
  participant Database
  participant JwtUtil
  participant Security

  Client->>Controller: POST /api/auth/login
  Controller->>Service: authService.login(request)
  Service->>JwtUtil: generateToken()
  JwtUtil-->>Service: token
  Service-->>Controller: JwtResponse
  Controller-->>Client: 200 OK

  Client->>Controller: GET /api/profile
  Controller->>Security: validate JWT
  Security->>JwtUtil: isValid(token)
  JwtUtil-->>Security: true
  Security-->>Controller: authenticated
  Controller-->>Client: profile data
```

### 4.6 Activity Diagram
```mermaid
flowchart TD
  A[Start] --> B{Request Type}
  B -->|Login| C[Validate credentials]
  C --> D[Generate JWT Token]
  D --> E[Return token]
  B -->|Protected API| F[Check Authorization Header]
  F --> G[Validate JWT]
  G -->|Valid| H[Process request]
  G -->|Invalid| I[Return 401]
  H --> J[Return response]
  I --> J
  J --> K[End]
```

## 5. Backend Implementation

### 5.1 Technology Stack
- Java 17
- Spring Boot 3.4.0
- Spring Data JPA
- Spring Security
- JWT (jjwt 0.11.5)
- MySQL
- Springdoc OpenAPI
- Lombok

### 5.2 Project Modules
- **Controller**: `AuthController`, `FoodOrderController`, `UserProfileController`
- **Service**: `FoodOrderService`, `AuthService`
- **Repository**: `FoodOrderRepository`
- **Model**: `FoodOrder`
- **Security**: `SecurityConfig`, `JwtFilter`, `JwtUtil`

### 5.3 Authentication and Authorization
The application uses JWT for stateless authentication. Users log in through `/api/auth/login`, receive a token, and send the token in the `Authorization: Bearer` header for protected endpoints.

Protected routes include:
- `/api/profile`
- `/api/profile/status`

Public routes preserved for test compatibility:
- `/api/auth/**`
- `/orders/**`

### 5.4 Database Schema
The `FoodOrder` entity maps to the `orders` table. It stores:
- `id`
- `customer_id`
- `restaurant_id`
- `total_price`
- `status`
- `restaurant_name`
- `cuisine_type`
- `menu_item_name`
- `menu_item_description`
- `menu_item_price`
- `quantity`
- `order_status`

### 5.5 API Endpoints
| Path | Method | Description | JWT Required |
|------|--------|-------------|--------------|
| `/api/auth/register` | POST | Register user and return JWT | No |
| `/api/auth/login` | POST | Authenticate user and return JWT | No |
| `/orders` | POST | Save a new food order | No |
| `/orders` | GET | Fetch all orders | No |
| `/orders/{id}` | DELETE | Delete order by ID | No |
| `/api/profile` | GET | Get authenticated user profile | Yes |
| `/api/profile/status` | GET | Get auth status | Yes |

### 5.6 Key Classes and Services
#### FoodOrderController
Handles legacy order APIs and delegates persistence to `FoodOrderService`.

#### FoodOrderService
Defines order operations and business logic, including placement, retrieval, status update, deletion, and saving orders.

#### FoodOrderRepository
Spring Data JPA repository for CRUD operations.

#### AuthController
Provides login and register operations returning JWT responses.

#### UserProfileController
Provides JWT-protected endpoints for authenticated user information.

### 5.7 Security Configuration
`SecurityConfig` enables method security and registers `JwtFilter` to process tokens.
It permits access to public endpoints and requires authentication for all other requests.

## 6. Deployment

### 6.1 Deployment Environment
The backend can be deployed on any Java-compatible environment supporting:
- JDK 17
- MySQL database
- Network access to port 8080

### 6.2 Build Process
Use Maven wrapper to build:
```bash
./mvnw clean package
```

### 6.3 Run Process
Run the generated jar:
```bash
java -jar target/springapp-0.0.1-SNAPSHOT.jar
```

### 6.4 Configuration
Database connection is configured via `application.properties`. Typical settings include:
- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`
- `spring.jpa.hibernate.ddl-auto`

### 6.5 API Documentation
Swagger UI is available at:
- `/swagger-ui/index.html`
- `/v3/api-docs`

## 7. Other Important Topics

### 7.1 Error Handling
The backend currently relies on default Spring behavior for missing request bodies and validation failures. More advanced error handling can be added with `@ControllerAdvice`.

### 7.2 Testing
The existing test suite targets legacy `/orders` endpoints and confirms the service layer and controller behavior.

### 7.3 Extensibility
The architecture allows future modules:
- Restaurant management APIs
- Menu item CRUD
- Role-based authorization with `@PreAuthorize`
- Payment integration

## 8. Appendices

### Appendix A: Table View of Key Components
| Layer | Component | Responsibility |
|-------|-----------|----------------|
| Presentation | Controllers | Handle HTTP requests and route them to services |
| Business | Services | Apply business rules and process data |
| Data | Repositories | Persist entities to the database |
| Security | SecurityConfig, JwtFilter, JwtUtil | Validate JWT and secure endpoints |
| Persistence | MySQL | Store order and user-related data |

### Appendix B: Example Request
#### Login Request
```json
{
  "email": "john@example.com",
  "password": "password123"
}
```

#### Protected Request Header
```
Authorization: Bearer <JWT_TOKEN>
```

## 9. Sustainable Development Goals Mapping

### SDG 9: Industry, Innovation and Infrastructure
This project promotes sustainable digital infrastructure by using modern backend frameworks and API standards.

### SDG 11: Sustainable Cities and Communities
By enabling online food ordering and reducing physical store visits, the application supports smart city services.

### SDG 12: Responsible Consumption and Production
Online ordering tools can support more efficient supply chains and reduce wasted food through better order tracking.

## 10. References
1. Spring Boot Reference Documentation
2. Spring Security Documentation
3. JSON Web Tokens (JWT) RFC 7519
4. Spring Data JPA Reference Guide
5. MySQL Connector/J Documentation
6. Springdoc OpenAPI Documentation

---

## 11. Notes on Diagrams
The report includes these diagrams in Mermaid format:
- UML class diagram
- Architectural component diagram
- Sequence diagram
- Activity diagram

These diagrams can be rendered by any Markdown viewer that supports Mermaid.
