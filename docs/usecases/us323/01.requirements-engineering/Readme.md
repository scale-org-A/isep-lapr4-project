# US323 - Edit a maintenance type

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to edit an exisƟng maintenance type.

### 1.2. Customer Specifications and Clarifications

**From the Specifications Document:**

> The maintenance types apply to all drone models.
> Some maintenance operations reset the usage time counter of the drone.
> A drone is said to require preventive maintenance when its usage exceeds the maintenance threshold defined for that model.

**From the client clarifications:**

> **Question:**
>
> **Answer:**

### 1.3. Acceptance Criteria

* **AC1:** Only maintenance types without stored maintenance records can be edited.
* **AC2:** The user can change all fields.
* **AC3:** Validation prevents duplicate names.

### 1.4. Found out Dependencies

* There is a dependency with "US321 - Add maintenance type", given that, to edit maintenance types, there needs to be maintenance types.

### 1.5 Input and Output Data
**Input Data:**
- **Selected Data:**
    - Maintenace type to edit

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - Message of success indicating the maintenance type has been successfully edited

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us323-system-sequence-diagram.png)

