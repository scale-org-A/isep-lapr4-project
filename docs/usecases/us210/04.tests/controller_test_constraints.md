# Technical Document: Constraints on Controller Layer Testing for Authentication and Authorization

## Introduction

This technical document explains the challenges encountered when attempting to implement tests for the controller layer in the Authentication and Authorization components of the SHODrone application. The document outlines the architectural constraints around authentication services, provides a detailed explanation of the circular dependency problem, and offers recommendations for alternative testing approaches specific to authentication controllers.

## Authentication and Authorization Architecture Overview

The Authentication and Authorization components in SHODrone follow a layered architecture:

1. **Domain Layer**: Contains user entities, role definitions, and password policies
2. **Repository Layer**: Defines user repository interfaces for persistence
3. **Application Layer**: Houses authentication and user management services
4. **Controller Layer**: Handles login, user registration, and permission checks
5. **Infrastructure Layer**: Implements user repositories and encryption mechanisms

These authentication components are organized across multiple Maven modules:

- `shodrone.core`: Contains user domain entities, repository interfaces, and authentication services
- `shodrone.core.app.infrastructure`: Implements user persistence with JPA repositories
- `shodrone.core.bootstrappers`: Initializes the authentication system with default users and roles

## The Circular Dependency Problem in Authentication Testing

### Problem Statement

Testing authentication controllers in isolation presents a significant challenge due to circular dependencies between the core and infrastructure modules. Authentication controllers require initialized user services and the authentication registry, which in turn depend on configured user repositories.

### Detailed Analysis for Authentication Components

The root cause of the circular dependency issue in authentication testing lies in the Maven module dependencies:

1. Authentication controllers belong to the `shodrone.core` module
2. Controllers depend on `AuthzRegistry` and `UserManagementService` defined in the core module
3. These services depend on user repositories defined in the core module
4. User repository implementation is in the `shodrone.core.app.infrastructure` module
5. The infrastructure module depends on the core module for user domain entities

This creates a circular dependency path specifically for authentication components:
```
shodrone.core (AuthController) -> shodrone.core.app.infrastructure (JpaUserRepository) -> shodrone.core (User domain)
```

When attempting to test authentication controllers, this circular dependency manifests as follows:

1. Authentication tests need to configure the `AuthzRegistry` with user repository implementations
2. User repository implementations are in the infrastructure module
3. To use the infrastructure module in the test, the core module would need to depend on it
4. This dependency would create a circular reference, making it impossible to compile the project

### Specific Authentication Example

The `UserManagementServiceTest` implementation for authentication faced this issue. The test requires:

```java
AuthzRegistry.configure(
    PersistenceContext.repositories().users(),  // JPA implementation in infrastructure module
    new NonCustomersPasswordPolicy(),
    new PlainTextEncoder()
);
```

This configuration fails because:
- `PersistenceContext.repositories().users()` references `JpaRepositoryFactory` from the infrastructure module
- The authentication components in the core module cannot directly reference infrastructure classes without creating a circular dependency

## Solution Approach for Authentication Testing

### In-Memory User Repository Implementation

To overcome the circular dependency issue in authentication testing, we implemented tests using the framework's built-in in-memory user repositories instead of the JPA implementations:

```java
@BeforeAll
static void setupClass() {
    userRepository = new InMemoryUserRepository();
    passwordPolicy = new NonCustomersPasswordPolicy();
    passwordEncoder = new PlainTextEncoder();
    
    // Configure AuthzRegistry with in-memory implementations
    AuthzRegistry.configure(userRepository, passwordPolicy, passwordEncoder);
}
```

This approach allows testing the authentication services in isolation without introducing a dependency on the infrastructure module.

### Benefits of the In-Memory Approach for Authentication

1. **No Circular Dependencies**: By using in-memory implementations, we avoid referencing infrastructure classes
2. **Fast Execution**: Authentication tests run without database overhead
3. **Isolation**: Authentication services are tested independently of persistence implementation details
4. **No POM Modification**: The authentication architecture remains intact

### Limitations for Authentication Testing

While the in-memory approach resolves the circular dependency issue for authentication testing, it has limitations:

1. It does not verify the integration between authentication services and actual JPA repositories
2. Some behaviors specific to database implementations (like unique username constraints) are not covered
3. These tests focus on service behavior rather than end-to-end authentication controller functionality

## Recommendations for Authentication Controller Testing

### Approach 1: End-to-End Authentication Tests

For testing authentication controllers, consider implementing end-to-end integration tests in a separate module that depends on both core and infrastructure modules. This avoids circular dependencies while providing comprehensive testing of login, registration, and authorization flows.

### Approach 2: Spring Security Test Framework

If using Spring Security, utilize the Spring Security Test framework which provides mechanisms to mock authentication and authorization dependencies without circular dependencies.

### Approach 3: Authentication Controller Refactoring

Consider restructuring the application to move authentication controllers to a separate module that depends on both core and infrastructure, eliminating the circular dependency path.

## Conclusion

The circular dependency between core and infrastructure modules presents a significant challenge for authentication controller testing. By understanding the architectural constraints and implementing alternative testing strategies such as in-memory user repositories, we can achieve effective test coverage of authentication services while maintaining the integrity of the application architecture.

While authentication controllers themselves remain challenging to test in isolation, service-level testing with in-memory repositories provides substantial validation of the application's authentication and authorization logic, verifying user creation, role assignment, authentication, and authorization checks. 