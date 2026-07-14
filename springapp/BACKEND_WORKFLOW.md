# Backend Workflow for Online Food Ordering App

## Scope
This document describes the backend-only workflow for the Online Food Ordering App based on the SRS. The backend is a Spring Boot REST API that handles authentication, restaurant/menu data, cart, orders, inventory, profile management, notifications, and admin operations. No frontend logic is included here.

## Backend Architecture

The backend follows a layered design:

1. Controller layer receives HTTP requests.
2. Service layer contains business rules and orchestration.
3. Repository layer communicates with MySQL using Spring Data JPA.
4. Entity layer maps Java objects to database tables.
5. Security layer validates JWT and enforces RBAC.

```mermaid
flowchart LR
A[HTTP Request / JSON] --> B[Controller]
B --> C[Service]
C --> D[Repository]
D --> E[(MySQL Database)]
E --> D --> C --> B --> F[JSON Response]
G[JWT Filter / Spring Security] --> B
G --> C
```

## Core Backend Modules

### 1. Authentication and Authorization
- Handles user registration and login.
- Stores passwords using BCrypt hashing.
- Generates JWT after successful login.
- Enforces role-based access for CUSTOMER, RESTAURANT_OWNER, and ADMIN.

### 2. Restaurant and Menu Management
- Allows restaurant owners and admins to create, update, delete, and view restaurants and menu items.
- Supports menu browsing and filtering through REST APIs.
- Uses JPA entities for restaurant and menu item persistence.

### 3. Cart Management
- Allows customers to add, update, and remove cart items.
- Calculates subtotal and total price on the backend.
- Validates stock before adding an item.

### 4. Order Management
- Creates orders from cart data.
- Stores order header and order item records.
- Lets restaurant owners view incoming orders and update order status.
- Lets customers view order history and status.

### 5. Inventory and Stock Management
- Tracks stock for each menu item.
- Decreases stock when orders are placed.
- Prevents out-of-stock items from being added to the cart.

### 6. User Profile Management
- Allows logged-in users to view and update profile data.
- Supports secure password change.

### 7. Notification Handling
- Creates in-app notifications when an order is placed.
- Sends updates when order status changes.

### 8. Admin Management
- Allows admins to manage users, restaurants, and restaurant-owner accounts.
- Supports activation, deactivation, and deletion workflows.

## Workflow by Feature

### Authentication Workflow
1. User sends login or registration request.
2. Controller receives the request and forwards it to the service.
3. Service validates credentials and hashes passwords using BCrypt.
4. On successful login, service generates a JWT.
5. JWT is returned to the client and used in later requests through the Authorization header.

### Menu Browsing Workflow
1. Customer sends a request to fetch restaurants or menu items.
2. Controller forwards the request to the service.
3. Service queries repository methods such as findAll or filtered searches.
4. Repository reads from the database.
5. Menu or restaurant data is returned as JSON.

### Cart Workflow
1. Customer adds a menu item to the cart.
2. Service checks stock and item validity.
3. Cart item is stored or updated in the database.
4. Total price is recalculated and returned.

### Order Placement Workflow
1. Customer confirms cart items and submits checkout details.
2. Service creates an order record and matching order items.
3. Repository saves the records inside orders and order_items tables.
4. Cart is cleared after successful placement.
5. Notification is generated for the restaurant owner.

### Order Status Workflow
1. Restaurant owner fetches orders for their restaurant.
2. Owner updates the order status.
3. Service validates the status transition.
4. Repository updates the order record.
5. Customer can view the updated status in order history.

### Menu and Inventory Workflow
1. Restaurant owner creates or updates a menu item.
2. Service validates data and stock values.
3. Repository saves the menu item and stock details.
4. If stock becomes zero, the item is blocked from cart addition.

### Admin Workflow
1. Admin logs in and receives a JWT with ADMIN role.
2. Admin accesses protected management endpoints.
3. Service layer performs CRUD operations on users and restaurants.
4. Repository persists the changes in MySQL.

## Data Flow

The backend persists the following major objects from the SRS:

- users
- restaurants
- menu_items
- orders
- order_items

These objects are mapped using JPA entities and connected using foreign keys.

## Request Processing Pattern

For every protected API call, the backend follows this pattern:

1. Read the JWT from the Authorization header.
2. Validate token and role.
3. Execute controller method.
4. Apply service-level business logic.
5. Read or write data through repository.
6. Return JSON response and HTTP status.

## Current Implementation Note

The current codebase already contains a small order-management backend slice. This workflow document describes the larger backend design expected from the SRS, so the project can grow module by module without adding any frontend code.