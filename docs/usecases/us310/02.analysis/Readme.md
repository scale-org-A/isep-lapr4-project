# US310 - Create Show Proposal

## 2. Analysis

### 2.1. Relevant Domain Model Excerpt 

![Domain Model](svg/us310-domain-model.svg)

- **ShowProposal**: Represents a proposal for a drone show created by a CRM Collaborator in response to a customer's request.
  - `id`: Unique identifier for the proposal
  - `creationDate`: Date when the proposal was created
  - `status`: Current status of the proposal (Draft, Sent, Accepted, Rejected)
  - `droneModels`: DroneModels value object containing a map of drone models and their quantities
  - `description`: Detailed description of the show

- **DroneModels**: A value object that encapsulates multiple drone models and their quantities for a show proposal.
  - `droneModels`: Map<DroneModel, Quantity> containing drone models as keys and requested quantities as values
  - `addDroneModel(DroneModel, Quantity)`: Method to add a drone model with specified quantity
  - `getTotalQuantity()`: Method to get the total number of drones across all models
  - Validates that requested quantities don't exceed available inventory

- **ShowRequest**: The original request from a customer that the proposal is responding to.
  - `id`: Unique identifier for the request
  - `requestDate`: Date when the request was made
  - `location`: Where the show will take place
  - `desiredDate`: Customer's preferred date for the show
  - `duration`: Expected duration of the show

- **Figure**: A choreographed formation or movement pattern that drones will execute during the show.
  - `id`: Unique identifier for the figure
  - `name`: Name of the figure
  - `description`: Description of what the figure represents
  - `dslCode`: The Domain Specific Language code that describes the figure
  - `version`: Version of the figure
  - `isExclusive`: Whether the figure is exclusive to a specific customer
  - `status`: Active or Inactive status

- **DroneModel**: The specific model of drone that will be used in the show.
  - `id`: Unique identifier for the drone model
  - `name`: Name/designation of the drone model
  - `capabilities`: Technical capabilities of this drone model
  - `maxFlightTime`: Maximum flight time for this model
  - `amountInInventory`: Current quantity available in inventory

- **Quantity**: A value object representing the quantity of a specific drone model.
  - `quantity`: Integer value representing the amount
  - Validates that quantity is positive and doesn't exceed inventory limits

- **ProposalTemplate**: A predefined template used for formatting the show proposal document.
  - `id`: Unique identifier for the template
  - `name`: Name of the template
  - `format`: Format of the document (PDF, DOCX, etc.)
  - `content`: Template content with placeholders

- **CRMCollaborator**: The user responsible for creating and managing show proposals.
  - `id`: Unique identifier for the collaborator
  - `name`: Name of the collaborator
  - `email`: Email address of the collaborator

### 2.2 Associations:

- **creates**: A CRMCollaborator creates a ShowProposal in response to a customer's request.

- **basedOn**: A ShowProposal is based on a ShowRequest from a customer.

- **includes**: A ShowProposal includes multiple Figures that will be performed during the show.

- **uses**: A ShowProposal uses specific DroneModels for the show execution.

- **followsTemplate**: A ShowProposal follows a specific ProposalTemplate for its formatting and presentation.

- **assignedTo**: A ShowRequest is assigned to a CRMCollaborator who will handle it.

### 2.3. Other Relevant Domain Concepts

- The show proposal creation process is the first step in responding to a customer's request for a drone show.
- All figures in a show must use all drones, as specified in the requirements.
- The proposal must follow a predefined template, which will be configured by the CRM Manager.
- The proposal will eventually include a video simulation of the show (handled in US315).
- The proposal will need to be sent to the customer for approval (handled in US316).
