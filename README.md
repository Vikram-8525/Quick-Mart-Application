# Quick Mart – Quick Commerce Microservices Application

A full-stack quick-commerce grocery application built using **Java 21, Spring Boot, Spring Cloud, React, and event-driven microservices architecture**.

The project demonstrates how a modern grocery delivery platform can be designed using independently developed backend services, REST APIs, asynchronous communication, authentication, and a React-based user interface.

**Author:** Thiruvikrama Rajan

## Live Frontend

🌐 **Live Application:** https://quick-mart-application-sage.vercel.app/

**GitHub Repository:** https://github.com/Vikram-8525/Quick-Mart-Application

> **Deployment note:** The React frontend is deployed on Vercel and publicly accessible. The backend is not hosted on a public server. Backend functionality requires running the backend services and supporting infrastructure locally. Therefore, live backend-dependent operations such as registration, OTP verification, login, and product data retrieval may not work on the public frontend unless a backend is running and connected.

---

## Project Overview

Quick Mart is a quick-commerce grocery application designed around a microservices architecture.

The application separates business capabilities into independent services, allowing each service to handle a specific responsibility.

The project includes:

- A React-based storefront and admin interface.
- Spring Boot microservices for backend business functionality.
- API Gateway for centralized routing and authentication.
- JWT-based authentication and authorization.
- MongoDB for persistent data storage.
- Redis for caching and token management.
- Apache Kafka for asynchronous event-driven communication.
- Docker Compose for local infrastructure.
- GitHub Actions for automated build and security checks.

## Application Scope

The current portfolio demonstration focuses on:

- User registration and authentication.
- Email OTP verification.
- User login.
- Product catalogue browsing.
- Product categories and search.
- Individual product details.

**The current demonstration does not provide an operational purchasing workflow.** Cart checkout, order placement, payment processing, refunds, delivery assignment, and delivery tracking are not part of the available live demonstration.

---

## Technology Stack

| Layer                     | Technologies                                           |
| ------------------------- | ------------------------------------------------------ |
| Backend                   | Java 21, Spring Boot 3                                 |
| Microservices             | Spring Cloud Gateway, Eureka, Config Server, OpenFeign |
| Frontend                  | React 18, Vite, Tailwind CSS                           |
| State Management          | Zustand                                                |
| Database                  | MongoDB                                                |
| Caching and Token Storage | Redis                                                  |
| Messaging                 | Apache Kafka                                           |
| Authentication            | JWT, BCrypt, OTP email verification                    |
| Payment Integration       | Razorpay (test mode), in-app wallet                    |
| Monitoring                | Prometheus, Grafana, exporters                         |
| API Documentation         | Springdoc OpenAPI / Swagger                            |
| Containerization          | Docker, Docker Compose                                 |
| CI/CD                     | GitHub Actions                                         |
| Code Quality and Security | CodeQL, secret scanning, dependency auditing           |

---

## Architecture

The application follows an event-driven microservices architecture.

```text
                    React Frontend
                          |
                          v
                    API Gateway
                 JWT Authentication
                   Rate Limiting
                          |
          +---------------+---------------+
          |               |               |
          v               v               v
      Auth Service   Product Service   User Service
          |               |               |
          +---------------+---------------+
                          |
              +-----------+-----------+
              |           |           |
              v           v           v
           MongoDB      Redis       Kafka
                                      |
                                      v
                              Notification Service
```

The complete backend architecture also includes inventory, cart, coupon, order, payment, delivery, review, Eureka, and Config Server services.

### Architecture Highlights

- **API Gateway:** Provides a centralized entry point for client requests, JWT validation, routing, and rate limiting.
- **Service Discovery:** Eureka enables services to discover one another.
- **Centralized Configuration:** Spring Cloud Config Server manages shared service configuration.
- **Event-Driven Communication:** Kafka supports asynchronous communication between services.
- **Database:** MongoDB provides persistent storage for application data.
- **Caching and Token Management:** Redis supports caching, OTP storage, refresh tokens, and JWT blacklist operations.
- **Authentication:** JWT-based authentication protects secured backend endpoints.

---

## Microservices

| Service              | Responsibility                                                    |
| -------------------- | ----------------------------------------------------------------- |
| API Gateway          | Request routing, JWT validation, rate limiting                    |
| Eureka Server        | Service discovery                                                 |
| Config Server        | Centralized configuration                                         |
| Auth Service         | Signup, login, OTP verification, token management, password reset |
| User Service         | User profiles and addresses                                       |
| Product Service      | Product catalogue, categories, search, product images             |
| Inventory Service    | Stock management and reservations                                 |
| Cart Service         | Shopping cart management                                          |
| Coupon Service       | Coupon rules and validation                                       |
| Order Service        | Order lifecycle management                                        |
| Payment Service      | Razorpay integration, wallet payments, refunds                    |
| Delivery Service     | Delivery assignment and tracking                                  |
| Review Service       | Product ratings and reviews                                       |
| Notification Service | Email notifications                                               |

