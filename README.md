# 🏥 Patient Management System

### A Microservices-Based Healthcare Backend Built with Java, Spring Boot, gRPC, Apache Kafka, PostgreSQL & Docker

[![Java](https://img.shields.io/badge/Java-Backend-orange?logo=openjdk)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Microservices-6DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-Event%20Streaming-231F20?logo=apachekafka)](https://kafka.apache.org/)
[![gRPC](https://img.shields.io/badge/gRPC-Inter--Service%20Communication-244C5A?logo=grpc)](https://grpc.io/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Containerization-2496ED?logo=docker)](https://www.docker.com/)
[![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven)](https://maven.apache.org/)

**Patient Management System** is a backend application designed around a distributed microservices architecture. It demonstrates how modern healthcare applications can be structured into independent services that communicate through REST APIs, gRPC, and asynchronous event streaming.

Instead of building a single monolithic application, this project separates core responsibilities such as patient management, authentication, billing, and API routing into dedicated services.

The system uses **Spring Boot, Spring Data JPA, PostgreSQL, Apache Kafka, gRPC, Protocol Buffers, and Docker** to demonstrate practical backend engineering concepts, distributed communication patterns, service isolation, and containerized application development.

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Architecture](#-architecture)
- [Microservices](#-microservices)
- [Technology Stack](#-technology-stack)
- [Key Engineering Concepts](#-key-engineering-concepts)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Database Configuration](#-database-configuration)
- [Inter-Service Communication](#-inter-service-communication)
- [API Usage](#-api-usage)
- [Testing and Debugging](#-testing-and-debugging)
- [Future Improvements](#-future-improvements)
- [Author](#-author)

---

## 🚀 Overview

The goal of this project is to build a modular healthcare backend that demonstrates how independently deployable services can work together to support patient-related operations.

### Core Capabilities

- **Patient Management:** Manage patient records through backend APIs.
- **Authentication:** Separate authentication responsibilities into an independent service.
- **API Gateway:** Provide a centralized entry point for communication with backend services.
- **Billing Integration:** Enable synchronous communication between services using gRPC.
- **Event-Driven Architecture:** Use Apache Kafka for asynchronous communication and event distribution.
- **Database Persistence:** Store application data using PostgreSQL.
- **Containerization:** Run application services and supporting infrastructure in Docker containers.
- **Service Isolation:** Maintain independent service responsibilities and communication boundaries.

### Why Microservices?

A monolithic backend can become difficult to maintain as an application grows. Separating functionality into smaller services allows individual components to evolve independently.

This project explores important microservices principles, including:

- Independent service responsibilities.
- Synchronous and asynchronous communication.
- API gateway patterns.
- Distributed application architecture.
- Database connectivity and persistence.
- Container-based development environments.
- Service-to-service integration.

---

## 🏗️ Architecture

The application follows a microservices architecture in which each service handles a specific business responsibility.

### High-Level Architecture

```mermaid
flowchart TB
    Client["Client / API Consumer"]

    Gateway["API Gateway"]

    Auth["Authentication Service"]
    Patient["Patient Service"]
    Billing["Billing Service"]

    Kafka[("Apache Kafka")]
    Analytics["Event Consumer / Analytics"]

    DB[("PostgreSQL")]

    Client --> Gateway

    Gateway --> Auth
    Gateway --> Patient

    Patient -->|"gRPC"| Billing
    Patient -->|"Publish Events"| Kafka

    Kafka -->|"Consume Events"| Analytics

    Patient --> DB
```

The architecture combines two communication approaches:

**1. Synchronous communication**

REST and gRPC are used when a service needs to communicate directly with another service and receive a response.

**2. Asynchronous communication**

Apache Kafka provides event-driven communication, allowing producers and consumers to exchange messages without requiring them to be directly coupled.

This separation helps demonstrate how distributed backend systems handle different communication requirements.

---

## 🧩 Microservices

The application is organized into independently structured services.

| Service | Responsibility |
|---|---|
| `api-gateway` | Central entry point for incoming API requests and service routing. |
| `auth-service` | Authentication and identity-related operations. |
| `patient-service` | Core patient management and persistence operations. |
| `billing-service` | Billing-related functionality and gRPC communication. |
| `Kafka` | Event streaming and asynchronous service communication. |

### 1. API Gateway

The API Gateway acts as the entry point between external clients and the internal microservices.

Responsibilities include:

- Centralized request routing.
- Forwarding requests to the appropriate backend service.
- Providing a boundary between clients and internal services.
- Simplifying communication with multiple backend services.

**Why it matters:** Clients do not need to manage individual internal service addresses when interacting through a gateway.

### 2. Authentication Service

The authentication service separates identity-related responsibilities from the core business services.

It provides a dedicated place for authentication functionality and supports a more modular security architecture.

**Why it matters:** Separating authentication from business logic makes the application easier to organize and maintain.

### 3. Patient Service

The patient service represents the core business component of the application.

Responsibilities include:

- Managing patient-related information.
- Exposing REST API functionality.
- Handling business logic.
- Persisting data through PostgreSQL.
- Integrating with other services.
- Participating in asynchronous event-driven communication.

The service uses Spring Boot, Spring Data JPA, and Maven-based dependency management.

### 4. Billing Service

The billing service handles billing-related functionality independently of patient management.

It demonstrates how services can communicate through **gRPC and Protocol Buffers**, using strongly defined service contracts rather than relying exclusively on traditional HTTP/JSON communication.

### 5. Apache Kafka

Kafka provides the event-streaming infrastructure for asynchronous communication.

It allows services to publish and consume events without requiring direct synchronous communication between every component.

This approach supports loosely coupled service interactions and provides a foundation for event-driven application workflows.

---

## 🛠️ Technology Stack

| Category | Technology | Purpose |
|---|---|---|
| Programming Language | Java | Backend application development |
| Backend Framework | Spring Boot | Building independent microservices |
| API Development | REST APIs | HTTP-based service communication |
| API Gateway | Spring Cloud Gateway | Request routing |
| Database | PostgreSQL | Relational data persistence |
| ORM | Spring Data JPA / Hibernate | Database interaction |
| RPC Framework | gRPC | Synchronous inter-service communication |
| Serialization | Protocol Buffers | Structured service contracts |
| Event Streaming | Apache Kafka | Asynchronous messaging |
| Build Automation | Apache Maven | Dependency management and builds |
| Containerization | Docker | Running services in isolated containers |

### Development and Infrastructure

- Docker Engine
- Docker Compose
- Maven
- Protocol Buffers Compiler (protoc)
- IntelliJ IDEA / Visual Studio Code
- Git and GitHub

---

## 🧠 Key Engineering Concepts

This project explores several important concepts used in modern backend and distributed systems engineering.

### Microservices Architecture

Breaking an application into smaller, independently managed services with clearly defined responsibilities.

### API Gateway Pattern

Using a centralized entry point to route client requests to the appropriate backend services.

### gRPC and Protocol Buffers

Using contract-based, strongly typed communication between services.

The project includes Maven configuration for Protocol Buffers code generation, including platform-specific compiler detection.

### Event-Driven Architecture

Using Apache Kafka to exchange events asynchronously between distributed components.

### Data Transfer Objects (DTOs)

Separating API request and response representations from internal persistence entities, helping maintain clean service boundaries.

### Repository and Service Layer Patterns

Separating database access from business logic to improve maintainability, testability, and code organization.

### Containerization

Running application components and supporting infrastructure in Docker containers to create a consistent development environment.

### Database Integration

Connecting Spring Boot services to PostgreSQL and managing relational data through Spring Data JPA.

---

## 📁 Project Structure

The repository is organized around individual services and infrastructure components.

```text
Patient-Management/
│
├── api-gateway/
│   └── API routing and gateway configuration
│
├── auth-service/
│   └── Authentication functionality
│
├── patient-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       ├── proto/
│   │       └── resources/
│   ├── Dockerfile
│   └── pom.xml
│
├── billing-service/
│   └── Billing and gRPC functionality
│
├── Kafka/
│   └── Kafka infrastructure and configuration
│
└── README.md
```

Each service maintains its own application structure and Maven configuration, supporting modular development and independent service management.

---

## ⚙️ Getting Started

Follow these steps to run the application locally.

### Prerequisites

Make sure you have the following installed:

- Java JDK (compatible with the project's Spring Boot configuration).
- Apache Maven.
- Docker Desktop or Docker Engine.
- Docker Compose.
- Git.

Verify your installations:

```bash
java -version
mvn -version
docker --version
docker compose version
```

### 1. Clone the Repository

```bash
git clone https://github.com/gautam-parmar-ai/Patient-Management.git
```

Navigate into the project:

```bash
cd Patient-Management
```

### 2. Configure Environment Variables

Configure the required application properties and environment variables for the individual services.

Typical configuration categories include:

- PostgreSQL connection details.
- Database credentials.
- Kafka bootstrap server.
- gRPC server and client addresses.
- Authentication secrets, where applicable.
- Service-specific configuration.

Do not commit passwords, database credentials, or JWT signing secrets to GitHub.

### 3. Start Infrastructure

Start the required Docker infrastructure using the repository's Docker Compose configuration.

From the directory containing the relevant Compose file:

```bash
docker compose up -d
```

### 4. Build the Services

Navigate to the individual service directories and build the Maven projects.

```bash
mvn clean install
```

For the patient service, Protocol Buffers code generation is handled through the Maven build configuration.

The project uses:

- `os-maven-plugin` for operating system and architecture detection.
- `protobuf-maven-plugin` for Protocol Buffers compilation.
- Protocol Buffers for generating Java classes.
- gRPC Java libraries for service communication.

### 5. Run the Application

Build and start the application services according to their respective Docker configurations.

```bash
docker compose up --build -d
```

Check the running containers:

```bash
docker ps
```

View service logs:

```bash
docker logs -f patient-service
```

To stop the running containers:

```bash
docker compose down
```

---

## 🗄️ Database Configuration

The project uses PostgreSQL for relational data persistence.

The patient service connects to PostgreSQL through Docker networking.

When running inside Docker, services should communicate using the database container's service name and internal port rather than `localhost`.

For example:

```properties
spring.datasource.url=jdbc:postgresql://patient-service-db:5432/<database_name>
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

For local development tools running outside Docker, the database can be accessed through its published host port.

The current patient database container configuration uses:

```text
Host: localhost
Port: 5433
Container Port: 5432
```

**Important:** Container-to-container communication and host-to-container communication use different network addresses.

---

## 🔄 Inter-Service Communication

One of the main engineering aspects of this project is demonstrating different approaches to communication between microservices.

### gRPC Communication

gRPC is used for synchronous communication between backend services.

The communication contract is defined using Protocol Buffers (`.proto` files).

Typical development workflow:

1. Define the service contract in a `.proto` file.
2. Configure the Protocol Buffers Maven plugin.
3. Generate Java classes and gRPC stubs.
4. Implement the gRPC server.
5. Configure the gRPC client.
6. Invoke remote service methods through generated stubs.

Benefits:

- Strongly typed service contracts.
- Efficient binary serialization.
- Language-independent communication.
- Reduced ambiguity between service interfaces.
- Clear separation between client and server implementations.

### Apache Kafka

Kafka is used for asynchronous event-driven communication.

The general workflow is:

1. A service produces an event.
2. Kafka receives and stores the event in a topic.
3. Interested consumer services subscribe to that topic.
4. Consumers process events independently.

Benefits:

- Loose coupling between services.
- Asynchronous processing.
- Independent event consumers.
- Scalable message-processing architecture.
- Foundation for distributed event-driven workflows.

---

## 🧪 Testing and Debugging

Individual microservices can be built and tested independently.

### Maven Build

```bash
mvn clean install
```

### Check Running Containers

```bash
docker ps
```

### Inspect Container Logs

```bash
docker logs -f <container-name>
```

### Inspect Kafka and Database Containers

```bash
docker ps -a
```

These commands help troubleshoot:

- Application startup failures.
- Database connectivity issues.
- Docker networking problems.
- Kafka connectivity.
- gRPC communication errors.
- Maven dependency and compilation issues.

---

## 🔮 Future Improvements

Potential areas for further development include:

- Comprehensive automated unit and integration testing.
- Distributed tracing and centralized logging.
- Metrics and monitoring with Prometheus and Grafana.
- CI/CD automation using GitHub Actions.
- Kubernetes-based deployment and orchestration.
- Improved service health checks and resilience.
- API documentation and OpenAPI integration.
- Advanced authentication and role-based authorization.
- Cloud deployment and infrastructure automation.

---

## 👨‍💻 Author

**Gautam Parmar**

Full Stack Developer | MSc Artificial Intelligence

I am interested in backend engineering, distributed systems, scalable application architecture, and building practical software products.

- **GitHub:** [@gautam-parmar-ai](https://github.com/gautam-parmar-ai)
- **LinkedIn:** [Gautam Parmar](https://linkedin.com/in/gautam-parmar)
- **Portfolio:** [gautam-parmar-portfolio.vercel.app](https://gautam-parmar-portfolio.vercel.app/)
- **Email:** gparmar54linkedin@gmail.com

If you find this project interesting, consider giving the repository a ⭐.

---

## 🔎 Technical Keywords

Java, Spring Boot, Spring Framework, Spring Data JPA, Hibernate, Microservices Architecture, Distributed Systems, Backend Development, REST API Development, API Gateway, Spring Cloud Gateway, gRPC, Protocol Buffers, Protobuf, Apache Kafka, Event-Driven Architecture, Asynchronous Messaging, Synchronous Communication, PostgreSQL, Relational Database, Docker, Docker Compose, Containerization, Apache Maven, Maven Build Lifecycle, DTO Pattern, Repository Pattern, Service Layer Architecture, Inter-Service Communication, Healthcare Backend, Enterprise Backend Development, Cloud-Native Applications.

---

**Built by Gautam Parmar**
