# US315 - Add Video of Simulation to the Proposal

## 2. Analysis

### 2.1. Relevant Domain Model Excerpt 

![Domain Model](svg/us315-domain-model.svg)

- **ShowProposal**: Represents a proposal for a drone show created by a CRM Collaborator in response to a customer's request.
  - `id`: Unique identifier for the proposal
  - `creationDate`: Date when the proposal was created
  - `status`: Current status of the proposal (Draft, Sent, Accepted, Rejected)
  - `droneModels`: DroneModels value object containing the selected drone models and their quantities
  - `description`: Detailed description of the show
  - `simulationVideo`: Reference to the uploaded simulation video file

- **SimulationVideo**: Represents a video file of the simulated show that will be added to the proposal.
  - `id`: Unique identifier for the video
  - `fileName`: Name of the video file
  - `fileSize`: Size of the video file in bytes
  - `fileFormat`: Format of the video (MP4, WebM, etc.)
  - `uploadDate`: Date when the video was uploaded
  - `description`: Optional description or notes about the video
  - `secureLink`: A unique, secure link to access the video

- **CRMCollaborator**: The user responsible for uploading the simulation video to the proposal.
  - `id`: Unique identifier for the collaborator
  - `name`: Name of the collaborator
  - `email`: Email address of the collaborator

### 2.2 Associations:

- **uploads**: A CRMCollaborator uploads a SimulationVideo to a ShowProposal.

- **contains**: A ShowProposal contains a SimulationVideo that demonstrates the simulated show.

### 2.3. Other Relevant Domain Concepts

- The simulation video provides a visual preview of how the drone show will look when executed.
- The video must be in a web-compatible format (MP4, WebM) to ensure it can be easily viewed by customers.
- The video file size should not exceed 100MB to ensure reasonable loading times.
- Each proposal can have only one simulation video, as specified in the client clarifications.
- The system must generate a secure link to the video that can be included in the proposal document.
- The video must be stored securely and be accessible only to authorized users.
