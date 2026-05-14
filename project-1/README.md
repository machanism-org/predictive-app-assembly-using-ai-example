# Commercetools Authentication Service

Spring Boot REST service for user authentication and registration via commercetools.

## Architecture

This project follows a lightweight Clean Architecture style:

- **API layer**: Spring MVC controllers and DTOs
- **Use-case layer**: reused from `org.machanism.macha.core.interactors:user-interactors`
- **Adapter layer**: reused from `org.machanism.macha.core.adapters.commercetools:commercetools-user-adapter`
- **Configuration layer**: Spring Boot properties mapped to commercetools adapter configuration

## Bindex-selected libraries used

Based on Bindex recommendations, the implementation reuses these libraries instead of rebuilding authentication logic from scratch:

1. `org.machanism.macha.core.adapters.commercetools:commercetools-user-adapter:0.0.4`
   - Provides `CTUserAdapter`
   - Supports registration, login, and user lookup against commercetools
2. `org.machanism.macha.core.interactors:user-interactors:0.0.4`
   - Provides `Login`, `UserRegister`, and `UserLookup` use cases
3. `org.machanism.macha.core.adapters.commercetools:commercetools-common:0.0.4`
   - Used transitively by the commercetools adapter for API client creation

## Features

- Register a commercetools customer
- Authenticate a commercetools customer
- Retrieve user details by UUID
- Request validation and API error handling
- Externalized commercetools configuration
- Actuator health/info endpoints

## Endpoints

### 1. Register user

`POST /api/auth/register`

Example request:

```json
{
  "email": "john@example.com",
  "password": "Secret123!",
  "firstName": "John",
  "lastName": "Doe",
  "address": {
    "address1": "Street 1",
    "address2": "Apt 2",
    "city": "Berlin",
    "state": "Berlin",
    "postalCode": "10115",
    "country": "DE",
    "phoneNumber": "+49123456789"
  }
}
```

### 2. Login user

`POST /api/auth/login`

Example request:

```json
{
  "email": "john@example.com",
  "password": "Secret123!"
}
```

Example response:

```json
{
  "id": "<user-uuid>",
  "key": null
}
```

### 3. Get user by id

`GET /api/auth/users/{id}`

## Configuration

Set these environment variables before running:

- `CTP_CLIENT_ID`
- `CTP_CLIENT_SECRET`
- `CTP_PROJECT_KEY`
- `CTP_SCOPES`
- `CTP_SERVICE_REGION` (optional, default: `GCP_EUROPE_WEST1`)
- `CTP_AUTO_VERIFY_EMAIL` (optional, default: `false`)

Example PowerShell:

```powershell
$env:CTP_CLIENT_ID="your-client-id"
$env:CTP_CLIENT_SECRET="your-client-secret"
$env:CTP_PROJECT_KEY="your-project-key"
$env:CTP_SCOPES="manage_project:your-project-key"
mvn spring-boot:run
```

## Build

```bash
mvn clean package
```

## Notes

- The service depends on valid commercetools credentials and scopes.
- Registration/login behavior is delegated to the selected commercetools adapter library.
- If your commercetools project requires different scopes or region settings, update the environment variables accordingly.

## Next information needed from you

To test this service end-to-end, I still need:

1. commercetools `clientId`
2. commercetools `clientSecret`
3. commercetools `projectKey`
4. commercetools `scopes`
5. optionally the service region if not `GCP_EUROPE_WEST1`
