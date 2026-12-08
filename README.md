# Personal Expense Tracker REST API

A backend RESTful web service built with **Java 21** and **Spring Boot** for tracking personal expenses, categorizing transactions, and generating real-time spending analytics.

## Tech Stack
* **Language:** Java 21
* **Framework:** Spring Boot (Spring Web, Spring Data JPA, Bean Validation)
* **Database:** H2 In-Memory Database (Hibernate ORM)
* **Build Tool:** Maven

## Architecture
Follows a standard layered architecture separating HTTP routing, business logic, data persistence, and centralized error handling:
* **Controller Layer (`controller`):** Exposes REST endpoints and handles HTTP request/response mapping.
* **Service Layer (`service`):** Encapsulates business logic and uses **Java Streams** for spending aggregation and category-wise grouping.
* **Repository Layer (`repository`):** Interfaces with the database using Spring Data JPA.
* **Model Layer (`model`):** JPA Entity definitions with Jakarta Bean Validation rules.
* **Exception Handling (`exception`):** Global exception handler (`@RestControllerAdvice`) returning standardized JSON error payloads with appropriate HTTP status codes (`400`, `404`).

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/expenses` | Add a new expense with input validation |
| `GET` | `/api/expenses` | Retrieve all recorded expenses |
| `GET` | `/api/expenses/{id}` | Retrieve a specific expense by ID |
| `GET` | `/api/expenses/category/{category}` | Filter expenses by category (case-insensitive) |
| `PUT` | `/api/expenses/{id}` | Update an existing expense |
| `DELETE` | `/api/expenses/{id}` | Delete an expense by ID |
| `GET` | `/api/expenses/summary` | Get total expense count, total spending, and category breakdown |

## How to Run Locally
1. Clone the repository:
   ```bash
   git clone [https://github.com/YOUR_USERNAME/expense-tracker-api.git](https://github.com/YOUR_USERNAME/expense-tracker-api.git)
   cd expense-tracker-api