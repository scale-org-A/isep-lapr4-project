# US316 - Send show proposal to the customer

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Collaborator, I want to send the show proposal to the customer.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The CRM
Collaborator is then able to generate a show proposal with the figures the customer desires. If the
customer accepts the proposal, the CRM Collaborator updates the status of the request and the
proposal, and it goes into production.

**From the client clarifications:**


### 1.3. Acceptance Criteria
* **AC1**:
  The proposal to be sent is a properly formated document with the show details and a link to the video
  preview.
* **AC2**: The format of the proposal must be one supported by the system and has to be generated2
  using the correct plugin.
* **AC3**: No proposal can be sent to the customer without prior successful tesƟng of its show



### 1.4. Found out Dependencies

* There is a dependency on "US310 - Create SHow Proposal, since it needed for sending it to the customer



### 1.5 Input and Output Data

**Input Data:**
- customer nif
- show proposal

**Output Data:**
* in(successfull) message


### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us316-system-sequence-diagram.png)

