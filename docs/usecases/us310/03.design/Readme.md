US310 - Create Show Proposal
==============================
# Design

## Rationale

The design for this user story follows the principles of Clean Architecture with a clear separation of concerns between the UI, controllers, services, and domain layers. The system uses a Builder pattern to construct the ShowProposal entity, ensuring all required properties are set correctly.

Key requirements addressed in this design:
1. The show proposal includes multiple drone models with specified quantities (using the DroneModels value object)
2. The system validates that requested drone quantities don't exceed available inventory
3. The show proposal must follow a predefined template

The DroneModels value object encapsulates the complexity of managing multiple drone models and their quantities, providing validation to ensure inventory constraints are respected. The authorization service ensures that only CRM Collaborators can create show proposals, maintaining proper access control. The design also incorporates repositories for data persistence and services for business logic, promoting maintainability and testability.

## Sequence Diagram

The sequence diagram illustrates the interaction flow when a CRM Collaborator creates a new show proposal. It shows how the user selects a show request and template, selects multiple drone models with specific quantities, and how the system validates inventory availability and processes this information to create a new proposal that follows the predefined template. The DroneModels value object handles the validation of quantities against available inventory.

![us310-sequence-diagram.png](png/us310-sequence-diagram.png)

## Class Diagram

The class diagram shows the key classes and their relationships involved in creating a show proposal. It includes domain entities like ShowProposal, ShowRequest, and ProposalTemplate, the DroneModels value object for handling multiple drone model selections, as well as the services, repositories, and UI components that support this functionality.

![us310-class-diagram.png](png/us310-class-diagram.png)

## Design Patterns

- **Builder Pattern**: Used to construct the ShowProposal object step by step, ensuring all required properties are set.
- **Value Object Pattern**: The DroneModels class encapsulates the logic for managing multiple drone models and quantities while maintaining data integrity.
- **Repository Pattern**: Used for data access abstraction, allowing for different implementations of data storage.
- **Service Layer Pattern**: Encapsulates business logic in service classes, separating it from controllers and repositories.
- **MVC Pattern**: Separates the application into Model (domain entities), View (UI), and Controller components.