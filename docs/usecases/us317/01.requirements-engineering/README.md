# US317 - Mark Show Proposal as Accepted

## 1. Requirements Engineering

### 1.1. User Story Description

As CRM Collaborator, I want to mark the proposal as accepted by the customer after it has been accepted
by a Customer Representative in the Customer App.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> **A show proposal must be marked as accepted by the customer after it has been accepted by a Customer Representative in the Customer App.**

**From the client clarifications:**

> **Question:** What information should be included in the initial show proposal creation process?
>
> **Answer:** The show proposal should include reference to the associated show request, follow the predefined template format, and establish the foundation for adding drones and figures in subsequent steps.

### 1.3. Acceptance Criteria

* **AC1:** The proposal status changes to “Accepted.”
* **AC2:** A timestamp and user who performed the action are recorded.

### 1.4. Found out Dependencies

* There is a dependency on **US310 (Register show proposal)** - A show proposal must exist before it can be accepted.

### 1.5 Input and Output Data

**Input Data:**

**Selected Data:**
* Show proposal ID

**Output Data:**

* **Confirmation of Creation:**
    - A message confirming that the show proposal has been successfully marked as accepted.

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors, such as an already accepted proposal.
### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us317-system-sequence-diagram.png)