# US371 - Accept/reject proposal

## 1. Requirements Engineering

### 1.1. User Story Description
As a Customer, I want to accept/reject a proposal using the Customer App. I may provide feedback.


### 1.2. Customer Specifications and Clarifications 

**From the Specifications Document:**

Collaborator is then able to generate a show proposal with the figures the customer desires. If the
customer accepts the proposal, the CRM Collaborator updates the status of the request and the
proposal, and it goes into production.

**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1:** An option to give feedback must exist
* **AC2:** When accepted the show proposal is scheduled
### 1.4. Found out Dependencies

* There is a dependency on "US310 - Create SHow Proposal, since it needed for sending it to the customer


### 1.5 Input and Output Data

**Input Data:**
- Show proposal

**Output Data:**
* **Confirmation of Operation:**
  - (In)success message

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us371-system-sequence-diagram.png)

