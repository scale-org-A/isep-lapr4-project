#### Event Storming
###### Events / Domain Events
- Customer Management:
  - CustomerRegistered
  - CustomerStatusChanged 
  - CustomerRepresentativeAdded 
  - CustomerRepresentativeEdited 
  - CustomerRepresentativeDisabled 
- User Management:
  - UserRegistered 
  - UserEnabled 
  - UserDisabled
- Drone Management:
  - DroneModelCreated 
  - DroneAddedToInventory 
  - DroneRemovedFromInventory
- Figure Management:
  - FigureAddedToCatalog 
  - FigureDecommissioned 
  - FigureValidated 
  - FigureSimulationStarted 
  - FigureSimulationCompleted 
  - CollisionDetected
- Show Management:
  - ShowRequestCreated 
  - ShowProposalCreated 
  - FigureAddedToShowProposal 
  - DroneAddedToShowProposal 
  - SimulationVideoAddedToProposal 
  - ProposalSentToCustomer 
  - ProposalAcceptedByCustomer 
  - ProposalRejectedByCustomer 
  - ShowScheduled
- DSL & Code Generation:
  - DSLPluginDeployed 
  - DroneLanguagePluginDeployed 
  - ShowCodeGenerated 
  - DroneCodeGenerated 
  - DroneCodeValidated
#### Actors/Role
- Administrator 
- CRM Manager 
- CRM Collaborator 
- Show Designer 
- Drone Tech 
- Customer
#### Aggregates
- User 
- Customer 
- CustomerRepresentative 
- DroneModel 
- Drone 
- Figure 
- FigureCatalog 
- ShowRequest (Can be wrong)
- ShowProposal (Can be wrong)
- Show 
- DSLPlugin 
- DroneLanguagePlugin 
- Simulation
#### Policies
- Only CRM Managers can register clients in the system and change their status
- A client will have status (Deleted, Infringement, Created, Regular, VIP)
- "VIP" clients have priority over "Regular" clients
- CRM collaborators can only submit show requests for active clients
- A figure can be public or exclusive to a specific customer
- Figures must be validated before being added to the catalog
- Shows must be simulated to check for drone collisions before being approved
- A proposal must be validated using the correct plugin before being sent to a customer
- Two drones cannot be in the same elemental volume at the same time
#### External Systems
- Email Notification System 
- Video Preview System
#### Value Streams
Customer Registration Flow:
- RegisterCustomer → CustomerRegistered → AddCustomerRepresentative → CustomerRepresentativeAdded
Show Request Flow:
- CreateShowRequest → ShowRequestCreated → CreateShowProposal → ShowProposalCreated → AddFigureToProposal → FigureAddedToShowProposal → AddDroneToProposal → DroneAddedToShowProposal → SendProposalToCustomer → ProposalSentToCustomer → MarkProposalAsAccepted → ProposalAcceptedByCustomer → ScheduleShow → ShowScheduled
Figure Creation and Validation Flow:
- AddFigureToCatalog → FigureAddedToCatalog → ValidateFigureSyntax → FigureValidated → StartFigureSimulation → FigureSimulationStarted → CollisionDetected/FigureSimulationCompleted → GenerateSimulationReport
Drone Code Generation Flow:
- DeployDSLPlugin → DSLPluginDeployed → DeployDroneLanguagePlugin → DroneLanguagePluginDeployed → GenerateShowCode → ShowCodeGenerated → GenerateDroneCode → DroneCodeGenerated → ValidateDroneCode → DroneCodeValidated

#### Hotspots / Questions
- How to optimize collision detection for large shows with hundreds of drones? 
- How to distribute the simulation across multiple servers for very large airshows? 
- What happens when a drone moves from one simulation area to another? 
- How to manage exclusivity periods for custom figures? 
- How to handle the transition from figure DSL to drone-specific code?