# E-Commerce Application

An e-commerce backend built with **Java, Spring Boot, Spring Security, Hibernate (JPA) and MySQL**. It supports user registration and login with JWT, role-based access (Admin / User), product management, shopping cart, checkout, order tracking and order cancellation with refunds.

> **Status: work in progress.** Features are being built module by module. Tick marks below show what is finished.

---

## Features

### Authentication and User Management
- [ ] Application startup banner (company logo)
- [ ] User registration (first name, last name, email, password, shipping address)
- [ ] Secure login with JWT
- [ ] Password hashing with BCrypt
- [ ] Role-based access: `ADMIN` and `USER`
- [ ] Admin: manage user accounts and permissions

### Product Management
- [ ] Admin: add, edit and delete products
- [ ] Product details: name, description, price, quantity, images
- [ ] Product categories
- [ ] Search products by name or category
- [ ] Sorting and pagination

### Shopping Cart
- [ ] Add products to cart
- [ ] View cart with quantities and total price
- [ ] Update quantity and remove items
- [ ] Cart persists across sessions for registered users

### Checkout and Payment
- [ ] Shipping address selection
- [ ] Delivery options (Standard / Express)
- [ ] Multiple payment options (COD, UPI, Card - mock)
- [ ] Order confirmation email

### Order Management
- [ ] User: order history and order tracking
- [ ] Admin: view and manage all orders
- [ ] Order status flow: `PROCESSING` -> `SHIPPED` -> `DELIVERED`
- [ ] Automatic status updates using a scheduled job
- [ ] Processing time and delivery estimate using `java.time`

### Order Cancellation
- [ ] Cancel an order before it is shipped, with a reason
- [ ] Refund payment and restore stock
- [ ] Cancellation confirmation message / email
- [ ] Admin: view cancelled orders and reasons

### User Profile
- [ ] View and update personal information
- [ ] Manage multiple shipping addresses
- [ ] Order history available from profile

### Quality and Extras
- [ ] Global exception handling with user-friendly messages
- [ ] Logging with SLF4J
- [ ] Unit and integration tests (JUnit, Mockito, MockMvc)
- [ ] API documentation with Swagger / OpenAPI
- [ ] Docker support
- [ ] Live deployment
- [ ] Responsive frontend (optional)

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot |
| Security | Spring Security, JWT, BCrypt |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL |
| Build tool | Maven |
| Testing | JUnit 5, Mockito, MockMvc, JaCoCo |
| API docs | Swagger / OpenAPI |
| Other | JavaMail, Lombok, Docker |

---

## Project Structure

```
src/main/java/com/ecommerce
 |-- controller     # REST controllers
 |-- service        # Business logic
 |-- repository     # Spring Data JPA repositories
 |-- entity         # JPA entities
 |-- dto            # Request and response objects
 |-- security       # JWT filter, security config
 |-- exception      # Custom exceptions and global handler
 |-- config         # App configuration
```

---

## Database Design

ER diagram: _coming soon_

Main entities: `User`, `Role`, `Address`, `Category`, `Product`, `Cart`, `CartItem`, `Order`, `OrderItem`, `Payment`

---

## Getting Started

> Setup steps will be finalized once the first modules are complete.

### Prerequisites
- JDK 17 or higher
- Maven 3.8 or higher
- MySQL 8

### Run locally

```bash
# 1. Clone the repository
git clone https://github.com/manikumarpittala/e-commerce-application.git
cd e-commerce-application

# 2. Create the database
mysql -u root -p -e "CREATE DATABASE ecommerce_db;"

# 3. Configure application.properties (database user and password)

# 4. Run the application
mvn spring-boot:run
```

The application starts on `http://localhost:8080`.

---

## API Overview

_Detailed list and Swagger link will be added as modules are completed._

| Module | Example endpoints |
|---|---|
| Auth | `POST /api/auth/register`, `POST /api/auth/login` |
| Products | `GET /api/products`, `POST /api/admin/products` |
| Cart | `GET /api/cart`, `POST /api/cart/items` |
| Orders | `POST /api/orders`, `GET /api/orders`, `PUT /api/orders/{id}/cancel` |
| Profile | `GET /api/profile`, `PUT /api/profile` |

---

## Roadmap

1. Setup and design
2. Authentication and roles
3. Product and category management
4. Search
5. Shopping cart
6. Checkout and payment
7. Order management
8. Order cancellation and refund
9. User profile
10. Logging, exception handling and refactoring
11. Testing
12. Swagger, Docker and deployment
13. Frontend (optional)

---

## Author

**Mani Kumar Pittala**
GitHub: [@manikumarpittala](https://github.com/manikumarpittala)
