# Spring Boot WAR Example

A simple Spring Boot application packaged as a WAR file, demonstrating how to create a deployable WAR file that can be deployed on top of an application server.

## Project Overview

This project shows how to:
- Configure a Spring Boot application to be packaged as a WAR file
- Set up a Spring Boot application that can be deployed to an external servlet container
- Create a simple REST API endpoint

## Technologies

- Java 8
- Spring Boot 1.3.8.RELEASE
- Maven
- JBoss EAP 7

## Project Structure

```
spring-boot-1-war/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── edw/
│                   ├── Main.java                  # Application entry point
│                   └── controller/
│                       └── HelloController.java   # REST controller
├── pom.xml                                        # Maven configuration
└── readme.md                                      # This file
```

## Key Components

### Main Application Class

The `Main` class serves as the entry point for the application. It extends `SpringBootServletInitializer` to support WAR deployment and also includes a standard `main` method for standalone execution.

### REST Controller

The `HelloController` class defines a simple REST endpoint that returns "hello world" when the root path is accessed.

## Building the Application

To build the application, run:

```bash
mvn clean package
```

This will create a WAR file in the `target` directory.

## API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/`      | GET    | Returns "hello world" |

## Dependencies

- `spring-boot-starter-web`: Provides web-related features including RESTful applications
- `slf4j-api`: Simple Logging Facade for Java (provided scope)
- `spring-boot-starter-tomcat`: Embedded Tomcat for standalone execution (provided scope)

## Author

Muhammad Edwin (edwin at redhat dot com)