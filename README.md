# Record Shop API

A RESTful e-commerce API for a record shop built with Spring Boot. It supports user authentication, product browsing, shopping cart management, order checkout, and user profile management.

---

## Tech Stack

- **Java 17**
- **Spring Boot 4.x**
- **Spring Security** with JWT authentication
- **Spring Data JPA** with Hibernate
- **MySQL**
- **Maven**

---

## Getting Started

### Prerequisites

- Java 17+
- MySQL 8+
- Maven

### Database Setup

1. Create a MySQL database called `recordshop`
2. Run the provided SQL script to create tables and seed data:
```sql
CREATE DATABASE recordshop;
```
3. Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/recordshop
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the App

```bash
mvn spring-boot:run
```

The API will start on `http://localhost:8080`.

---

## Authentication

This API uses **JWT (JSON Web Token)** authentication. To access protected endpoints, include the token in the `Authorization` header:

```
Authorization: Bearer <your_token>
```

---

## API Endpoints

### Auth

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| POST | `/login` | Login and receive JWT token | No |
| POST | `/register` | Register a new user | No |

**Login request body:**
```json
{
  "username": "user",
  "password": "password"
}
```

**Register request body:**
```json
{
  "username": "user",
  "password": "password",
  "confirmPassword": "password",
  "role": "ROLE_USER"
}
```

---

### Categories

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/categories` | Get all categories | No |
| GET | `/categories/{id}` | Get category by ID | No |
| GET | `/categories/{id}/products` | Get products by category | No |
| POST | `/categories` | Create a category | Admin only |
| PUT | `/categories/{id}` | Update a category | Admin only |
| DELETE | `/categories/{id}` | Delete a category | Admin only |

---

### Products

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/products` | Get all products (supports filters) | No |
| GET | `/products/{id}` | Get product by ID | No |
| POST | `/products` | Create a product | Admin only |
| PUT | `/products/{id}` | Update a product | Admin only |
| DELETE | `/products/{id}` | Delete a product | Admin only |

**Query parameters for GET /products:**
- `categoryId` — filter by category
- `minPrice` — filter by minimum price
- `maxPrice` — filter by maximum price
- `subCategory` — filter by genre/subcategory

---

### Shopping Cart

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/cart` | Get current user's cart | Yes |
| POST | `/cart/products/{productId}` | Add product to cart | Yes |
| PUT | `/cart/products/{productId}` | Update quantity | Yes |
| DELETE | `/cart` | Clear cart | Yes |

**PUT request body:**
```json
{
  "quantity": 2
}
```

---

### Orders

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| POST | `/orders` | Checkout and create order | Yes |

Converts the current user's shopping cart into an order, saves order line items, and clears the cart. Returns `400` if the cart is empty.

---

### Profile

| Method | URL | Description | Auth Required |
|--------|-----|-------------|---------------|
| GET | `/profile` | Get current user's profile | Yes |
| PUT | `/profile` | Update current user's profile | Yes |

**PUT request body:**
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "phone": "555-1234",
  "email": "john@example.com",
  "address": "123 Main St",
  "city": "Dallas",
  "state": "TX",
  "zip": "75001"
}
```

---

## Project Structure

```
src/main/java/org/yearup/
├── controller/         # REST controllers
├── model/              # Entity and DTO classes
│   └── authentication/ # Login/Register DTOs
├── repository/         # Spring Data JPA repositories
├── security/           # JWT and Spring Security config
│   └── jwt/            # JWT filter and token provider
└── service/            # Business logic layer
```

---

## Security

- Public endpoints: `/login`, `/register`, `GET /products`, `GET /categories`
- User endpoints: `/cart`, `/orders`, `/profile`
- Admin only: `POST/PUT/DELETE` on `/products` and `/categories`

---

## Error Handling

Errors are handled using `ResponseStatusException` in the service layer and `ResponseEntity` in the controllers:

| Status | Meaning |
|--------|---------|
| 200 | Success |
| 201 | Created |
| 204 | No content |
| 400 | Bad request (e.g. empty cart, validation failure) |
| 401 | Unauthorized — invalid or missing JWT token |
| 403 | Forbidden — insufficient role |
| 404 | Not found — resource doesn't exist |
| 500 | Internal server error |

Examples:
- Checking out with an empty cart returns `400 Bad Request`
- Accessing `/cart` without a token returns `401 Unauthorized`
- A non-admin trying to delete a product returns `403 Forbidden`
- Looking up a category that doesn't exist returns `404 Not Found`
