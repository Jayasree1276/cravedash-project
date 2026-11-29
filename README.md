# CraveDash – Food Ordering Microservices Application
## Project Overview
CraveDash is a cloud-ready food ordering application developed using Spring Boot Microservices. It provides modular services for user authentication, restaurant management, order processing and payment management.
The application follows a microservices architecture to improve modularity, scalability and maintainability.

## Technologies Used
- Java 21
- Spring Boot
- Spring Cloud
- Spring Cloud Netflix Eureka
- Spring Cloud API Gateway
- PostgreSQL
- pgAdmin 4
- Maven
- Git and GitHub
- Render (Cloud Deployment)

## Microservices Architecture
The project consists of the following microservices:
1. **Eureka Server** – Handles service discovery and registration.
2. **API Gateway** – Provides a single entry point for client requests.
3. **Auth Service** – Manages user registration and authentication.
4. **Restaurant Service** – Manages restaurant information and menus.
5. **Order Service** – Handles customer orders.
6. **Payment Service** – Manages payment processing.

## Database
PostgreSQL is used for persistent data storage.
The project uses separate tables:
- cravedash_auth
- cravedash_restaurant
- cravedash_order
- cravedash_payment
pgAdmin 4 is used for database management and monitoring.
## Project Structure
CraveDash/
│
├── eureka-server/
├── api-gateway/
├── auth-service/
├── restaurant-service/
├── order-service/
├── payment-service/
│
└── README.md
## Local Setup

### Prerequisites

- Java 21
- Maven
- PostgreSQL
- pgAdmin 4
- Spring Tools Suite or IntelliJ IDEA

### Steps
1. Clone the repository.
```bash
git clone YOUR_GITHUB_REPOSITORY_URL
2. Open the individual microservices in your IDE.
3. Configure PostgreSQL database credentials in the respective `application.properties` files.
4. Build each microservice.
mvn clean package -DskipTests
5. Start the services in the following order:
- Eureka Server
- Auth Service
- Restaurant Service
- Order Service
- Payment Service
- API Gateway
6. Verify the services and test the API endpoints.
## Cloud Deployment
The application is intended to be deployed using Render cloud hosting.

Deployment components:
- Spring Boot microservices
- Render Web Services
- Render PostgreSQL
- Cloud-based service communication

**Live Application URL:** To be updated after successful deployment.

## Future Enhancements:
- Frontend integration
- Online payment integration
- Improved authentication and authorization
- Cloud monitoring
- Enhanced error handling
