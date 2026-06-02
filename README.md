# UberAuthService

A dedicated Authentication and Authorization microservice built in Java. This service acts as the central security gateway, managing user identities, securing endpoints, and providing token-based access control.

## 📖 Overview
Whenever a user interacts with the system, their request passes through this authentication layer. This service handles the complete user lifecycle for identity management: from registering new users to authenticating existing ones. Upon successful authentication, the user is issued a secure token, which is then used to authorize all subsequent requests.

## ✨ Key Features
* **User Registration:** Securely onboard new users, hash passwords, and store credentials.
* **Authentication (Login):** Verify user identities against the database using their credentials.
* **Token Issuance:** Generate and return a secure, stateless token (like a JWT) to the user upon successful authentication.
* **Authorization Layer (Filters):** Intercept incoming requests to validate the provided token, ensuring the user has the correct permissions before granting access to protected resources.

## 🗂️ Project Structure
The repository is organized following standard Java (Spring Boot) architecture:

* `configurations/` - Security rules, bean definitions, and application settings.
* `controllers/` - REST API endpoints (e.g., `/api/auth/register`, `/api/auth/login`).
* `DTOs/` - Data Transfer Objects for standardizing request and response payloads.
* `filters/` - The core security layer that intercepts requests to validate tokens before they reach the controllers.
* `helpers/` - Utility classes for token generation, password hashing, and validation.
* `repositories/` - Data access layer interfaces for database interactions.
* `services/` - Core business logic handling the registration and authentication workflows.

## 🔄 How the Flow Works

1. **Register:** A user sends their details (email, password, etc.) to the registration endpoint. The service processes this, hashes the password, and saves the new user record in the database.
2. **Authenticate:** The user sends their login credentials. The `services` layer verifies these credentials. 
3. **Receive Token:** Once authenticated, the system generates a secure token and hands it back to the user.
4. **Authorize:** For all future requests to protected routes, the user must attach this token (usually in the `Authorization` header). The application's `filters` intercept the request, validate the token's authenticity, and either allow the request to proceed or reject it with an unauthorized error.
