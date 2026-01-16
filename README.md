# Spring Boot API Versioning Demo
This project demonstrates multiple strategies for API versioning in Spring Boot using path segments, query parameters, and headers.
The configuration is powered by custom Spring MVC API versioning properties.

## Project Structure
- src/main/java/com/demo/apiversioning/controller/MessageController.java
- src/main/resources/application.yml

## Features
- Path Segment Versioning – /api/message/{version}
- Query Parameter Versioning – /api/message?version={version}
- Header Versioning – X-API-Version: {version}
- Centralized configuration through application.yml
- Easy to extend and plug into any REST API application

## API Endpoints
### 1 Versioning via Path Segment
- Recommended for public APIs.
    - GET /api/message/1
    - GET /api/message/2

### 2 Versioning via Query Parameter
- Good for prototyping and MVPs.
    - GET /api/message?version=1
    - GET /api/message?version=2

### 3 Versioning via Header
- Recommended for internal APIs (clean URLs).
    - GET /api/message
      - Header: X-API-Version: 1
    - GET /api/message
      - Header: X-API-Version: 2

## Technologies
- Java 21+
- Spring Boot 4.x
- Maven
- Custom API Versioning Resolver

```bash
git https://github.com/PrashantaPH/spring-api-versioning-demo.git
cd spring-api-versioning-demo
mvn spring-boot:run