# SkyHire REST API

SkyHire is a REST API built with Java and Spring Boot for a drone rental platform. It provides backend functionality for managing drone rental operations through structured RESTful endpoints.

The project demonstrates backend development, database integration, API design, security and application deployment.

## Live Application

| Resource | Link |
|---|---|
| Deployed API | [SkyHire API](https://skyhire-api.onrender.com) |
| API Documentation | [Swagger UI](https://skyhire-api.onrender.com/swagger-ui/index.html) |

## Technologies Used

- Java 21
- Spring Boot 3.4.1
- Spring Data JPA
- Spring Security
- JUnit 5, Mockito
- MySQL
- Maven
- Springdoc OpenAPI (Swagger)
- Docker
- Render

## Features

- RESTful API endpoints for drone rental operations.
- Database integration using Spring Data JPA and MySQL.
- API documentation and endpoint testing through Swagger UI.
- Request validation.
- Backend security using Spring Security.


## API Documentation

The API is documented using Swagger UI and OpenAPI. Developers can explore available endpoints, inspect request parameters, view response structures and test API operations directly through the interface.

[Explore the API Documentation](https://skyhire-api.onrender.com/swagger-ui/index.html)

## Screenshots

### Swagger UI

![SkyHire Swagger Documentation](docs/screenshots/swagger-ui.png)

### API Response

![SkyHire API Response](docs/screenshots/api-response.png)

## Project Structure

```text
SkyHire/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
├── Dockerfile
├── pom.xml
└── README.md
```

## Running Locally

**Prerequisites:** Java 21, Maven and MySQL.

1. Clone the repository:

   ```bash
   git clone https://github.com/tebogo184/SkyHire.git
   ```

2. Configure your MySQL database connection and credentials.

3. Build the application:

   ```bash
   mvn clean install
   ```

4. Run the application:

   ```bash
   mvn spring-boot:run
   ```

## Deployment

The SkyHire API is deployed on Render using Docker.

## Future Improvements

- Expand unit and integration test coverage.
- Implement continuous integration with GitHub Actions.
- Improve application logging and monitoring.
- Further enhance API security and error handling.