The services are organized as separate Maven modules under the backend project.

---

## Frontend

The frontend is developed using React, Vite, Tailwind CSS, and Zustand.

It provides the user interface for interacting with the grocery application.

**Live frontend:** https://quick-mart-application-sage.vercel.app/

The frontend is deployed using Vercel.

---

## Backend Deployment Status

The backend is currently designed to run locally and is **not deployed to a public hosting environment**.

This project uses multiple backend services and supporting infrastructure, including:

- MongoDB
- Redis
- Kafka
- Zookeeper
- Eureka
- Config Server
- Spring Boot microservices

These components must be configured and started for backend functionality to work.

The repository includes local development scripts and Docker Compose configurations to support running the application in a development environment.

The absence of a publicly hosted backend is a deployment limitation of this portfolio demonstration, not a limitation of the microservices architecture itself.

---

## Project Structure

```text
Quick-Mart-Application/
│
├── backend/
│   ├── api-gateway/
│   ├── auth-service/
│   ├── user-service/
│   ├── product-service/
│   ├── inventory-service/
│   ├── cart-service/
│   ├── coupon-service/
│   ├── order-service/
│   ├── payment-service/
│   ├── delivery-service/
│   ├── review-service/
│   ├── notification-service/
│   ├── eureka-server/
│   ├── config-server/
│   ├── metrics-exporter/
│   ├── common-lib/
│   ├── docker/
│   └── scripts/
│
├── frontend/
│
├── ci/
│
├── .github/
│   └── workflows/
│
└── README.md
```

---

## Running the Project Locally

### Prerequisites

Install the following tools:

| Tool                | Purpose                |
| ------------------- | ---------------------- |
| Java 21             | Backend development    |
| Maven               | Backend build          |
| Node.js 20 or later | Frontend development   |
| npm                 | Frontend dependencies  |
| Docker Desktop      | Local infrastructure   |
| Git                 | Source code management |

### 1. Clone the repository

```bash
git clone https://github.com/Vikram-8525/Quick-Mart-Application.git
cd Quick-Mart-Application
```

### 2. Configure environment variables

Copy the example environment file and configure your own credentials.

```bash
cp backend/.env.example backend/.env.dev
```

Update the environment variables with your own MongoDB, Redis, Kafka, JWT, email, and other required configuration values.

**Important:** Never commit actual credentials, passwords, API keys, JWT secrets, or other sensitive information.

### 3. Build the backend

```bash
cd backend
mvn clean install -DskipTests
```

### 4. Start infrastructure and backend services

```bash
./scripts/start.sh dev
```

This starts the local development environment using the project's startup configuration.

### 5. Start the frontend

Open another terminal:

```bash
cd frontend
npm ci
npm run dev
```

The Vite development server will display the local frontend URL in the terminal.

### 6. Stop the application

```bash
./scripts/stop.sh dev
```

**Note:** Follow the environment configuration and startup requirements included in the repository. Some commands may need Git Bash or another Bash-compatible terminal on Windows.

---

## CI/CD and Code Security

The project includes GitHub Actions workflows for automated development checks.

The repository includes workflows for:

- Backend and frontend build validation.
- Automated testing.
- CodeQL security analysis.
- Secret scanning.
- Dependency auditing.

These workflows help identify build failures, potential security vulnerabilities, and exposed secrets during development.

---

## Security Practices

Security considerations implemented in the backend include:

- JWT-based authentication.
- BCrypt password hashing.
- Gateway-level token validation.
- Internal service request validation.
- Redis-based refresh token and token blacklist management.
- Environment-based configuration for sensitive credentials.
- Centralized API access through the API Gateway.

---

## Future Enhancements

Potential future improvements include:

- Public backend deployment.
- Fully integrated live registration and login.
- Live product catalogue integration.
- End-to-end checkout and order processing.
- Payment gateway integration in a production environment.
- Inventory synchronization.
- Delivery tracking.
- Enhanced monitoring and observability.

---

## Author

**Thiruvikrama Rajan**

Java Full Stack Developer

Interested in Java, Spring Boot, Microservices, REST APIs, React, distributed systems, and backend development.

**Project:** Quick Mart – Quick Commerce Microservices Application

**Live Frontend:** https://quick-mart-application-sage.vercel.app/

**GitHub:** https://github.com/Vikram-8525/Quick-Mart-Application

---

## License

This project is created for learning, development, and portfolio demonstration purposes.
