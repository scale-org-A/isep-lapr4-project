US315 - Add Video of Simulation to the Proposal
==============================
# Design

## Rationale

The design for this user story follows a modular approach with clear separation of concerns. It enables CRM Collaborators to upload simulation videos to show proposals, providing customers with a visual preview of the drone show.

The system validates video files to ensure they meet the required format (MP4, WebM) and size constraints (under 100MB). It also generates a secure link for each video that can be included in the proposal document and accessed by authorized users.

## Sequence Diagram

The sequence diagram illustrates the process of adding a video to a show proposal. It shows how a CRM Collaborator selects a proposal, uploads a video file, and how the system processes, validates, and stores the video, generating a secure link for access.

![us315-sequence-diagram.png](png/us315-sequence-diagram.png)

## Class Diagram

The class diagram shows the key classes and their relationships involved in adding a simulation video to a show proposal. It includes domain entities like ShowProposal and SimulationVideo, as well as the services, repositories, and UI components that support this functionality.

![us315-class-diagram.png](png/us315-class-diagram.png)

## Design Patterns

- **Builder Pattern**: Used to construct the SimulationVideo object step by step, ensuring all required properties are set.
- **Repository Pattern**: Used for data access abstraction, allowing for different implementations of data storage.
- **Service Layer Pattern**: Encapsulates business logic in service classes, separating it from controllers and repositories.
- **Strategy Pattern**: The FileStorageService can be implemented with different storage strategies (local file system, cloud storage, etc.).