# US373 - Get Show Info

## 1. Requirements Engineering

### 1.1. User Story Description

As a Customer, I want to get the details of a show (scheduled or in the past), including the drone models, figures, duration, etc.

### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

> **As a Customer, I want to get the details of a show (scheduled or in the past), including the drone models, figures, duration, etc.**

> **A customer may have several representatives/employees interacting with the company, thus a list of these representatives must be stored for each customer. Email (valid company email), name and position will probably be enough for the purpose of the system. The set of active representatives may change over time.**

> **The proposal to be sent is a properly formatted document with the show details and a link to the video of the simulation.**

**From the client clarifications:**

> **Question:** What specific details should be included in the show information display?
>
> **Answer:** The show details should include basic information (date, time, location), technical specifications (drone models used, number of drones), content details (figures used, sequence, duration), and status information (scheduled, completed, cancelled).

> **Question:** Should customers be able to access shows from other customers?
>
> **Answer:** No, customers should only be able to view details of their own shows. The system must enforce proper access control to ensure data privacy.

### 1.3. Acceptance Criteria

* **AC1:** The system must allow a Customer to view detailed information about their scheduled or past shows.
* **AC2:** The show details must include date, time, location, drone models, figures, duration, and status.
* **AC3:** The system must enforce access control to ensure customers can only view their own shows.
* **AC4:** For completed shows, the system should provide access to any available documentation or media (e.g., videos, photos).
* **AC5:** The show information should be presented in a clear, organized format that is easy to understand.
* **AC6:** Historical show data should be retained and accessible indefinitely.

### 1.4. Found out Dependencies

* There is a dependency on **US317 (Mark show proposal as accepted)** - A show must have an accepted proposal before it can be scheduled.
* There is a dependency on **US372 (Check shows dates)** - The system must track scheduled shows to display their details.
* There is a dependency on **US315 (Add video of simulation to the proposal)** - Videos associated with shows should be accessible through the show details.

### 1.5 Input and Output Data

**Input Data:**

**Typed Data:**
* None required

**Selected Data:**
* Show ID or selection from a list of customer's shows

**Output Data:**

* **Show Basic Information:**
  - Display of show details including ID, date, time, location, and status.

* **Technical Specifications:**
  - List of drone models used, number of drones, and any special equipment.

* **Content Details:**
  - List of figures included in the show, their sequence, and individual durations.
  - Total show duration.

* **Media and Documentation:**
  - Links to simulation videos, photos, or other media associated with the show.
  - Access to any relevant documentation (e.g., safety plans, permits).

* **Warnings or Errors (if applicable):**
  - Notifications of any access errors or if the requested show information is not available.

* **Historical Data:**
  - For past shows, performance metrics, actual duration, and any notable events or issues.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us373-system-sequence-diagram.png)
