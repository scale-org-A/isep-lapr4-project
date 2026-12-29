US373 - Get Show Info
==============================
# Design

## Rationale

The design for this user story follows a secure and efficient approach that allows Customer Representatives to view detailed information about their shows, including drone models, figures, duration, and other relevant details. The system enforces proper access control to ensure customers can only view their own shows, maintaining data privacy.

The implementation uses a hybrid architecture combining **Spring Boot** for the REST layer with the **EAPLI framework** for domain and persistence layers. This approach leverages Spring's modern web capabilities while maintaining the rich domain model and transaction management provided by EAPLI.

The design separates concerns into distinct layers:
- **REST Layer**: Spring Boot controllers handling HTTP requests
- **Service Layer**: Business logic with Spring services and EAPLI integration
- **DTO Layer**: Comprehensive data transfer objects for API responses
- **Domain Layer**: EAPLI domain entities with rich business logic
- **Repository Layer**: EAPLI repositories with transaction management

## Key Implementation Details

### Architecture Components

1. **ShowInfoResource**: Spring Boot REST controller exposing the `/api/showinfo/{id}` endpoint
2. **ShowInfoService**: Spring service handling business logic and security
3. **ShowProposalMapper**: Converts domain objects to comprehensive DTOs
4. **ShowProposalDTO**: Enhanced DTO with nested objects for complete show information
5. **EAPLI Integration**: Uses PersistenceContext and AuthzRegistry for framework compatibility

### Security and Access Control

- Authentication handled by Spring Security with JWT tokens
- Authorization enforced at service level using EAPLI's AuthorizationService
- Customer representatives can only access proposals belonging to their customer
- Comprehensive access validation before data retrieval

### Data Mapping and DTOs

The system provides comprehensive show information through nested DTOs:
- **Basic Information**: ID, creation date, status, description
- **Technical Specifications**: Drone models with quantities and specifications
- **Show Content**: Figures with positions, codes, names, and descriptions
- **Show Details**: Date, location, duration, customer information
- **Media Support**: Video streaming URLs for frontend playback
- **Additional Data**: Insurance information, template details

### ID Format and Consistency

Throughout the system, proposal IDs use the format `sp.getId().toString()` to ensure consistency between frontend and backend components.

## Sequence Diagram

The sequence diagram illustrates the complete flow from a Customer Representative clicking on a proposal in the frontend to receiving comprehensive show details. It shows the integration between Spring Boot REST layer, Spring services, EAPLI framework components, and the detailed DTO mapping process.

Key aspects:
- Frontend sends HTTP GET request to `/api/showinfo/{id}`
- Service validates authentication and authorization
- Repository lookup with EAPLI transaction handling
- Comprehensive DTO mapping including video streaming URLs
- Secure data return with access control enforcement

![us373-sequence-diagram.png](png/us373-sequence-diagram.png)

## Class Diagram

The class diagram shows the layered architecture with clear separation of concerns:

**CAPP REST Layer**: Spring Boot controllers for HTTP handling
**CAPP Service Layer**: Business logic with Spring services and EAPLI integration
**CAPP DTO Layer**: Comprehensive DTOs with nested objects for complete data transfer
**EAPLI Domain Layer**: Rich domain entities with business logic
**EAPLI Framework**: Authorization, persistence, and transaction management
**EAPLI Repository Layer**: Data access with transaction support

The diagram illustrates how the modern Spring Boot architecture integrates seamlessly with the EAPLI framework while providing comprehensive show information through well-structured DTOs.

![us373-class-diagram.png](png/us373-class-diagram.png)

## Design Patterns

- **Layered Architecture**: Clear separation between REST, service, domain, and persistence layers
- **Repository Pattern**: EAPLI repositories for data access abstraction with transaction management
- **Service Layer Pattern**: Spring services encapsulating business logic while integrating with EAPLI
- **Data Transfer Object (DTO) Pattern**: Comprehensive DTOs with nested objects for complete data transfer
- **Mapper Pattern**: Dedicated mapper for converting domain objects to DTOs with business logic
- **Dependency Injection**: Spring's IoC container managing service dependencies
- **Authorization Pattern**: EAPLI's authorization service controlling access to show details
- **Hybrid Framework Integration**: Combining Spring Boot's modern web capabilities with EAPLI's domain richness

## Technology Stack

- **Spring Boot**: REST controllers, dependency injection, and web layer
- **Spring Security**: Authentication and basic security configuration
- **EAPLI Framework**: Domain entities, repositories, and authorization
- **JPA/Hibernate**: Object-relational mapping through EAPLI
- **Jackson**: JSON serialization/deserialization for DTOs
- **Maven**: Dependency management and build automation

## API Specification

### Endpoint
```
GET /api/showinfo/{id}
```

### Request
- **Path Parameter**: `id` - Show proposal ID in `sp.getId().toString()` format
- **Headers**: `Authorization: Bearer <JWT_TOKEN>`

### Response
```json
{
  "id": "string",
  "requestId": "string",
  "templateId": "string",
  "description": "string",
  "creationDate": "string",
  "status": "string",
  "creatorId": "string",
  "videoPath": "string",
  "videoDescription": "string",
  "totalDrones": "number",
  "droneModels": [
    {
      "id": "string",
      "name": "string",
      "quantity": "number",
      "specifications": "string"
    }
  ],
  "figures": [
    {
      "id": "string",
      "code": "string",
      "name": "string",
      "description": "string",
      "duration": "number",
      "position": "number"
    }
  ],
  "showRequest": {
    "id": "string",
    "showDate": "string",
    "location": "string",
    "duration": "string",
    "customerName": "string"
  },
  "insurance": {
    "amount": "number",
    "currency": "string"
  },
  "template": {
    "id": "string",
    "name": "string",
    "content": "string"
  }
}
```

### Error Responses
- **400 Bad Request**: Invalid proposal ID format
- **401 Unauthorized**: Missing or invalid authentication token
- **403 Forbidden**: User doesn't have access to the requested proposal
- **404 Not Found**: Proposal not found or doesn't exist
- **500 Internal Server Error**: Server-side error during processing