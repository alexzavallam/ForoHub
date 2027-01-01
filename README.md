# ForoHub API

REST API developed for the Oracle Next Education / Alura Foro Hub challenge. The application manages discussion topics and uses authentication to protect topic operations.

## Technology

- Java 17
- Spring Boot
- Spring Security
- JWT
- MySQL
- Maven

## Main routes

| Method | Route | Purpose |
|---|---|---|
| POST | `/auth/login` | Authenticate and obtain a token |
| GET | `/topicos` | List topics |
| POST | `/topicos` | Create a topic |
| GET | `/topicos/{id}` | Retrieve a topic |
| PUT | `/topicos/{id}` | Update a topic |
| DELETE | `/topicos/{id}` | Delete a topic |

## Run locally

1. Install Java 17 and Maven.
2. Configure the database connection and any required secrets in your local environment.
3. From the directory containing `pom.xml`, run:

```bash
mvn spring-boot:run
```

Do not commit database passwords, JWT signing keys or other credentials.

## Project status

Challenge project. Consult the source configuration and API responses for the exact current behavior; this README describes the intended API surface, not a claim of production readiness.

## Author

Alex Zavalla — https://github.com/alexzavallam
