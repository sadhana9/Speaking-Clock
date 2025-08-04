# Speaking Clock

## Description
This is a Java 8 Spring Boot microservice that converts time into words.

## Build & Run
```bash
mvn clean install
mvn spring-boot:run
```

## API Endpoints
- **GET** `/api/time/current` → Current time in words
- **GET** `/api/time/convert?time=HH:mm` → Convert given time to words

## Special cases
- `00:00` → "It's Midnight"
- `12:00` → "It's Midday"

## Swagger
Visit: `http://localhost:8080/swagger-ui.html`
