# US310 - Create Show Proposal

## 1. Requirements Engineering

### 1.1. User Story Description

As a CRM Collaborator, I want to start the process for creating a show proposal so that we can reply to the customer.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **The show proposal includes drone models and their quantities to be used in the show. The CRM Collaborator can select multiple drone models with specific quantities for each model.**

> **The show proposal must follow a predefined template.**

> **A customer contacts a Shodrone's CRM Collaborator to submit a request for a show. The CRM Collaborator creates the show request into the system. If it is a new customer, it must be created in the system first.**

> **Whenever new figures have to be created, the CRM Manager assigns each request to a Show Designer that, based on the show request, designs the new figures and add them to the system. The CRM Collaborator is then able to generate a show proposal with the figures the customer desires.**

**From the client clarifications:**

> **Question:** What information should be included in the initial show proposal creation process?
>
> **Answer:** The show proposal should include reference to the associated show request, follow the predefined template format, and establish the foundation for adding drone models and figures in subsequent steps.

### 1.3. Acceptance Criteria

* **AC1:** The system must allow a CRM Collaborator to initiate the creation of a show proposal based on an existing show request.
* **AC2:** The show proposal must be associated with a valid show request that does not already have an accepted proposal.
* **AC3:** The system must record the CRM Collaborator who created the proposal and the creation timestamp.
* **AC4:** The show proposal must support multiple drone models with specified quantities for each model (using the DroneModels value object).
* **AC5:** The system must validate that the quantity of each drone model does not exceed the available inventory.
* **AC6:** The show proposal must follow a predefined template format.
* **AC7:** The initial proposal creation must prepare the structure for later addition of drone models and figures.

### 1.4. Found out Dependencies

* There is a dependency on **US230 (Register show request)** - A show request must exist before a proposal can be created.
* There is a dependency on **US255 (Configuration of proposal templates)** - Predefined templates must be available in the system.
* There is a dependency on **US220 (Register customer)** - The customer associated with the show request must exist in the system.

### 1.5 Input and Output Data

**Input Data:**

**Selected Data:**
* Show request ID 
* Proposal template (from available predefined templates)
* Drone models and quantities (Map<DroneModel, Quantity> using DroneModels value object)

**Output Data:**

* **Confirmation of Creation:**
  - A message confirming that the show proposal has been successfully initiated, including the generated proposal ID and associated show request details.

* **Proposal Summary:**
  - Display of the created proposal with basic information: proposal ID, associated show request, customer details, creation date, assigned template, and selected drone models with quantities.

* **Warnings or Errors (if applicable):**
  - Notifications of any input errors, such as selecting a show request that already has an active proposal, invalid proposal template, insufficient drone inventory for selected models, or attempting to create a proposal for an inactive customer.

* **Operational Feedback:**
  - Clear indication of whether the proposal creation was successful or not. If unsuccessful, detailed feedback will be provided, highlighting the nature of the issue, such as show request validation failures, template configuration problems, or drone inventory constraints, and instructions for rectifying the data to enable a valid re-entry.

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](svg/us310-system-sequence-diagram.png)
