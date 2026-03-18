# Foro Hub API

## Overview
Foro Hub is a RESTful backend application built with Spring Boot that allows users to create, manage, and interact with discussion topics and replies. The project focuses on building a secure and structured API with proper authentication, validation, and separation of concerns.

## Tech Stack
- Java
- Spring Boot
- Spring Security
- JPA / Hibernate
- MySQL
- Maven

## Features
- User authentication and authorization using Spring Security
- CRUD operations for topics and replies
- Input validation and error handling
- Structured REST API design
- Database integration with JPA/Hibernate

## Architecture
The application follows a layered architecture:

- Controller → Handles HTTP requests and responses  
- Service → Contains business logic  
- Repository → Manages data persistence  

This separation improves maintainability, scalability, and testability.

## API Endpoints

### Topics
- GET /topics → Retrieve all topics  
- POST /topics → Create a new topic
- POST /login → user authorization using token
- PUT /topics/{id} → update a topic
- DELETE /topics/{id} → Delete a topic  

## Example Request

POST /topics

```json
{
	"title" : "Migration Error",
	"message" : "When application is started, an error comes up indicating that migrations have failed validation.",
	"userId" : "1",
	"course" : {"name": "Java 17", "category": "JAVA" },
  "creationDate": "2025-08-17T10:00:00"
}
```

## How to Run
1. Clone the repository
2. Configure MySQL database in application.properties
3. Run Spring Boot application using maven:
```json
mvn spring-boot:run
```
4. Access the API using Postman or any HTTP client
