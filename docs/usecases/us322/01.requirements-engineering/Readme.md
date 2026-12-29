# US322 - List maintenance types

## 1. Requirements Engineering

### 1.1. User Story Description

As a Drone Tech, I want to list all maintenance types in the system.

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

* **AC1:** The system displays all existing maintenance types.
* **AC2:** Types are sortable and searchable by name.


### 1.4. Found out Dependencies

* There is a dependency with "US321 - Add maintenance type", given that, to list the maintenance types, there needs to be maintenance types.

### 1.5 Input and Output Data

**Output Data:**
* **Confirmation of Operation:**
    - A message confirming that the operation has been completed successfully

* **Warnings or Errors (if applicable):**
    - Notifications of any input errors

* **Operational Feedback:**
    - A message containing all the maintenance types 

### 1.6. System Sequence Diagram (SSD)

![System Sequence Diagram - Success Scenario](png/us322-system-sequence-diagram.png)

