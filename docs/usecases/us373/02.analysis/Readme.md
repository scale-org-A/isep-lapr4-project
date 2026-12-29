# US373 - Get Show Info

## 2. Analysis

### 2.1. Relevant Domain Model Excerpt 

![Domain Model](svg/us373-domain-model.svg)

- **Show**: Represents a scheduled or past drone show event.
  - `id`: Unique identifier for the show
  - `date`: Date when the show is scheduled to take place
  - `time`: Time when the show is scheduled to start
  - `location`: Physical location where the show will be performed
  - `status`: Current status of the show (Scheduled, Completed, Cancelled)
  - `duration`: Total duration of the show in minutes

- **Customer**: The client who has requested and approved the show.
  - `id`: Unique identifier for the customer
  - `name`: Name of the customer (company or organization)
  - `vatNumber`: European VAT number of the customer
  - `status`: Status of the customer (Active, Inactive, VIP, etc.)

- **CustomerRepresentative**: A person who represents the customer and has access to show information.
  - `id`: Unique identifier for the representative
  - `name`: Name of the representative
  - `email`: Email address of the representative
  - `position`: Position or role within the customer's organization
  - `status`: Status of the representative (Active, Inactive)

- **ShowProposal**: The accepted proposal that led to the show being scheduled.
  - `id`: Unique identifier for the proposal
  - `creationDate`: Date when the proposal was created
  - `acceptanceDate`: Date when the proposal was accepted by the customer
  - `totalDrones`: Number of drones used in the show

- **Figure**: A choreographed formation or movement pattern included in the show.
  - `id`: Unique identifier for the figure
  - `name`: Name of the figure
  - `description`: Description of what the figure represents
  - `duration`: Duration of the figure in seconds
  - `position`: Position of the figure in the show sequence

- **DroneModel**: The specific model of drone used in the show.
  - `id`: Unique identifier for the drone model
  - `name`: Name/designation of the drone model
  - `capabilities`: Technical capabilities of this drone model

- **SimulationVideo**: A video showing a simulation of the show.
  - `id`: Unique identifier for the video
  - `secureLink`: A secure link to access the video

### 2.2 Associations:

- **views**: A CustomerRepresentative views Show details.

- **represents**: A CustomerRepresentative represents a Customer.

- **owns**: A Customer owns a Show after accepting a proposal.

- **basedOn**: A Show is based on an accepted ShowProposal.

- **includes**: A Show includes multiple Figures in a specific sequence.

- **uses**: A Show uses specific DroneModels for execution.

- **hasPreview**: A Show has a SimulationVideo that demonstrates what the show will look like.

### 2.3. Other Relevant Domain Concepts

- The customer representative must be able to view details of both scheduled (future) and past shows.
- The system must validate that the customer representative has permission to access the show information.
- The show information includes basic details (date, time, location, status), technical specifications (drone models, number of drones), content details (figures, sequence, duration), and associated media (simulation video).
- The customer representative should be able to access the simulation video of the show through a secure link.
