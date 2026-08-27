# OwnBank Backend

A secure, intelligent core banking REST API built with **Spring Boot 3**, **Spring Security**, **Spring Data JPA**, **MySQL**, and **Spring AI**, featuring **JWT (HMAC-SHA256)** stateless authentication, **BCrypt** password hashing, and AI-driven financial insights.

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 17+ |
| **Framework** | Spring Boot 3.x |
| **Artificial Intelligence** | Spring AI (OpenAI / Ollama / Anthropic integration) |
| **Security** | Spring Security 6.x, JJWT (io.jsonwebtoken 0.11.5), BCrypt |
| **Database & ORM** | MySQL 8.x, Spring Data JPA / Hibernate |
| **Validation** | Jakarta Bean Validation |
| **Build Tool** | Maven |

---

## Features

- **User Registration & Security:** Validates payloads, prevents duplicate email registrations, and hashes passwords using BCrypt.
- **JWT Authentication:** Stateless authentication issuing signed HMAC-SHA256 tokens containing user subject and role claims.
- **Role-Based Access Control:** Pre-configured role scopes (`ROLE_CUSTOMER`, `ROLE_ADMIN`) with administrative boundary protection.
- **Core Banking Engine:** Account management, ledger balancing, deposits, withdrawals, and ACID-compliant fund transfers (`@Transactional`).
- **AI Financial Assistant (Spring AI):** Intelligent spending categorization, budget insights, natural-language transaction queries, and AI-powered financial advisory.

---

## Project Structure

```text
src/main/java/com/own/ownbank_backend/
├── ai/
│   ├── controller/
│   │   └── AiAssistantController.java   # Spring AI advisory & insights endpoints
│   └── service/
│       └── AiAssistantService.java      # Spring AI prompt engineering & chat client
├── config/
│   └── SecurityConfig.java              # Spring Security filter chain & password encoders
├── controller/
│   └── AuthController.java              # Register & login endpoints
├── dto/
│   ├── AuthResponse.java
│   ├── LoginRequest.java
│   └── RegisterRequest.java
├── entity/
│   ├── Account.java                     # Bank account entity
│   ├── Transaction.java                 # Transfer & transaction ledger
│   └── User.java                        # User entity mapped to MySQL
├── enums/
│   ├── AccountType.java                 # SAVINGS, CHECKING
│   ├── Role.java                        # ROLE_CUSTOMER, ROLE_ADMIN
│   └── TransactionType.java             # DEPOSIT, WITHDRAWAL, TRANSFER
├── repository/
│   ├── AccountRepository.java
│   ├── TransactionRepository.java
│   └── UserRepository.java
├── service/
│   └── AuthService.java                 # Registration & JWT issuance
└── util/
    └── JwtUtil.java                     # Key signing & token extraction
