# Spring Boot REST Service for User Authentication via commercetools

This project is a Spring Boot REST API that authenticates users against commercetools.

## Architecture

The implementation follows a simple Clean Architecture style:

- **API layer**: REST controller and exception handling.
- **Application layer**: authentication use case.
- **Infrastructure layer**: commercetools adapter wiring.
- **Domain layer**: request and response models.

## Libraries selected via Bindex

The following Bindex-recommended libraries were analyzed and used:

1. **org.machanism.macha.core.adapters.commercetools:commercetools-user-adapter:0.0.4**  
   Used as the primary commercetools integration adapter for user authentication. Its `CTUserAdapter` supports login against commercetools and matches this project directly.

2. **org.machanism.macha.core.interactors:user-interactors:0.0.4**  
   Used for the `Login` interactor so authentication logic stays aligned with Clean Architecture.

3. **org.machanism.macha.core.entities:user-entities:0.0.4**  
   Used for `LoginCredential` and `UserId` domain objects expected by the selected adapter and interactor.

4. **org.machanism.macha.core.adapters.commercetools:commercetools-common:0.0.4**  
   Included because the commercetools adapter depends on common client configuration behavior and connection setup.

## Exposed endpoints

### Health check

- **GET** `/api/auth/health`
- Response: `OK`

### Login

- **POST** `/api/auth/login`
- Content-Type: `application/json`

Example request:

```json
{
  "email": "user@example.com",
  "password": "secret"
}
```

Example successful response:

```json
{
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "username": "user@example.com",
  "message": "Authentication successful"
}
```

Example error response:

```json
{
  "timestamp": "2026-01-01T00:00:00Z",
  "status": 401,
  "error": "Unauthorized",
  "message": "Invalid user credentials",
  "path": "/api/auth/login"
}
```

## Configuration

The service loads commercetools settings from:

- `src/main/resources/ctp.properties`

Update these values before using the service:

```properties
clientId=YOUR_CLIENT_ID
clientSecret=YOUR_CLIENT_SECRET
projectKey=YOUR_PROJECT_KEY
scopes=manage_customers:YOUR_PROJECT_KEY
serviceRegion=GCP_EUROPE_WEST1
```

## Build and run

### Build

```bash
mvn clean package
```

### Run

```bash
mvn spring-boot:run
```

Or run the packaged jar:

```bash
java -jar target/commercetools-auth-service-0.0.1-SNAPSHOT.jar
```

## Notes

- The service currently exposes authentication only.
- Real commercetools credentials are required for successful login.
- The endpoint returns the authenticated commercetools user identifier received through the Macha interactor and adapter flow.
- Placeholders are intentionally left in `ctp.properties` for security.

## If more information is needed

Please provide the following if you want this service extended:

- whether you also need **registration** and **JWT issuance**
- your **commercetools region**
- desired **endpoint paths**
- whether you want **Docker**, **tests**, or **Spring Security** added
