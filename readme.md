# Currency Conversion Microservices System

## Project Overview
This project demonstrates a scalable, cloud-native microservices architecture designed for currency conversion operations. It is built using Java and Spring Boot, containerized with Docker, and orchestrated using Kubernetes to ensure high availability and horizontal scalability.

The system transitions away from monolithic architecture, utilizing a distributed approach where independent services communicate via REST APIs, managed by a centralized API Gateway and Service Registry.

## System Architecture

The architecture consists of loosely coupled services that collaborate to process currency conversion requests.

![System Architecture Diagram](./images/architecture-diagram.png)

### Core Components

1.  **Currency Exchange Service:**
    * The backend service responsible for managing exchange rates.
    * Connects to a MySQL database to persist and retrieve currency exchange values (e.g., USD to INR).
    * Serves as the data authority for conversion logic.

2.  **Currency Conversion Service:**
    * Acts as an orchestrator that consumes data from the Currency Exchange Service.
    * Performs the final calculation logic based on the retrieved exchange rates and requested quantities.
    * Utilizes Feign Client for declarative REST communication.

3.  **Netflix Eureka Naming Server (Service Discovery):**
    * Functions as the Service Registry.
    * All microservices register themselves with Eureka upon startup.
    * Enables dynamic service discovery, allowing microservices to locate each other without hardcoded hostnames or ports.

4.  **API Gateway:**
    * The single entry point for all external client traffic.
    * Handles routing to specific microservices based on request paths.
    * Implements cross-cutting concerns such as logging, authentication, and global filtering.

5.  **Resilience4j (Fault Tolerance):**
    * Integrated within the services to handle failure scenarios gracefully.
    * Implements the Circuit Breaker pattern to prevent cascading failures across the system.

## Infrastructure and Orchestration

The application is fully containerized and deployed on a Kubernetes cluster.

* **Docker:** Each microservice is packaged into a lightweight, portable Docker container.
* **Kubernetes:** manages the deployment, scaling, and networking of the containers.
* **Horizontal Pod Autoscaling (HPA):** Configured to automatically increase or decrease the number of pods based on CPU utilization or traffic load, ensuring optimal resource usage and performance under load.
* **Centralized Configuration:** Kubernetes ConfigMaps and Secrets are used to manage environment-specific configurations (such as Database credentials) externally.

## Technology Stack

* **Language:** Java 17
* **Framework:** Spring Boot 4.0
* **Cloud Framework:** Spring Cloud (Gateway, Netflix Eureka, OpenFeign)
* **Database:** MySQL
* **Resiliency:** Resilience4j
* **Containerization:** Docker
* **Orchestration:** Kubernetes (K8s)
* **Build Tool:** Maven
