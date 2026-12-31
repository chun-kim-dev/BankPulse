# Enterprise Banking & Transaction Management System

BankPulse is a Java Spring Boot REST API for managing bank accounts and financial transactions. It supports account creation, deposits, withdrawals, and transaction history using Spring Data JPA and an H2 in-memory database.
This project was developed as an internship learning project to practice Java backend development, REST APIs, Spring Boot, JPA, and relational database management.

## Features

- Create bank accounts.
- Retrieve all bank accounts.
- Retrieve an account by ID.
- Deposit money into an account.
- Withdraw money from an account.
- Validate transaction amounts and available balances.
- Automatically record successful transactions.
- Retrieve account transaction history.
- Standardized API responses.
- Centralized exception handling.

## Technologies

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Lombok
- Postman

## Application Architecture

The application follows a layered architecture:

1. **Controller:** Handles HTTP requests and responses.
2. **Service:** Defines business operations.
3. **Service Implementation:** Implements business logic.
4. **Repository:** Handles database operations using JpaRepository.
5. **Mapper:** Converts entities into response DTOs.
6. **Entity:** Represents database tables and relationships.
7. **Common:** Contains shared API response and exception handling components.

## REST API Endpoints

| Method | Endpoint                      | Description |
|---|-------------------------------|---|
| POST | `/v1/accounts`                | Create an account |
| GET | `/v1/accounts`                   | Retrieve all accounts |
| GET | `/v1/accounts/{id}`              | Retrieve an account |
| GET | `/v1/accounts/{id}/transactions` | Retrieve transaction history |
| POST | `/v1/accounts/{id}/deposit`      | Deposit money |
| POST | `/v1/accounts/{id}/withdraw`     | Withdraw money |

## Example API Requests

### Create Account

`POST /v1/accounts`

Request:

```json
{
    "holderName": "Chun Kim"
}
```

### Deposit Money

`POST /v1/accounts/1/deposit`

Request:

```json
{
    "amount": 500.00
}
```

### Withdraw Money

`POST /v1/accounts/1/withdraw`

Request:

```json
{
    "amount": 150.00
}
```

### Get Transaction History

`GET /v1/accounts/1/transactions`

## Standard API Response

All successful and failed API responses use a consistent response structure.

Example:

```json
{
    "success": true,
    "status": 200,
    "message": "Deposit successful.",
    "data": {
        "id": 1,
        "accountNumber": "ACC0001",
        "holderName": "Chun Kim",
        "balance": 350.00
    },
    "timestamp": "2026-12-31T21:30:00"
}
```

## Error Handling

The application handles common API errors:

| HTTP Status | Description |
|---|---|
| 400 Bad Request | Invalid transaction amount or insufficient balance |
| 404 Not Found | Requested account does not exist |

Error responses follow the same standard API response structure.

## H2 Database

The application uses an H2 in-memory relational database.

Database configuration:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:bankpulse
    driver-class-name: org.h2.Driver
    username: sa
    password: ""

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

  h2:
    console:
      enabled: true
      path: /h2-console
```

H2 Console:

`http://localhost:8080/h2-console`

JDBC URL:

`jdbc:h2:mem:bankpulse`

Because this is an in-memory database, its data is cleared when the application stops.

## Getting Started

### Prerequisites

- JDK 25
- Apache Maven
- IntelliJ IDEA (optional)

### Clone Repository

```bash
git clone https://github.com/chun-kim-dev/BankPulse.git
cd account-management
```

### Run Application

```bash
mvn spring-boot:run
```

The application starts at:

`http://localhost:8080`

## Testing

The REST API endpoints were manually tested using Postman.

Test scenarios included:

- [x] Create account successfully.
- [x] Reject empty account holder name.
- [x] Retrieve all accounts.
- [x] Retrieve account by ID.
- [x] Deposit valid amounts.
- [x] Withdraw valid amounts.
- [x] Reject negative and zero transaction amounts.
- [x] Reject withdrawals exceeding available balance.
- [x] Retrieve transaction history.
- [x] Verify transaction records in H2.
- [x] Return HTTP 404 for nonexistent accounts.
- [x] Return HTTP 400 for invalid requests.
- [x] Verify account balance and transaction updates.

## Limitations

- Uses an H2 in-memory database; data does not survive application restarts.
- Uses `double` for monetary amounts to follow the internship exercise requirements. Production financial systems should use `BigDecimal`.
- This is a learning application and is not intended for real banking transactions.

---

**Project:** BankPulse Banking REST API

**Purpose:** Java Spring Boot internship project

**Author:** [Your Name]