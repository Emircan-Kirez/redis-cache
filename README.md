# Redis Cache Spring Boot Example

This project demonstrates how to use Redis as a caching solution in a Spring Boot application. It provides a simple REST API to manage `Person` entities, leveraging Redis for fast and efficient data retrieval.

## Features
- Spring Boot REST API for CRUD operations on Person entities
- Redis integration for caching
- Example configuration for Redis
- Simple repository, service, and controller layers

## Technologies Used
- Java 17+
- Spring Boot
- Spring Data Redis
- Redis
- Maven

## Getting Started

### Prerequisites
- Java 17 or higher
- Maven
- Docker (optional, for running Redis via Docker Compose)

### Setup & Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/Emircan-Kirez/redis-cache.git
   cd redis-cache
   ```

2. **Start Containers using Docker Compose**
   ```bash
   docker compose up -d
   ```

3. **Build and run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **Access the API**
   The application will start on `http://localhost:8080`.

## API Endpoints

- `GET /persons` - List all persons
- `GET /persons/{id}` - Get person by ID
- `POST /persons` - Create a new person
- `PUT /persons/{id}` - Update a person
- `DELETE /persons/{id}` - Delete a person

## Configuration
Redis connection settings can be adjusted in `src/main/resources/application.yml`.

## Notes
> - The `init.sql` file is used to create the required database tables automatically when the application starts.
> - For demonstration and testing purposes, this project directly uses and returns entity objects in API responses. In real-world applications, it is recommended to use Data Transfer Objects (DTOs) instead of exposing entities directly.


